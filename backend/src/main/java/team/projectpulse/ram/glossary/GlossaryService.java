package team.projectpulse.ram.glossary;

import jakarta.persistence.OptimisticLockException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import team.projectpulse.ram.requirement.RequirementArtifact;
import team.projectpulse.ram.requirement.RequirementArtifactRepository;
import team.projectpulse.ram.requirement.RequirementArtifactService;
import team.projectpulse.ram.requirement.RequirementArtifactType;
import team.projectpulse.system.exception.ObjectNotFoundException;
import team.projectpulse.system.exception.RequirementArtifactRejectedException;

@Service
@Transactional
public class GlossaryService {

    private final RequirementArtifactRepository requirementArtifactRepository;
    private final RequirementArtifactService requirementArtifactService;

    public GlossaryService(RequirementArtifactRepository requirementArtifactRepository, RequirementArtifactService requirementArtifactService) {
        this.requirementArtifactRepository = requirementArtifactRepository;
        this.requirementArtifactService = requirementArtifactService;
    }

    public RequirementArtifact findGlossaryTermById(Integer teamId, Long glossaryTermId) {
        return this.requirementArtifactRepository.findByIdAndTeamTeamIdAndType(glossaryTermId, teamId, RequirementArtifactType.GLOSSARY_TERM).orElseThrow(() ->
                new ObjectNotFoundException("glossary term", glossaryTermId));
    }

    /**
     * Creates a glossary term for the team the URL names.
     *
     * <p><strong>The type</strong> is not the caller's to set: it is fixed by the route, since this endpoint creates
     * glossary terms, so a body naming any other type is submitting a value the server owns. Left to the body it would
     * create, say, a {@code USE_CASE} row that {@link #findGlossaryTermById} cannot see (it is type-scoped) but the
     * use-case listings can. <strong>The artifact key</strong> is the student's choice (UC-GLO-create-term), checked by
     * {@link RequirementArtifactService#createRequirementArtifact}, which this method delegates to so that one place
     * checks keys for every artifact: a term sent with {@code GLO-peer-evaluation} is stored with it, while
     * {@code GLO-Peer}, {@code FR-peer} or a key another artifact of the team holds is refused (4a, 4b, 8a). A
     * glossary term has no document section home (BR-artifact-home), and the converter maps none from the body.
     */
    public RequirementArtifact saveGlossaryTerm(Integer teamId, RequirementArtifact glossaryTerm) {
        glossaryTerm.setType(RequirementArtifactType.GLOSSARY_TERM);
        return this.requirementArtifactService.createRequirementArtifact(teamId, glossaryTerm);
    }


    /**
     * Saves the definition and notes of glossary term {@code glossaryTermId} of {@code teamId} at
     * {@code expectedVersion}, the version of the term the student last read (UC-GLO-edit-term-definition). Nothing
     * else of the term changes here: its name and key change only through {@link #renameGlossaryTerm}. The save is
     * flushed so the returned term carries its new version, which the page sends with its next save.
     *
     * @throws ObjectNotFoundException              (404) if the term is not one of the team's glossary terms
     * @throws RequirementArtifactRejectedException (400) if no version is given
     * @throws OptimisticLockException              (409) if {@code expectedVersion} is stale (extension 9a)
     */
    public RequirementArtifact updateGlossaryTermDefinition(Integer teamId, Long glossaryTermId, RequirementArtifact update, Integer expectedVersion) {
        RequirementArtifact oldGlossaryTerm = findCurrentGlossaryTerm(teamId, glossaryTermId, expectedVersion);
        oldGlossaryTerm.setContent(update.getContent());
        oldGlossaryTerm.setNotes(update.getNotes());
        return this.requirementArtifactRepository.saveAndFlush(oldGlossaryTerm);
    }

    /**
     * Renames glossary term {@code glossaryTermId} of team {@code teamId} at {@code expectedVersion}
     * (UC-GLO-rename-term). Renaming the term never renames its artifact key on its own: the request always carries
     * the key, and only a different one is a deliberate key rename, checked as a create checks a key
     * ({@link RequirementArtifactService#renameKey}; extensions 4b, 4c, 8a). For example, renaming "Artifact" to
     * "Requirement artifact" with {@code GLO-artifact} keeps the key; sending {@code GLO-requirement-artifact} as well
     * renames it; sending a key another artifact holds refuses the whole rename, so the term's name stays as it was
     * too. A stale version refuses the rename before anything is changed (8b).
     *
     * @throws ObjectNotFoundException              (404) if the term is not one of the team's glossary terms
     * @throws RequirementArtifactRejectedException (400) if no version is given, or the new key is malformed or held
     * @throws OptimisticLockException              (409) if {@code expectedVersion} is stale (extension 8b)
     */
    public RequirementArtifact renameGlossaryTerm(Integer teamId, Long glossaryTermId, RequirementArtifact update, Integer expectedVersion) {
        RequirementArtifact oldGlossaryTerm = findCurrentGlossaryTerm(teamId, glossaryTermId, expectedVersion);
        oldGlossaryTerm.setTitle(update.getTitle());
        // A refused key throws, and the transaction rolls back the new title with it. The flush makes the returned term
        // carry the version the database now holds, even inside a caller's larger transaction: an unchanged key reaches
        // here unsaved, so this flush writes the title; a changed key was already saved by renameKey, so this one writes
        // nothing and the version is not bumped twice.
        this.requirementArtifactService.renameKey(teamId, oldGlossaryTerm, update.getArtifactKey());
        return this.requirementArtifactRepository.saveAndFlush(oldGlossaryTerm);
    }

    /**
     * Loads glossary term {@code glossaryTermId} of {@code teamId} and checks that {@code expectedVersion} is the
     * version it holds now (BR-edit-lock-required: a glossary term is protected by versioning, not by a lock). The
     * load comes first, so another team's term is 404 whatever the body carries. For example, Ana and Ben both read
     * GLO-peer-evaluation at version 3; Ana saves, and it becomes version 4; Ben's save, sent with 3, is refused
     * here, and nothing of his is written.
     */
    private RequirementArtifact findCurrentGlossaryTerm(Integer teamId, Long glossaryTermId, Integer expectedVersion) {
        RequirementArtifact glossaryTerm = findGlossaryTermById(teamId, glossaryTermId);
        if (expectedVersion == null) {
            throw new RequirementArtifactRejectedException("The glossary term's version is required to save a change.");
        }
        if (!expectedVersion.equals(glossaryTerm.getVersion())) {
            throw new OptimisticLockException("This glossary term has been changed by someone else. Please refresh and try again.");
        }
        return glossaryTerm;
    }

}
