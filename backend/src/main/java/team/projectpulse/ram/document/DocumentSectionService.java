package team.projectpulse.ram.document;

import jakarta.persistence.OptimisticLockException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import team.projectpulse.system.UserUtils;
import team.projectpulse.system.VersionCheck;
import team.projectpulse.system.exception.*;
import team.projectpulse.user.PeerEvaluationUser;
import team.projectpulse.user.UserService;

import java.time.Duration;
import java.time.Instant;

@Service
@Transactional
public class DocumentSectionService {

    private final Duration defaultLockTtl;
    private final DocumentSectionRepository documentSectionRepository;
    private final UserUtils userUtils;
    private final UserService userService;


    public DocumentSectionService(DocumentSectionRepository documentSectionRepository, UserUtils userUtils, UserService userService,
                                  @Value("${ram.lock.default-lock-ttl:PT15M}") Duration defaultLockTtl) {
        this.documentSectionRepository = documentSectionRepository;
        this.userUtils = userUtils;
        this.userService = userService;
        this.defaultLockTtl = defaultLockTtl;
    }

    public DocumentSection findDocumentSectionByIdWithFullGraph(Integer teamId, Long documentId, Long documentSectionId) {
        return this.documentSectionRepository
                .findByIdWithFullGraph(teamId, documentId, documentSectionId)
                .orElseThrow(() -> new ObjectNotFoundException("document section", documentSectionId));
    }

    /**
     * Finds section {@code documentSectionId} of document {@code documentId} of team {@code teamId}, with no
     * collections loaded. The query binds the section to the document and the team the URL names, so section 5 of
     * team 1's SRS asked for through /teams/2/... is 404.
     *
     * @throws ObjectNotFoundException if the section is not in this team's document
     */
    public DocumentSection findDocumentSectionById(Integer teamId, Long documentId, Long documentSectionId) {
        return this.documentSectionRepository.findByIdAndDocumentIdAndDocumentTeamTeamId(documentSectionId, documentId, teamId)
                .orElseThrow(() -> new ObjectNotFoundException("document section", documentSectionId));
    }

    public DocumentSectionLock findSectionLock(Integer teamId, Long documentId, Long documentSectionId) {
        DocumentSection documentSection = findDocumentSectionById(teamId, documentId, documentSectionId);

        Instant now = Instant.now();
        DocumentSectionLock lock = documentSection.getLock();

        // Auto-unlock if expired
        if (lock.isExpired(now)) {
            lock.unlock();
        }

        return lock;
    }

    public DocumentSectionLock lockSection(Integer teamId, Long documentId, Long documentSectionId, String reason) {
        DocumentSectionLock sectionLock = findSectionLock(teamId, documentId, documentSectionId);

        Integer currentUserId = this.userUtils.getUserId();

        PeerEvaluationUser currentUser = this.userService.findUserById(currentUserId);

        Instant now = Instant.now();
        Instant expiresAt = now.plus(defaultLockTtl);

        // Normalize expired lock
        if (sectionLock.isExpired(now)) {
            sectionLock.unlock();
        }

        if (sectionLock.isLocked(now)) {
            // The holder asking again (a second tab, or a retry after a lost reply) gets the same lock back, its expiry
            // unchanged: only a save renews a lock (BR-lock-expiry).
            if (sectionLock.getLockedBy() != null && sectionLock.getLockedBy().getId().equals(currentUserId)) {
                return sectionLock;
            }

            String lockerName = sectionLock.getLockedBy() != null ? sectionLock.getLockedBy().getFirstName() + " " + sectionLock.getLockedBy().getLastName() : "another user";
            String until = sectionLock.getExpiresAt() != null ? sectionLock.getExpiresAt().toString() : "(no expiry)";
            throw new SectionAlreadyLockedException("Document section is locked by " + lockerName + " until " + until + ".");
        }

        sectionLock.lock(currentUser, now, expiresAt, reason);
        return sectionLock;
    }

