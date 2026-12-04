package team.projectpulse.system;

import jakarta.persistence.OptimisticLockException;
import team.projectpulse.system.exception.VersionRequiredException;

/**
 * The one version check every versioned RAM save shares (DI-concurrency-control; design: docs/design/art.md, Version
 * checks): a document section's content, a use case, a requirement artifact's edit and delete, and a glossary term's
 * definition and rename. A save first loads its item team-scoped, so another team's item is 404 whatever the request
 * carries, and then calls {@link #requireCurrent} with the version the student last read.
 */
public final class VersionCheck {

    private VersionCheck() {
    }

    /**
     * Refuses a save whose {@code expected} version is missing or is not the item's {@code actual} one. For example,
     * Ana and Ben both read glossary term GLO-peer-evaluation at version 3, and Ana saves, so it holds version 4:
     * <ul>
     *   <li>Ben's save sent with 3 calls {@code requireCurrent(3, 4, "glossary term", "save a change")} and gets
     *       {@link OptimisticLockException} (409), "This glossary term has been changed by someone else. Please
     *       refresh and try again."</li>
     *   <li>a save sent with no version calls {@code requireCurrent(null, 4, "glossary term", "save a change")} and
     *       gets {@link VersionRequiredException} (400), "The glossary term's version is required to save a
     *       change."</li>
     *   <li>Ana's next save, sent with 4, passes, and the save goes on to its remaining checks.</li>
     * </ul>
     * Nothing is read or written here: the caller has already loaded the item, and the write comes after.
     *
     * @param expected the version the request carries, as the student last read it, or null if it carries none
     * @param actual   the version the loaded item holds now
     * @param item     the glossary name of what is saved: "document section", "use case", "requirement artifact" or
     *                 "glossary term"
     * @param action   what is refused without a version: "save a change", or "delete it"
     */
    public static void requireCurrent(Integer expected, Integer actual, String item, String action) {
        if (expected == null) {
            throw new VersionRequiredException("The " + item + "'s version is required to " + action + ".");
        }
        if (!expected.equals(actual)) {
            throw new OptimisticLockException("This " + item + " has been changed by someone else. Please refresh and try again.");
        }
    }

}
