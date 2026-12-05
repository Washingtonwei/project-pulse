package team.projectpulse.instructor;

import team.projectpulse.course.Course;
import team.projectpulse.course.CourseService;
import team.projectpulse.section.Section;
import team.projectpulse.section.SectionService;
import team.projectpulse.system.UserUtils;
import team.projectpulse.system.exception.ObjectNotFoundException;
import team.projectpulse.user.PeerEvaluationUser;
import team.projectpulse.user.UserService;
import team.projectpulse.user.userinvitation.UserInvitationService;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

@Service
@Transactional
public class InstructorService {

    private final InstructorRepository instructorRepository;
    private final UserInvitationService userInvitationService;
    private final PasswordEncoder passwordEncoder;
    private final SectionService sectionService;
    private final CourseService courseService;
    private final UserService userService;
    private final UserUtils userUtils;


    public InstructorService(InstructorRepository instructorRepository, UserInvitationService userInvitationService, PasswordEncoder passwordEncoder, SectionService sectionService, CourseService courseService, UserService userService, UserUtils userUtils) {
        this.instructorRepository = instructorRepository;
        this.userInvitationService = userInvitationService;
        this.passwordEncoder = passwordEncoder;
        this.sectionService = sectionService;
        this.courseService = courseService;
        this.userService = userService;
        this.userUtils = userUtils;
    }

    public Page<Instructor> findByCriteria(Map<String, String> searchCriteria, Pageable pageable) {
        Instructor instructor = this.userUtils.getInstructor();

        Course course = instructor.getDefaultCourse();

        Specification<Instructor> spec = Specification.unrestricted(); // Start with an unrestricted specification, matching all objects.

        if (StringUtils.hasLength(searchCriteria.get("firstName"))) {
            spec = spec.and(InstructorSpecs.hasFirstName(searchCriteria.get("firstName")));
        }

        if (StringUtils.hasLength(searchCriteria.get("lastName"))) {
            spec = spec.and(InstructorSpecs.hasLastName(searchCriteria.get("lastName")));
        }

        if (StringUtils.hasLength(searchCriteria.get("email"))) {
            spec = spec.and(InstructorSpecs.hasEmail(searchCriteria.get("email")));
        }

        spec = spec.and(InstructorSpecs.hasCourse(course)); // Only show instructors that belong to the default course of the instructor

        return this.instructorRepository.findAll(spec, pageable);
    }

    public Instructor findInstructorById(Integer instructorId) {
        return this.instructorRepository.findById(instructorId)
                .orElseThrow(() -> new ObjectNotFoundException("instructor", instructorId));
    }

    public Instructor saveInstructor(Instructor newInstructor, Integer courseId, Integer sectionId, String registrationToken, String role) {
        // Validate user invitation
        this.userInvitationService.validateUserInvitation(newInstructor.getEmail(), registrationToken, courseId, sectionId, role);

        // Password rule: At least 6 characters, contains at least one letter and one number.
        if (!newInstructor.getPassword().matches("^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{6,}$")) {
            throw new IllegalArgumentException("Password must contain at least one letter and one number, and at least 6 characters.");
        }

        // Add the instructor to the course and section
        Course course = this.courseService.findCourseById(courseId);
        course.addInstructor(newInstructor);
        Section section = this.sectionService.findSectionById(sectionId);
        section.addInstructor(newInstructor);

        // Set default course and section for the new instructor
        newInstructor.setDefaultCourse(course);
        newInstructor.setDefaultSection(section);

        newInstructor.setEnabled(true);
        newInstructor.setRoles("instructor");
        newInstructor.setPassword(this.passwordEncoder.encode(newInstructor.getPassword()));

        Instructor savedInstructor = this.instructorRepository.save(newInstructor);
        // Delete the user invitation after the instructor is saved.
        this.userInvitationService.deleteUserInvitation(newInstructor.getEmail());
        return savedInstructor;
    }

    public Instructor updateInstructor(Integer instructorId, Instructor update) {
        Instructor oldInstructor = findInstructorById(instructorId);

        // If the instructor is not an admin, then the instructor can only update her username, first name, last name, and email
        oldInstructor.setUsername(update.getUsername());
        oldInstructor.setFirstName(update.getFirstName());
        oldInstructor.setLastName(update.getLastName());
        oldInstructor.setEmail(update.getEmail());

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        // If the instructor is also an admin, then the instructor can update all the fields
        if (authentication.getAuthorities().stream().anyMatch(grantedAuthority -> "ROLE_admin".equals(grantedAuthority.getAuthority()))) {
            oldInstructor.setEnabled(update.isEnabled());
            oldInstructor.setRoles(update.getRoles());
        }

        return this.instructorRepository.save(oldInstructor);
    }

