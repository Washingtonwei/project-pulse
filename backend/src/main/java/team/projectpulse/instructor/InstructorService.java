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

    /**
     * Invites or adds instructors to a course section (UC-INS-invite-instructors), deciding per address by what it
     * belongs to. For "f.smith@tcu.edu; j.smith@abc.edu; t.cook@abc.edu" on course section 2: f.smith@tcu.edu has no
     * account and is emailed an invitation; John Smith is a student and is reported, not refused; Tim, an instructor
     * of another course, is added to course section 2 and to its course. An instructor account is an
     * {@link Instructor}, whatever its roles and whether it is enabled. The course is always the course section's
     * own; {@code courseId} only goes into the invitation (OI-95).
     *
     * @return five lists of lowercased addresses, in the order first sent: "added", "invited", "alreadyExists"
     * (already instructors of the course section, 10b), "notAnInstructor" (10c), and "failed" (not emailed, 10a)
     * @throws team.projectpulse.system.exception.InvalidEmailAddressesException if any entry is not an email address
     * (4a); nothing is then looked up, added or sent
     */
    public Map<String, Object> inviteOrAddInstructorsToSection(Integer courseId, Integer sectionId, List<String> emails) {
        Section section = this.sectionService.findSectionById(sectionId);
        Course course = section.getCourse();

        // The whole batch is cleaned and checked before any address is handled, so a batch is either refused whole
        // (4a) or handled whole, and no address can stop the loop below partway through. Stopping partway used to roll
        // back invitations already emailed and leave their links dead (OI-54). Cleaning matches the student route:
        // null and blank entries dropped, the rest stripped, checked as typed, then lowercased and de-duplicated.
        // For [" F.Smith@tcu.edu ", null, "", "f.smith@tcu.edu", "john.doe.tcu.edu"] the check refuses the batch
        // naming "john.doe.tcu.edu", and nobody is looked up, added or emailed; without that last entry the loop
        // sees the one address "f.smith@tcu.edu".
        List<String> trimmedEmails = emails.stream()
                .filter(email -> email != null && !email.isBlank())
                .map(String::strip)
                .toList();
        UserInvitationService.requireWellFormed(trimmedEmails);
        // Lowercased here exactly as the invitation path lowercases, so the account lookup, the invitation written
        // there, and the groups reported back all speak about the same string.
        List<String> normalizedEmails = trimmedEmails.stream()
                .map(email -> email.toLowerCase(Locale.ROOT))
                .distinct()
                .toList();

        List<String> addedEmails = new ArrayList<>(); // Instructors added directly, no invitation needed
        List<String> invitedEmails = new ArrayList<>(); // Addresses with no account, emailed an invitation
        List<String> alreadyExistsEmails = new ArrayList<>(); // Instructors already in the course section (10b)
        List<String> notAnInstructorEmails = new ArrayList<>(); // Accounts that are not an instructor's (10c)
        List<String> failedEmails = new ArrayList<>(); // Invited, but the invitation email could not be delivered (10a)

        for (String email : normalizedEmails) {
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
                    // An account that is not an instructor's, such as John Smith's student account: neither added
                    // nor invited, and the loop goes on, so the instructors after him still get their place or their
                    // invitation (10c).
                    notAnInstructorEmails.add(email);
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
        result.put("notAnInstructor", notAnInstructorEmails);
        result.put("failed", failedEmails);
        return result;
    }

}
