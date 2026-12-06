package team.projectpulse.instructor;

import org.junit.jupiter.api.AfterEach;
import team.projectpulse.course.Course;
import team.projectpulse.course.CourseService;
import team.projectpulse.section.Section;
import team.projectpulse.section.SectionService;
import team.projectpulse.student.Student;
import team.projectpulse.system.UserUtils;
import team.projectpulse.system.exception.InvalidEmailAddressesException;
import team.projectpulse.user.MyUserPrincipal;
import team.projectpulse.user.UserService;
import team.projectpulse.user.userinvitation.UserInvitationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class InstructorServiceTest {

    @Mock
    InstructorRepository instructorRepository;
    @Mock
    UserInvitationService userInvitationService;
    @Mock
    PasswordEncoder passwordEncoder;
    @Mock
    SectionService sectionService;
    @Mock
    CourseService courseService;
    @Mock
    UserService userService;
    @Mock
    UserUtils userUtils;

    @InjectMocks
    private InstructorService instructorService;

    List<Instructor> instructors;
    Course course;
    Section section;


    @BeforeEach
    void setUp() {
        Instructor instructor1 = new Instructor("bingyang", "Bingyang", "Wei", "b.wei@tcu.edu", "123456", true, "admin instructor");
        Instructor instructor2 = new Instructor("bill", "Bill", "Gates", "b.gates@tcu.edu", "123456", true, "instructor");

        this.course = new Course();
        this.course.setCourseId(1);
        this.course.setCourseName("Course 1");
        this.course.setCourseAdmin(instructor1);
        this.course.addInstructor(instructor2);
        instructor1.setDefaultCourse(this.course);
        instructor2.setDefaultCourse(this.course);

        this.section = new Section();
        this.section.setSectionId(1);
        this.section.setSectionName("Section 1");
        course.addSection(this.section);
        this.section.addInstructor(instructor1);
        this.section.addInstructor(instructor2);
        instructor1.setDefaultSection(this.section);
        instructor2.setDefaultSection(this.section);

        this.instructors = List.of(instructor1, instructor2);
    }
    
    @AfterEach
    void tearDown() {
        SecurityContextHolder.clearContext(); // Clear the security context after each test to avoid interference between tests
    }

    @Test
    void testFindByCriteria() {
        // Given
        Map<String, String> searchCriteria = Map.of("email", "b.wei@tcu.edu");
        PageImpl expectedPage = new PageImpl(List.of(this.instructors.get(0)));

        given(this.userUtils.getInstructor()).willReturn(this.instructors.get(0));
        given(this.instructorRepository.findAll(any(Specification.class), any(Pageable.class))).willReturn(expectedPage);
        // When
        Page<Instructor> result = this.instructorService.findByCriteria(searchCriteria, PageRequest.of(0, 20));

        // Then
        assertThat(result.getContent().size()).isEqualTo(1);
    }

    @Test
    void testFindInstructorById() {
        // Given
        given(this.instructorRepository.findById(1)).willReturn(Optional.of(this.instructors.get(0)));

        // When
        Instructor result = this.instructorService.findInstructorById(1);

        // Then
        assertThat(result.getFirstName()).isEqualTo("Bingyang");
    }

    @Test
    void testSaveInstructor() {
        // Given
        Instructor instructor = new Instructor("elon", "Elon", "Musk", "e.musk@tcu.edu", "Abc123456", true, "instructor");
        given(this.passwordEncoder.encode(anyString())).willReturn("Encoded Password");
        given(this.instructorRepository.save(instructor)).willReturn(instructor);
        doNothing().when(this.userInvitationService).validateUserInvitation(anyString(), anyString(), any(), any(), anyString());
        given(this.courseService.findCourseById(1)).willReturn(this.course);
        given(this.sectionService.findSectionById(1)).willReturn(this.section);

        // When
        Instructor result = this.instructorService.saveInstructor(instructor, 1, 1, "token", "instructor");

        // Then
        assertThat(result.getFirstName()).isEqualTo("Elon");
        assertThat(result.getRoles()).isEqualTo("instructor");
        assertThat(result.isEnabled()).isTrue();
        assertThat(result.getCourses()).size().isEqualTo(1);
    }

    @Test
    void testInstructorUpdatesOwnInfo() {
        // Given
        Instructor update = new Instructor("bill", "Bill (updated)", "Gates", "b.gates@tcu.edu", "", false, "admin instructor");
        Instructor bill = this.instructors.get(1);
        given(this.instructorRepository.findById(2)).willReturn(Optional.of(bill));
        given(this.instructorRepository.save(any(Instructor.class))).willReturn(bill);

        Instructor instructor = new Instructor();
        instructor.setRoles("instructor");
        MyUserPrincipal myUserPrincipal = new MyUserPrincipal(instructor);

        SecurityContext securityContext = SecurityContextHolder.createEmptyContext();
        securityContext.setAuthentication(new UsernamePasswordAuthenticationToken(myUserPrincipal, null, myUserPrincipal.getAuthorities()));
        SecurityContextHolder.setContext(securityContext);

        // When
        Instructor result = this.instructorService.updateInstructor(2, update);

        // Then
        assertThat(result.getFirstName()).isEqualTo(update.getFirstName());
        assertThat(result.getRoles()).isNotEqualTo(update.getRoles());
        assertThat(result.isEnabled()).isNotEqualTo(update.isEnabled());
    }

    @Test
    void testAdminUpdatesInstructor() {
        // Given
        Instructor update = new Instructor("bill", "Bill (updated)", "Gates", "b.gates@tcu.edu", "", false, "admin instructor");
        Instructor bill = this.instructors.get(1);
        given(this.instructorRepository.findById(2)).willReturn(Optional.of(bill));
        given(this.instructorRepository.save(any(Instructor.class))).willReturn(bill);

        Instructor instructor = new Instructor();
        instructor.setRoles("admin");
        MyUserPrincipal myUserPrincipal = new MyUserPrincipal(instructor);

        SecurityContext securityContext = SecurityContextHolder.createEmptyContext();
        securityContext.setAuthentication(new UsernamePasswordAuthenticationToken(myUserPrincipal, null, myUserPrincipal.getAuthorities()));
        SecurityContextHolder.setContext(securityContext);

        // When
        Instructor result = this.instructorService.updateInstructor(2, update);

        // Then
        assertThat(result.getFirstName()).isEqualTo(update.getFirstName());
        assertThat(result.getRoles()).isEqualTo(update.getRoles());
        assertThat(result.isEnabled()).isEqualTo(update.isEnabled());
    }

    @Test
    void testDeleteInstructor() {
        // Given
        Instructor instructor = this.instructors.get(0);
        given(this.instructorRepository.findById(1)).willReturn(Optional.of(instructor));
        doNothing().when(this.instructorRepository).deleteById(1);

        // When
        this.instructorService.deleteInstructor(1);

        // Then
        verify(this.instructorRepository, times(1)).deleteById(1);
    }

    @Test
    void testSetDefaultSection() {
        // Given
        given(this.userUtils.getInstructor()).willReturn(this.instructors.get(0));
        given(this.sectionService.findSectionById(1)).willReturn(this.section);

        // When
        this.instructorService.setDefaultSection(1);

        // Then
        assertThat(this.instructors.get(0).getDefaultSection().getSectionId()).isEqualTo(1);
    }

    @Test
    void testSetDefaultCourse() {
        // Given
        given(this.userUtils.getInstructor()).willReturn(this.instructors.get(0));
        given(this.courseService.findCourseById(1)).willReturn(this.course);

        // When
        this.instructorService.setDefaultCourse(1);

        // Then
        assertThat(this.instructors.get(0).getDefaultCourse().getCourseId()).isEqualTo(1);
    }

    @Test
    void testAssignInstructorToSection() {
        // Given
        Instructor instructor = new Instructor("elon", "Elon", "Musk", "e.musk@abc.edu", "123456", true, "instructor");
        instructor.setId(3);
        given(this.instructorRepository.findById(3)).willReturn(Optional.of(instructor));
        given(this.sectionService.findSectionById(1)).willReturn(this.section);

        // When
        this.instructorService.assignInstructorToSection(1, 3);

        // Then
        assertThat(this.section.getInstructors()).hasSize(3);
        assertThat(instructor.getSections()).containsExactly(this.section);
    }

    @Test
    void testRemoveInstructorFromSectionSuccess() {
        // Given
        Instructor bingyang = this.instructors.get(0);
        bingyang.setId(1);
        given(this.instructorRepository.findById(1)).willReturn(Optional.of(bingyang));
        given(this.sectionService.findSectionById(1)).willReturn(this.section);

        // When
        this.instructorService.removeInstructorFromSection(1, 1);

        // Then
        assertThat(this.section.getInstructors()).containsExactly(this.instructors.get(1));
        assertThat(bingyang.getSections()).isEmpty();
    }

    @Test
    void testRemoveInstructorFromSectionFailsWhenLastInstructor() {
        // Given: course section 2 has Bingyang only
        Instructor bingyang = this.instructors.get(0);
        bingyang.setId(1);
        Section sectionWithOneInstructor = new Section();
        sectionWithOneInstructor.setSectionId(2);
        sectionWithOneInstructor.addInstructor(bingyang);
        given(this.instructorRepository.findById(1)).willReturn(Optional.of(bingyang));
        given(this.sectionService.findSectionById(2)).willReturn(sectionWithOneInstructor);

        // When/Then
        assertThrows(IllegalStateException.class, () -> this.instructorService.removeInstructorFromSection(2, 1));
        assertThat(sectionWithOneInstructor.getInstructors()).containsExactly(bingyang);
    }

    @Test
    void testInviteOrAddInstructorsToSectionReportsAnInvitedAddressAsInvited() {
        // Given
        // Typed in a casing the course admin happens to use. The invitation service normalizes before it answers,
        // so this loop has to normalize too; comparing its own raw string against the service's answer reported a
        // successful invitation as a failure.
        given(this.sectionService.findSectionById(1)).willReturn(this.section);
        given(this.userService.findUserByEmail("new.ta@abc.edu")).willReturn(Optional.empty());
        given(this.userInvitationService.sendEmailInvitations(1, 1, List.of("new.ta@abc.edu"), "instructor"))
                .willReturn(Map.of("invited", List.of("new.ta@abc.edu"), "failed", List.of(), "alreadyExists", List.of()));

        // When
        Map<String, Object> result = this.instructorService.inviteOrAddInstructorsToSection(1, 1, List.of(" New.TA@abc.edu "));

        // Then
        assertThat((List<String>) result.get("invited")).containsExactly("new.ta@abc.edu");
        assertThat((List<String>) result.get("failed")).isEmpty();
    }

    @Test
    void testInviteOrAddInstructorsToSectionAddsAnExistingInstructorToTheCourseSectionAndCourse() {
        // Given: Elon has an instructor account but teaches neither Course 1 nor Section 1
        Instructor elon = new Instructor("elon", "Elon", "Musk", "e.musk@abc.edu", "123456", true, "instructor");
        given(this.sectionService.findSectionById(1)).willReturn(this.section);
        given(this.userService.findUserByEmail("e.musk@abc.edu")).willReturn(Optional.of(elon));

        // When
        Map<String, Object> result = this.instructorService.inviteOrAddInstructorsToSection(1, 1, List.of("e.musk@abc.edu"));

        // Then
        assertThat((List<String>) result.get("added")).containsExactly("e.musk@abc.edu");
        assertThat(this.section.getInstructors()).contains(elon);
        assertThat(this.course.getInstructors()).contains(elon);
        verifyNoInteractions(this.userInvitationService);
    }

    @Test
    void testInviteOrAddInstructorsToSectionReportsAnInstructorAlreadyInTheCourseSection() {
        // Given: Bill already teaches Section 1
        Instructor bill = this.instructors.get(1);
        given(this.sectionService.findSectionById(1)).willReturn(this.section);
        given(this.userService.findUserByEmail("b.gates@tcu.edu")).willReturn(Optional.of(bill));

        // When
        Map<String, Object> result = this.instructorService.inviteOrAddInstructorsToSection(1, 1, List.of("b.gates@tcu.edu"));

        // Then
        assertThat((List<String>) result.get("alreadyExists")).containsExactly("b.gates@tcu.edu");
        assertThat((List<String>) result.get("added")).isEmpty();
        assertThat(this.section.getInstructors()).hasSize(2);
    }

    @Test
    void testInviteOrAddInstructorsToSectionReportsANonInstructorAndContinues() {
        // Given: f.smith@tcu.edu has no account, John Smith has a student account, and Tim is an instructor of
        // another course who teaches neither Course 1 nor Section 1. John comes in the middle of the batch.
        Student john = new Student("john", "John", "Smith", "j.smith@abc.edu", "123456", true, "student");
        Instructor tim = new Instructor("tim", "Tim", "Cook", "t.cook@abc.edu", "123456", true, "admin instructor");
        given(this.sectionService.findSectionById(1)).willReturn(this.section);
        given(this.userService.findUserByEmail("f.smith@tcu.edu")).willReturn(Optional.empty());
        given(this.userService.findUserByEmail("j.smith@abc.edu")).willReturn(Optional.of(john));
        given(this.userService.findUserByEmail("t.cook@abc.edu")).willReturn(Optional.of(tim));
        given(this.userInvitationService.sendEmailInvitations(1, 1, List.of("f.smith@tcu.edu"), "instructor"))
                .willReturn(Map.of("invited", List.of("f.smith@tcu.edu"), "failed", List.of(), "alreadyExists", List.of()));

        // When: no exception, so the invitation emailed before John is not rolled back
        Map<String, Object> result = this.instructorService.inviteOrAddInstructorsToSection(1, 1,
                List.of("f.smith@tcu.edu", "j.smith@abc.edu", "t.cook@abc.edu"));

        // Then
        assertThat((List<String>) result.get("invited")).containsExactly("f.smith@tcu.edu");
        assertThat((List<String>) result.get("notAnInstructor")).containsExactly("j.smith@abc.edu");
        assertThat((List<String>) result.get("added")).containsExactly("t.cook@abc.edu");
        assertThat((List<String>) result.get("alreadyExists")).isEmpty();
        assertThat((List<String>) result.get("failed")).isEmpty();
        assertThat(this.section.getInstructors()).contains(tim).hasSize(3);
        assertThat(this.course.getInstructors()).contains(tim);
    }

    @Test
    void testInviteOrAddInstructorsToSectionDropsNullBlankAndRepeatedEntries() {
        // Given: a null, a blank entry, and Bill's address twice in two casings. Bill already teaches Section 1.
        Instructor bill = this.instructors.get(1);
        given(this.sectionService.findSectionById(1)).willReturn(this.section);
        given(this.userService.findUserByEmail("b.gates@tcu.edu")).willReturn(Optional.of(bill));

        // When: no 500 from the null, and the blank entry is not reported as failed
        Map<String, Object> result = this.instructorService.inviteOrAddInstructorsToSection(1, 1,
                Arrays.asList(null, "  ", "B.Gates@tcu.edu", "b.gates@tcu.edu"));

        // Then: Bill is handled once, and nothing else is reported
        assertThat((List<String>) result.get("alreadyExists")).containsExactly("b.gates@tcu.edu");
        assertThat((List<String>) result.get("failed")).isEmpty();
        assertThat((List<String>) result.get("invited")).isEmpty();
        verify(this.userService, times(1)).findUserByEmail(anyString());
        verifyNoInteractions(this.userInvitationService);
    }

    @Test
    void testInviteOrAddInstructorsToSectionRefusesAMalformedEntry() {
        // Given: the use case's bad example, after a good address
        given(this.sectionService.findSectionById(1)).willReturn(this.section);

        // When
        InvalidEmailAddressesException exception = assertThrows(InvalidEmailAddressesException.class,
                () -> this.instructorService.inviteOrAddInstructorsToSection(1, 1, List.of("f.smith@tcu.edu", "john.doe.tcu.edu")));

        // Then: the refusal names only the bad entry, and nobody is looked up, added or emailed
        assertThat(exception.getAddresses()).containsExactly("john.doe.tcu.edu");
        verifyNoInteractions(this.userService, this.userInvitationService);
        assertThat(this.section.getInstructors()).hasSize(2);
    }

    @Test
    void testInviteOrAddInstructorsToSectionReportsAnAddressThatCouldNotBeEmailed() {
        // Given: f.smith@tcu.edu has no account, and the mail server refuses its invitation
        given(this.sectionService.findSectionById(1)).willReturn(this.section);
        given(this.userService.findUserByEmail("f.smith@tcu.edu")).willReturn(Optional.empty());
        given(this.userInvitationService.sendEmailInvitations(1, 1, List.of("f.smith@tcu.edu"), "instructor"))
                .willReturn(Map.of("invited", List.of(), "failed", List.of("f.smith@tcu.edu"), "alreadyExists", List.of()));

        // When
        Map<String, Object> result = this.instructorService.inviteOrAddInstructorsToSection(1, 1, List.of("f.smith@tcu.edu"));

        // Then
        assertThat((List<String>) result.get("failed")).containsExactly("f.smith@tcu.edu");
        assertThat((List<String>) result.get("invited")).isEmpty();
    }

}