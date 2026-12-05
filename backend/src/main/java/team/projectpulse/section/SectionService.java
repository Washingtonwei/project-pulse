package team.projectpulse.section;

import team.projectpulse.instructor.Instructor;
import team.projectpulse.rubric.Rubric;
import team.projectpulse.rubric.RubricService;
import team.projectpulse.system.UserUtils;
import team.projectpulse.system.exception.ObjectNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Map;

@Service
@Transactional
public class SectionService {

    private final SectionRepository sectionRepository;
    private final RubricService rubricService;
    private final UserUtils userUtils;


    public SectionService(SectionRepository sectionRepository, RubricService rubricService, UserUtils userUtils) {
        this.sectionRepository = sectionRepository;
        this.rubricService = rubricService;
        this.userUtils = userUtils;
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
        Section oldSection = findSectionById(sectionId);
        oldSection.setSectionName(update.getSectionName());
        oldSection.setStartDate(update.getStartDate());
        oldSection.setEndDate(update.getEndDate());
        oldSection.setActive(update.isActive());
        oldSection.setWarWeeklyDueDay(update.getWarWeeklyDueDay());
        oldSection.setWarDueTime(update.getWarDueTime());
        oldSection.setPeerEvaluationWeeklyDueDay(update.getPeerEvaluationWeeklyDueDay());
        oldSection.setPeerEvaluationDueTime(update.getPeerEvaluationDueTime());
        return this.sectionRepository.save(oldSection);
    }

    public void deleteSection(Integer sectionId) {
        findSectionById(sectionId);
        this.sectionRepository.deleteById(sectionId);
    }

    public void setUpActiveWeeks(Integer sectionId, List<String> activeWeeks) {
        Section oldSection = findSectionById(sectionId);
        oldSection.setActiveWeeks(activeWeeks);
        this.sectionRepository.save(oldSection);
    }

    public void assignRubric(Integer sectionId, Integer rubricId) {
        Rubric rubric = this.rubricService.findRubricById(rubricId);
        Section oldSection = findSectionById(sectionId);
        oldSection.setRubric(rubric);
        this.sectionRepository.save(oldSection);
    }

    public List<Instructor> getInstructors(Integer sectionId) {
        Section section = findSectionById(sectionId);
        return List.copyOf(section.getInstructors());
    }

}