    /**
     * Releases the document section lock. The holder or an instructor may release a held lock. Releasing a lock no one
     * holds (never taken, already released, or expired, which {@link #findSectionLock} has just cleared) succeeds and
     * changes nothing, so an editor releasing the lock as its student leaves never meets a refusal because the lock
     * expired a moment before.
     *
     * @throws SectionUnlockNotAllowedException (403) if the caller is a student and someone else holds the lock
     */
    public void unlockSection(Integer teamId, Long documentId, Long documentSectionId) {
        DocumentSectionLock sectionLock = findSectionLock(teamId, documentId, documentSectionId);

        if (!sectionLock.isLocked(Instant.now())) {
            return;
        }

        Integer currentUserId = this.userUtils.getUserId();

        if (this.userUtils.hasRole("ROLE_instructor")) {
            sectionLock.unlock();
            return;
        }

        Integer ownerId = sectionLock.getLockedBy() != null ? sectionLock.getLockedBy().getId() : null;
        if (ownerId == null || !ownerId.equals(currentUserId)) {
            throw new SectionUnlockNotAllowedException("Only the lock owner or an instructor can unlock this section.");
        }

        sectionLock.unlock();
    }

    /**
     * Saves the content of document section {@code documentSectionId} of {@code teamId} at {@code expectedVersion}
     * (UC-DOC-edit-document step 9). The caller must hold the lock. Only the document section's own content is
     * stored: a list section's items are requirement artifacts, created and edited on their own through the artifact
     * endpoints (UC-ART-create-artifact, UC-ART-edit-artifact), so any {@code requirementArtifacts} the request carries
     * are ignored.
     *
     * @throws ObjectNotFoundException       if the document section is not in this team's document
     * @throws VersionRequiredException      (400) if no version is given
     * @throws OptimisticLockException       (409) if {@code expectedVersion} is stale
     * @throws SectionLockRequiredException  (409) if no one holds the lock, for example because the caller's lock
     *                                       expired
     * @throws SectionAlreadyLockedException (423) if someone else holds it
     */
    public DocumentSection updateDocumentSectionContent(Integer teamId, Long documentId, Long documentSectionId, DocumentSection update, Integer expectedVersion) {
        DocumentSection oldDocumentSection = findDocumentSectionById(teamId, documentId, documentSectionId);

        VersionCheck.requireCurrent(expectedVersion, oldDocumentSection.getVersion(), "document section", "save a change");

        Instant now = Instant.now();
        DocumentSectionLock lock = oldDocumentSection.getLock();

        if (lock.isExpired(now)) {
            lock.unlock();
        }

        Integer currentUserId = this.userUtils.getUserId();

        if (!lock.isLocked(now)) {
            throw new SectionLockRequiredException("You don't hold the lock on this section (it may have expired), so your changes were not saved. Copy them, then lock it again.");
        }

        Integer ownerId = lock.getLockedBy() != null ? lock.getLockedBy().getId() : null;
        if (ownerId == null || !ownerId.equals(currentUserId)) {
            throw new SectionAlreadyLockedException("Document section is locked by another user. You cannot update its content.");
        }

        // The content is the section's own column, so Hibernate raises the version whenever it changes, at flush. A
        // stale editor is therefore refused by the version check above whenever the content changed after it loaded. A
        // save that changes nothing stores nothing and leaves the version as it is, so nothing can be lost. (Taking or
        // releasing the lock does not raise it: DocumentSectionLock is a separate entity with its own version.)
        oldDocumentSection.setContent(update.getContent());

        // Every check has passed, so the save renews the caller's lock (step 9, BR-lock-expiry), even when the content is
        // unchanged: a student may click Save just to keep her lock. Taken at 3:00 and saved at 3:10, the lock now ends
        // at 3:25. The reply carries it, so the editor shows the new expiry.
        lock.renew(now.plus(defaultLockTtl), now);
        return this.documentSectionRepository.save(oldDocumentSection);
    }

}
