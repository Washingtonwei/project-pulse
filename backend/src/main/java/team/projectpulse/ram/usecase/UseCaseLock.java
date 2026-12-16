package team.projectpulse.ram.usecase;

import jakarta.persistence.*;
import team.projectpulse.user.PeerEvaluationUser;

import java.time.Instant;

/**
 * Represents a lock on a specific use case to prevent concurrent edits.
 */
@Entity
public class UseCaseLock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Exactly one lock per use case. The column is named to match V3__use_case_lock.sql: left unnamed, Hibernate
    // derives use_case_artifact_id (field name + UseCase's shared key column artifact_id), which exists only in a
    // dev schema Hibernate builds itself, so every lock insert failed on Flyway-built staging.
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "use_case_id")
    private UseCase useCase;

    @ManyToOne
    private PeerEvaluationUser lockedBy;

    private Instant lockedAt;

    private Instant expiresAt;

    private String reason;

    @Version
    private Integer version;


    public UseCaseLock() {
    }

    public boolean isLocked(Instant now) {
        if (lockedAt == null) return false;
        if (expiresAt == null) return true;
        return expiresAt.isAfter(now);
    }

    public boolean isExpired(Instant now) {
        return lockedAt != null && expiresAt != null && !expiresAt.isAfter(now);
    }

    public void lock(PeerEvaluationUser user, Instant now, Instant expiresAt, String reason) {
        this.lockedBy = user;
        this.lockedAt = now;
        this.expiresAt = expiresAt;
        this.reason = reason;
    }

    /**
     * Renews the lock to {@code newExpiresAt}, which a save by its holder does (UC-DOC-edit-use-case step 11,
     * BR-lock-expiry). For example, a lock taken at 3:00 that ends at 3:15, renewed by a save at 3:10, ends at 3:25.
     * The holder, the time it was taken and the reason stay as they are.
     */
    public void renew(Instant newExpiresAt, Instant now) {
        if (lockedAt == null) {
            throw new IllegalStateException("Cannot renew: use case is not locked.");
        }
        if (expiresAt == null) {
            throw new IllegalStateException("Cannot renew: lock is manual (no expiresAt).");
        }
        if (isExpired(now)) {
            throw new IllegalStateException("Cannot renew: lock has already expired.");
        }
        if (newExpiresAt == null || !newExpiresAt.isAfter(now)) {
            throw new IllegalArgumentException("newExpiresAt must be in the future.");
        }
        this.expiresAt = newExpiresAt;
    }

    /**
     * Release the lock
     */
    public void unlock() {
        this.lockedBy = null;
        this.lockedAt = null;
        this.expiresAt = null;
        this.reason = null;
    }

    public Long getId() {
        return id;
    }

    public UseCase getUseCase() {
        return useCase;
    }

    public void setUseCase(UseCase useCase) {
        this.useCase = useCase;
    }

    public PeerEvaluationUser getLockedBy() {
        return lockedBy;
    }

    public Instant getLockedAt() {
        return lockedAt;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }

    public String getReason() {
        return reason;
    }

}