package team.projectpulse.section;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import team.projectpulse.instructor.Instructor;
import team.projectpulse.team.Team;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * The course section's staffing rules, which live on the entity so that every path that adds or removes an
 * instructor obeys them (OI-104).
 */
class SectionTest {

    private Section section2;
    private Instructor bingyang;
    private Instructor bill;

    @BeforeEach
    void setUp() {
        // Course section 2 as the dev seed staffs it: Bingyang and Bill
        this.section2 = new Section();
        this.section2.setSectionId(2);
        this.bingyang = new Instructor("bingyang", "Bingyang", "Wei", "b.wei@abc.edu", "123456", true, "admin instructor");
        this.bill = new Instructor("bill", "Bill", "Gates", "b.gates@abc.edu", "123456", true, "instructor");
        this.section2.addInstructor(this.bingyang);
        this.section2.addInstructor(this.bill);
    }

    @Test
    void addingAnInstructorTwiceKeepsOneEntryOnBothEnds() {
        this.section2.addInstructor(this.bill);

        assertThat(this.section2.getInstructors()).containsExactlyInAnyOrder(this.bingyang, this.bill);
        assertThat(this.bill.getSections()).containsExactly(this.section2);
    }

    @Test
    void removingAnInstructorTakesThemOffThisCourseSectionsTeamsAndClearsTheirDefault() {
        // Bill supervises Team Alpha in course section 2 and Team Beta in course section 3
        Team alpha = new Team("Team Alpha", "", "");
        this.section2.addTeam(alpha);
        alpha.addInstructor(this.bill);
        Section section3 = new Section();
        section3.setSectionId(3);
        section3.addInstructor(this.bill);
        Team beta = new Team("Team Beta", "", "");
        section3.addTeam(beta);
        beta.addInstructor(this.bill);
        this.bill.setDefaultSection(this.section2);

        this.section2.removeInstructor(this.bill);

        assertThat(this.section2.getInstructors()).containsExactly(this.bingyang);
        assertThat(this.bill.getSections()).containsExactly(section3);
        assertThat(alpha.getInstructor()).isNull();
        assertThat(beta.getInstructor()).isSameAs(this.bill);
        assertThat(this.bill.getDefaultSection()).isNull();
    }

    @Test
    void removingTheLastInstructorIsRefused() {
        this.section2.removeInstructor(this.bill);

        assertThatThrownBy(() -> this.section2.removeInstructor(this.bingyang))
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("Cannot remove the last instructor from the section");
        assertThat(this.section2.getInstructors()).containsExactly(this.bingyang);
    }

    @Test
    void removingAnInstructorWhoIsNotHereChangesNothing() {
        // Course section 3 has Bill only; Bingyang was never on it, so nothing is removed and nothing is refused
        Section section3 = new Section();
        section3.setSectionId(3);
        section3.addInstructor(this.bill);

        section3.removeInstructor(this.bingyang);

        assertThat(section3.getInstructors()).containsExactly(this.bill);
        assertThat(this.bingyang.getSections()).containsExactly(this.section2);
    }

}
