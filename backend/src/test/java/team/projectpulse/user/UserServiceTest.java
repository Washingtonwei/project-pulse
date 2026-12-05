package team.projectpulse.user;

import team.projectpulse.student.Student;
import team.projectpulse.system.exception.ObjectNotFoundException;
import team.projectpulse.user.resetpassword.ResetPasswordService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.BDDMockito.given;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    UserRepository userRepository;

    @Mock
    ResetPasswordService resetPasswordService;

    @Mock
    PasswordEncoder passwordEncoder;

    @InjectMocks
    UserService userService;

    @Test
    void findUserByIdSuccess() {
        // Given: the seed's student John Smith, here as the user who takes a document section lock.
        Student john = new Student("j.smith@abc.edu", "John", "Smith", "j.smith@abc.edu", "123456", true, "student");
        john.setId(1);
        given(this.userRepository.findById(1)).willReturn(Optional.of(john));

        // When
        PeerEvaluationUser found = this.userService.findUserById(1);

        // Then
        assertThat(found).isSameAs(john);
    }

    @Test
    void findUserByIdNotFound() {
        // Given
        given(this.userRepository.findById(99)).willReturn(Optional.empty());

        // When, then: a 404 through ObjectNotFoundException, not the UsernameNotFoundException the login path throws.
        assertThatThrownBy(() -> this.userService.findUserById(99))
                .isInstanceOf(ObjectNotFoundException.class)
                .hasMessage("Could not find user with Id 99 :(");
    }

    @Test
    void findUserByEmailFound() {
        // Given
        Student john = new Student("j.smith@abc.edu", "John", "Smith", "j.smith@abc.edu", "123456", true, "student");
        given(this.userRepository.findByEmail("j.smith@abc.edu")).willReturn(Optional.of(john));

        // When
        Optional<PeerEvaluationUser> found = this.userService.findUserByEmail("j.smith@abc.edu");

        // Then
        assertThat(found).containsSame(john);
    }

    @Test
    void findUserByEmailAbsentIsEmptyNotAnException() {
        // Given: an address with no account yet, which the instructor invitation treats as "send an invitation".
        given(this.userRepository.findByEmail("new.ta@abc.edu")).willReturn(Optional.empty());

        // When
        Optional<PeerEvaluationUser> found = this.userService.findUserByEmail("new.ta@abc.edu");

        // Then
        assertThat(found).isEmpty();
    }

}