    public void deleteInstructor(Integer instructorId) {
        findInstructorById(instructorId);
        this.instructorRepository.deleteById(instructorId);
    }

    public void setDefaultSection(Integer sectionId) {
        Instructor instructor = this.userUtils.getInstructor();
        Section section = this.sectionService.findSectionById(sectionId);
        // Make sure the section belongs to the default course of the instructor
        if (!instructor.getDefaultCourse().getCourseId().equals(section.getCourse().getCourseId())) {
            throw new IllegalArgumentException("The section does not belong to the default course of the instructor. Change the default course first.");
        }
        instructor.setDefaultSection(section);
    }

    public void setDefaultCourse(Integer courseId) {
        Instructor instructor = this.userUtils.getInstructor();
        Course course = this.courseService.findCourseById(courseId);
        instructor.setDefaultCourse(course);
        instructor.setDefaultSection(null); // Reset the default section
    }

    // Staffing a course section lives here, not in SectionService, so the dependency runs one way: this service
    // needs SectionService, and SectionService knows nothing of instructors' services (OI-104). The rules about
    // who may be added or removed belong to Section.addInstructor and Section.removeInstructor; these methods only
    // load, call, and let the transaction save the course section, which owns the section_instructor join table.

    public void assignInstructorToSection(Integer sectionId, Integer instructorId) {
        Instructor instructor = findInstructorById(instructorId);
        Section section = this.sectionService.findSectionById(sectionId);
        section.addInstructor(instructor);
    }

    public void removeInstructorFromSection(Integer sectionId, Integer instructorId) {
        Instructor instructor = findInstructorById(instructorId);
        Section section = this.sectionService.findSectionById(sectionId);
        section.removeInstructor(instructor);
    }

    public Map<String, Object> inviteOrAddInstructorsToSection(Integer courseId, Integer sectionId, List<String> emails) {
        Section section = this.sectionService.findSectionById(sectionId);
        Course course = section.getCourse();

        List<String> addedEmails = new ArrayList<>(); // Emails of instructors added directly, no need to send invitation
        List<String> invitedEmails = new ArrayList<>(); // Emails of instructors invited, need to send invitation email
        List<String> alreadyExistsEmails = new ArrayList<>(); // Emails of instructors already in the section, no need to add or invite
        List<String> failedEmails = new ArrayList<>(); // Emails that are invited but whose invitation email could not be delivered

        for (String rawEmail : emails) {
            // Normalized exactly as the invitation path normalizes, so the account lookup here, the invitation
            // written there, and the buckets reported back all speak about the same string. Without this the
            // comparison below misses: the service answers with the normalized address while this loop still
            // holds what the course admin typed, and a successful invitation is reported as a failure.
            String email = rawEmail.strip().toLowerCase(Locale.ROOT);

            // Check if user with this email already exists
            PeerEvaluationUser existingUser = this.userService.findUserByEmail(email).orElse(null);

            if (existingUser != null) {
                // User exists - check if they're an instructor
                if (existingUser instanceof Instructor) {
                    Instructor instructor = (Instructor) existingUser;
                    // Check if already assigned to this section
                    if (section.getInstructors().contains(instructor)) {
                        alreadyExistsEmails.add(email);
                    } else {
                        // Add instructor to section
                        section.addInstructor(instructor);
                        // Also ensure instructor is assigned to the course
                        course.addInstructor(instructor);
                        addedEmails.add(email);
                    }
                } else {
                    // User exists but is not an instructor - cannot add
                    throw new IllegalArgumentException("User with email " + email + " exists but is not an instructor");
                }
            } else {
                // User doesn't exist - send invitation. An address whose email could not be delivered is reported
                // separately rather than counted as invited, so the course admin knows to retry it.
                // Branch on what the callee says it invited. An empty "failed" is not the same statement: the
                // service also skips an address that already has an account, and reporting that as invited would
                // tell the course admin an email went out when none did.
                Map<String, List<String>> invitationResult = this.userInvitationService.sendEmailInvitations(courseId, sectionId, List.of(email), "instructor");
                if (invitationResult.get("invited").contains(email)) {
                    invitedEmails.add(email);
                } else {
                    failedEmails.add(email);
                }
            }
        }

        Map<String, Object> result = new HashMap<>();
        result.put("added", addedEmails);
        result.put("invited", invitedEmails);
        result.put("alreadyExists", alreadyExistsEmails);
        result.put("failed", failedEmails);
        return result;
    }

}
