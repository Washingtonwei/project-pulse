package team.projectpulse.system.exception;

/**
 * A save of a versioned RAM item that carries no version (DI-concurrency-control), thrown only by
 * {@link team.projectpulse.system.VersionCheck}. Mapped to 400; the message names the item and what was refused, for
 * example "The glossary term's version is required to save a change." or "The requirement artifact's version is
 * required to delete it."
 */
public class VersionRequiredException extends RuntimeException {

    public VersionRequiredException(String message) {
        super(message);
    }

}
