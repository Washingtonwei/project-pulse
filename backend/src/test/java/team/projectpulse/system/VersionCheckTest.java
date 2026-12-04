package team.projectpulse.system;

import jakarta.persistence.OptimisticLockException;
import org.junit.jupiter.api.Test;
import team.projectpulse.system.exception.VersionRequiredException;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class VersionCheckTest {

    @Test
    void noVersionIsRefusedNamingTheItemAndTheAction() {
        assertThatThrownBy(() -> VersionCheck.requireCurrent(null, 4, "glossary term", "save a change"))
                .isInstanceOf(VersionRequiredException.class)
                .hasMessage("The glossary term's version is required to save a change.");
        assertThatThrownBy(() -> VersionCheck.requireCurrent(null, 0, "requirement artifact", "delete it"))
                .isInstanceOf(VersionRequiredException.class)
                .hasMessage("The requirement artifact's version is required to delete it.");
    }

    @Test
    void aStaleVersionIsRefusedNamingTheItem() {
        assertThatThrownBy(() -> VersionCheck.requireCurrent(3, 4, "use case", "save a change"))
                .isInstanceOf(OptimisticLockException.class)
                .hasMessage("This use case has been changed by someone else. Please refresh and try again.");
    }

    @Test
    void theCurrentVersionPasses() {
        assertThatCode(() -> VersionCheck.requireCurrent(4, 4, "document section", "save a change")).doesNotThrowAnyException();
    }

}
