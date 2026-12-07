package team.projectpulse.system;

import team.projectpulse.user.userinvitation.UserInvitation;
import org.junit.jupiter.api.Test;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;

class EmailServiceTest {

    @Test
    void testRegistrationLinkKeepsAPlusInTheAddress() {
        // Given: f.smith@tcu.edu from the use case's examples, with a '+' tag, which the invite form accepts as well
        // formed. Left unencoded, a query string reads the '+' as a space and the registration page would look up
        // "f.smith capstone@tcu.edu" (OI-95).
        EmailService emailService = new EmailService(mock(JavaMailSender.class));
        ReflectionTestUtils.setField(emailService, "frontendUrl", "http://localhost:5173");
        UserInvitation invitation = new UserInvitation("f.smith+capstone@tcu.edu", 1, 2, "a-token", "student");

        // When
        String link = emailService.registrationLink(invitation);

        // Then: the address travels encoded and decodes back to exactly what was invited
        assertThat(link).startsWith("http://localhost:5173/register?email=f.smith%2Bcapstone%40tcu.edu&");
        String email = UriComponentsBuilder.fromUriString(link).build().getQueryParams().getFirst("email");
        assertThat(URLDecoder.decode(email, StandardCharsets.UTF_8)).isEqualTo("f.smith+capstone@tcu.edu");
        assertThat(link).endsWith("&token=a-token&courseId=1&sectionId=2&role=student");
    }

}
