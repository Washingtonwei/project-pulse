package team.projectpulse.section;

import team.projectpulse.course.Course;
import team.projectpulse.instructor.Instructor;
import team.projectpulse.instructor.InstructorRepository;
import team.projectpulse.rubric.Rubric;
import team.projectpulse.rubric.RubricRepository;
import team.projectpulse.system.UserUtils;
import team.projectpulse.system.exception.ObjectNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import team.projectpulse.user.PeerEvaluationUser;
import team.projectpulse.user.UserRepository;
import team.projectpulse.user.userinvitation.UserInvitationService;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

@Service
@Transactional
public class SectionService {

    private final SectionRepository sectionRepository;
    private final RubricRepository rubricRepository;
    private final InstructorRepository instructorRepository;
    private final UserUtils userUtils;
    private final UserRepository userRepository;
    private final UserInvitationService userInvitationService;


    public SectionService(SectionRepository sectionRepository, RubricRepository rubricRepository, InstructorRepository instructorRepository, UserUtils userUtils, UserRepository userRepository, UserInvitationService userInvitationService) {
        this.sectionRepository = sectionRepository;
        this.rubricRepository = rubricRepository;
        this.instructorRepository = instructorRepository;
        this.userUtils = userUtils;
        this.userRepository = userRepository;
        this.userInvitationService = userInvitationService;
    }

    public Page<Section> findByCriteria(Map<String, String> searchCriteria, Pageable pageable) {
        Integer courseId = this.userUtils.getUserCourseId();

        Specification<Section> spec = Specification.unrestricted(); // Start with an unrestricted specification, matching all objects.

        if (StringUtils.hasLength(searchCriteria.get("sectionName"))) {
            spec = spec.and(SectionSpecs.containsSectionName(searchCriteria.get("sectionName")));
        }

        if (StringUtils.hasLength(searchCriteria.get("isActive"))) {
            String activeStr = searchCriteria.get("isActive").toLowerCase();
            if ("true".equals(activeStr) || "false".equals(activeStr)) {
                Boolean isActive = Boolean.valueOf(activeStr);
                spec = spec.and(SectionSpecs.hasActiveStatus(isActive));
            }
        }

        spec = spec.and(SectionSpecs.belongsToCourse(courseId)); // Only show sections that belong to the default course of the instructor

        return this.sectionRepository.findAll(spec, pageable);
    }

    public Section findSectionById(Integer sectionId) {
        return this.sectionRepository.findById(sectionId)
                .orElseThrow(() -> new ObjectNotFoundException("section", sectionId));
    }

    /**
     * Find sections with students that are eligible for weekly reminders in a given week.
     * <p>
     * Eligible sections are active sections that have the given week in their activeWeeks list.
     * This is eager loading.
     *
     * @return
     */
    public List<Section> findReminderEligibleSectionsForWeek(String weekKey) {
        return this.sectionRepository.findReminderEligibleSectionsForWeek(weekKey);
    }

    public Section saveSection(Section newSection) {
        return this.sectionRepository.save(newSection);
    }

    public Section updateSection(Integer sectionId, Section update) {
        return this.sectionRepository.findById(sectionId)
                .map(oldSection -> {
                    oldSection.setSectionName(update.getSectionName());
                    oldSection.setStartDate(update.getStartDate());
                    oldSection.setEndDate(update.getEndDate());
                    oldSection.setActive(update.isActive());
                    oldSection.setWarWeeklyDueDay(update.getWarWeeklyDueDay());
                    oldSection.setWarDueTime(update.getWarDueTime());
                    oldSection.setPeerEvaluationWeeklyDueDay(update.getPeerEvaluationWeeklyDueDay());
                    oldSection.setPeerEvaluationDueTime(update.getPeerEvaluationDueTime());
                    return this.sectionRepository.save(oldSection);
                })
                .orElseThrow(() -> new ObjectNotFoundException("section", sectionId));
    }

    public void deleteSection(Integer sectionId) {
        this.sectionRepository.findById(sectionId)
                .orElseThrow(() -> new ObjectNotFoundException("section", sectionId));
        this.sectionRepository.deleteById(sectionId);
    }

    public void setUpActiveWeeks(Integer sectionId, List<String> activeWeeks) {
        this.sectionRepository.findById(sectionId)
                .map(oldSection -> {
                    oldSection.setActiveWeeks(activeWeeks);
                    return this.sectionRepository.save(oldSection);
                })
                .orElseThrow(() -> new ObjectNotFoundException("section", sectionId));
    }

    public void assignRubric(Integer sectionId, Integer rubricId) {
        Rubric rubric = this.rubricRepository.findById(rubricId)
                .orElseThrow(() -> new ObjectNotFoundException("rubric", rubricId));
        this.sectionRepository.findById(sectionId)
                .map(oldSection -> {
                    oldSection.setRubric(rubric);
                    return this.sectionRepository.save(oldSection);
                })
                .orElseThrow(() -> new ObjectNotFoundException("section", sectionId));
    }

    public void assignInstructor(Integer sectionId, Integer instructorId) {
        Instructor instructor = this.instructorRepository.findById(instructorId)
                .orElseThrow(() -> new ObjectNotFoundException("instructor", instructorId));
        this.sectionRepository.findById(sectionId)
                .map(oldSection -> {
                    oldSection.addInstructor(instructor); // No need to check if the instructor is already in the section since it is a set
                    return this.sectionRepository.save(oldSection);
                })
                .orElseThrow(() -> new ObjectNotFoundException("section", sectionId));
    }

    public List<Instructor> getInstructors(Integer sectionId) {
        Section section = this.sectionRepository.findById(sectionId)
                .orElseThrow(() -> new ObjectNotFoundException("section", sectionId));
        return List.copyOf(section.getInstructors());
    }

    public void removeInstructor(Integer sectionId, Integer instructorId) {
        Instructor instructor = this.instructorRepository.findById(instructorId)
                .orElseThrow(() -> new ObjectNotFoundException("instructor", instructorId));
        this.sectionRepository.findById(sectionId)
                .map(oldSection -> {
                    // Check if the instructor is in the section
                    if (oldSection.getInstructors().contains(instructor)) {
                        // Prevent removal if this is the last instructor
                        if (oldSection.getInstructors().size() <= 1) {
                            throw new IllegalStateException("Cannot remove the last instructor from the section");
                        }
                        oldSection.removeInstructor(instructor);
                    }
                    return this.sectionRepository.save(oldSection);
                })
                .orElseThrow(() -> new ObjectNotFoundException("section", sectionId));
    }

    public Map<String, Object> inviteOrAddInstructors(Integer courseId, Integer sectionId, List<String> emails) {
        Section section = this.sectionRepository.findById(sectionId)
                .orElseThrow(() -> new ObjectNotFoundException("section", sectionId));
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
            PeerEvaluationUser existingUser = this.userRepository.findByEmail(email).orElse(null);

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

        this.sectionRepository.save(section);

        Map<String, Object> result = new HashMap<>();
        result.put("added", addedEmails);
        result.put("invited", invitedEmails);
        result.put("alreadyExists", alreadyExistsEmails);
        result.put("failed", failedEmails);
        return result;
    }

}
