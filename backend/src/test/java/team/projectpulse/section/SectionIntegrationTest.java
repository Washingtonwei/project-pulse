package team.projectpulse.section;

import tools.jackson.databind.json.JsonMapper;
import team.projectpulse.AbstractIntegrationTest;
import team.projectpulse.system.StatusCode;
import team.projectpulse.user.userinvitation.UserInvitationRepository;
import org.hamcrest.Matchers;
import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@DisplayName("Integration tests for Section API endpoints")
class SectionIntegrationTest extends AbstractIntegrationTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    JsonMapper jsonMapper;

    @Autowired
    UserInvitationRepository userInvitationRepository;

    String adminBingyangToken;

    String instructorBillToken;

    String studentJohnToken;

    String adminTimToken;

    @Value("${api.endpoint.base-url}")
    String baseUrl;

    @BeforeEach
    void setUp() throws Exception {
        ResultActions resultActions = this.mockMvc.perform(post(this.baseUrl + "/users/login").with(httpBasic("b.wei@abc.edu", "123456"))); // httpBasic() is from spring-security-test.
        MvcResult mvcResult = resultActions.andDo(print()).andReturn();
        String contentAsString = mvcResult.getResponse().getContentAsString();
        JSONObject json = new JSONObject(contentAsString);
        this.adminBingyangToken = "Bearer " + json.getJSONObject("data").getString("token");

        resultActions = this.mockMvc.perform(post(this.baseUrl + "/users/login").with(httpBasic("b.gates@abc.edu", "123456"))); // httpBasic() is from spring-security-test.
        mvcResult = resultActions.andDo(print()).andReturn();
        contentAsString = mvcResult.getResponse().getContentAsString();
        json = new JSONObject(contentAsString);
        this.instructorBillToken = "Bearer " + json.getJSONObject("data").getString("token");

        resultActions = this.mockMvc.perform(post(this.baseUrl + "/users/login").with(httpBasic("j.smith@abc.edu", "123456"))); // httpBasic() is from spring-security-test.
        mvcResult = resultActions.andDo(print()).andReturn();
        contentAsString = mvcResult.getResponse().getContentAsString();
        json = new JSONObject(contentAsString);
        this.studentJohnToken = "Bearer " + json.getJSONObject("data").getString("token");

        resultActions = this.mockMvc.perform(post(this.baseUrl + "/users/login").with(httpBasic("t.cook@abc.edu", "123456"))); // httpBasic() is from spring-security-test.
        mvcResult = resultActions.andDo(print()).andReturn();
        contentAsString = mvcResult.getResponse().getContentAsString();
        json = new JSONObject(contentAsString);
        this.adminTimToken = "Bearer " + json.getJSONObject("data").getString("token");
    }

    @Test
    void adminBingyangFindSectionsByCriteria() throws Exception {
        // Given
        Map<String, String> searchCriteria = new HashMap<>();
        searchCriteria.put("sectionName", "2023");
        String json = this.jsonMapper.writeValueAsString(searchCriteria);

        MultiValueMap<String, String> requestParams = new LinkedMultiValueMap<>();
        requestParams.add("page", "0");
        requestParams.add("size", "5");
        requestParams.add("sort", "sectionName,asc");

        // When and then
        this.mockMvc.perform(post(this.baseUrl + "/sections/search").contentType(MediaType.APPLICATION_JSON).content(json).params(requestParams).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.adminBingyangToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.message").value("Find sections successfully"))
                .andExpect(jsonPath("$.data.content", Matchers.hasSize(2)));
    }

    @Test
    void adminBingyangFindActiveSectionsByCriteria() throws Exception {
        // Given
        Map<String, String> searchCriteria = new HashMap<>();
        searchCriteria.put("isActive", "true");
        String json = this.jsonMapper.writeValueAsString(searchCriteria);

        MultiValueMap<String, String> requestParams = new LinkedMultiValueMap<>();
        requestParams.add("page", "0");
        requestParams.add("size", "5");
        requestParams.add("sort", "sectionName,asc");

        // When and then
        this.mockMvc.perform(post(this.baseUrl + "/sections/search").contentType(MediaType.APPLICATION_JSON).content(json).params(requestParams).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.adminBingyangToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.message").value("Find sections successfully"))
                .andExpect(jsonPath("$.data.content", Matchers.hasSize(2)));
    }

    @Test
    void instructorBillFindSectionsByCriteria() throws Exception {
        // Given
        Map<String, String> searchCriteria = new HashMap<>();
        String json = this.jsonMapper.writeValueAsString(searchCriteria);

        // When and then
        this.mockMvc.perform(post(this.baseUrl + "/sections/search").contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.instructorBillToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.message").value("Find sections successfully"))
                .andExpect(jsonPath("$.data.content", Matchers.hasSize(2)));
    }

    @Test
    void adminTimFindSectionsByCriteria() throws Exception {
        // Given
        Map<String, String> searchCriteria = new HashMap<>();
        String json = this.jsonMapper.writeValueAsString(searchCriteria);

        MultiValueMap<String, String> requestParams = new LinkedMultiValueMap<>();
        requestParams.add("page", "0");
        requestParams.add("size", "5");
        requestParams.add("sort", "sectionName,asc");

        // When and then
        this.mockMvc.perform(post(this.baseUrl + "/sections/search").contentType(MediaType.APPLICATION_JSON).content(json).params(requestParams).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.adminTimToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.message").value("Find sections successfully"))
                .andExpect(jsonPath("$.data.content", Matchers.hasSize(1)));
    }

    @Test
    void adminBingyangFindSectionById() throws Exception {
        this.mockMvc.perform(get(this.baseUrl + "/sections/2").contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.adminBingyangToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.message").value("Find section successfully"))
                .andExpect(jsonPath("$.data.sectionId").value(2))
                .andExpect(jsonPath("$.data.sectionName").value("2023-2024"))
                .andExpect(jsonPath("$.data.startDate").value("07-31-2023"))
                .andExpect(jsonPath("$.data.endDate").value("10-06-2024"))
                .andExpect(jsonPath("$.data.rubricName").value("Peer Eval Rubric v1"));
    }

    @Test
    void studentJohnFindSectionById() throws Exception {
        this.mockMvc.perform(get(this.baseUrl + "/sections/2").contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentJohnToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.message").value("Find section successfully"))
                .andExpect(jsonPath("$.data.sectionId").value(2))
                .andExpect(jsonPath("$.data.sectionName").value("2023-2024"))
                .andExpect(jsonPath("$.data.startDate").value("07-31-2023"))
                .andExpect(jsonPath("$.data.endDate").value("10-06-2024"))
                .andExpect(jsonPath("$.data.rubricName").value("Peer Eval Rubric v1"));
    }

    @Test
    void studentJohnFindSectionById1() throws Exception {
        this.mockMvc.perform(get(this.baseUrl + "/sections/1").contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentJohnToken))
                .andExpect(jsonPath("$.flag").value(false))
                .andExpect(jsonPath("$.code").value(StatusCode.FORBIDDEN))
                .andExpect(jsonPath("$.message").value("No permission."));
    }

    @Test
    void instructorBillFindSectionById3() throws Exception {
        this.mockMvc.perform(get(this.baseUrl + "/sections/3").contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.instructorBillToken))
                .andExpect(jsonPath("$.flag").value(false))
                .andExpect(jsonPath("$.code").value(StatusCode.FORBIDDEN))
                .andExpect(jsonPath("$.message").value("No permission."));
    }

    @Test

    void instructorBillFindSectionById2() throws Exception {
        this.mockMvc.perform(get(this.baseUrl + "/sections/2").contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.instructorBillToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.message").value("Find section successfully"))
                .andExpect(jsonPath("$.data.sectionId").value(2))
                .andExpect(jsonPath("$.data.sectionName").value("2023-2024"))
                .andExpect(jsonPath("$.data.startDate").value("07-31-2023"))
                .andExpect(jsonPath("$.data.endDate").value("10-06-2024"))
                .andExpect(jsonPath("$.data.rubricName").value("Peer Eval Rubric v1"));
    }

    @Test
    void adminTimFindSectionById() throws Exception {
        this.mockMvc.perform(get(this.baseUrl + "/sections/2").contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.adminTimToken))
                .andExpect(jsonPath("$.flag").value(false))
                .andExpect(jsonPath("$.code").value(StatusCode.FORBIDDEN))
                .andExpect(jsonPath("$.message").value("No permission."));
    }

    @Test

    void adminBingyangAddSection() throws Exception {
        // Given
        Map<String, Object> sectionDto = new HashMap<>();
        sectionDto.put("sectionName", "2024-2025");
        sectionDto.put("startDate", "08-19-2024");
        sectionDto.put("endDate", "04-28-2025");
        sectionDto.put("courseId", 1);
        sectionDto.put("isActive", true);
        sectionDto.put("warWeeklyDueDay", "MONDAY");
        sectionDto.put("warDueTime", "10:00");
        sectionDto.put("peerEvaluationWeeklyDueDay", "TUESDAY");
        sectionDto.put("peerEvaluationDueTime", "15:00");

        String json = this.jsonMapper.writeValueAsString(sectionDto);

        // When and then
        this.mockMvc.perform(post(this.baseUrl + "/sections").contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.adminBingyangToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.message").value("Add section successfully"))
                .andExpect(jsonPath("$.data.sectionId").isNotEmpty())
                .andExpect(jsonPath("$.data.sectionName").value("2024-2025"))
                .andExpect(jsonPath("$.data.startDate").value("08-19-2024"))
                .andExpect(jsonPath("$.data.endDate").value("04-28-2025"))
                .andExpect(jsonPath("$.data.courseId").value("1"))
                .andExpect(jsonPath("$.data.isActive").value(true))
                .andExpect(jsonPath("$.data.warWeeklyDueDay").value("MONDAY"))
                .andExpect(jsonPath("$.data.warDueTime").value("10:00"))
                .andExpect(jsonPath("$.data.peerEvaluationWeeklyDueDay").value("TUESDAY"))
                .andExpect(jsonPath("$.data.peerEvaluationDueTime").value("15:00"));

        Map<String, String> searchCriteria = new HashMap<>();
        json = this.jsonMapper.writeValueAsString(searchCriteria);

        this.mockMvc.perform(post(this.baseUrl + "/sections/search").contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.adminBingyangToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.message").value("Find sections successfully"))
                .andExpect(jsonPath("$.data.content", Matchers.hasSize(3)));
    }

    @Test
    void instructorBillAddSection() throws Exception {
        // Given
        Map<String, Object> sectionDto = new HashMap<>();
        sectionDto.put("sectionName", "2024-2025");
        sectionDto.put("startDate", "08-19-2024");
        sectionDto.put("endDate", "04-28-2025");
        sectionDto.put("courseId", 1);
        sectionDto.put("isActive", true);
        sectionDto.put("warWeeklyDueDay", "MONDAY");
        sectionDto.put("warDueTime", "10:00");
        sectionDto.put("peerEvaluationWeeklyDueDay", "TUESDAY");
        sectionDto.put("peerEvaluationDueTime", "15:00");

        String json = this.jsonMapper.writeValueAsString(sectionDto);

        // When and then
        this.mockMvc.perform(post(this.baseUrl + "/sections").contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.instructorBillToken))
                .andExpect(jsonPath("$.flag").value(false))
                .andExpect(jsonPath("$.code").value(StatusCode.FORBIDDEN))
                .andExpect(jsonPath("$.message").value("No permission."));
    }

    @Test

    void adminBingyangUpdateSection() throws Exception {
        // Given
        Map<String, Object> sectionDto = new HashMap<>();
        sectionDto.put("sectionName", "2023-2024 (updated)"); // Updated sectionName
        sectionDto.put("startDate", "08-16-2023"); // Updated startDate
        sectionDto.put("endDate", "04-30-2024"); // Updated endDate
        sectionDto.put("isActive", false); // Updated isActive
        sectionDto.put("warWeeklyDueDay", "MONDAY");
        sectionDto.put("warDueTime", "10:00"); // Updated warDueTime
        sectionDto.put("peerEvaluationWeeklyDueDay", "TUESDAY");
        sectionDto.put("peerEvaluationDueTime", "15:00"); // Updated peerEvaluationDueTime

        String json = this.jsonMapper.writeValueAsString(sectionDto);

        // When and then
        this.mockMvc.perform(put(this.baseUrl + "/sections/2").contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.adminBingyangToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.message").value("Update section successfully"))
                .andExpect(jsonPath("$.data.sectionId").value(2))
                .andExpect(jsonPath("$.data.sectionName").value("2023-2024 (updated)"))
                .andExpect(jsonPath("$.data.startDate").value("08-16-2023"))
                .andExpect(jsonPath("$.data.endDate").value("04-30-2024"))
                .andExpect(jsonPath("$.data.courseId").value(1))
                .andExpect(jsonPath("$.data.isActive").value(false))
                .andExpect(jsonPath("$.data.warWeeklyDueDay").value("MONDAY"))
                .andExpect(jsonPath("$.data.warDueTime").value("10:00"))
                .andExpect(jsonPath("$.data.peerEvaluationWeeklyDueDay").value("TUESDAY"))
                .andExpect(jsonPath("$.data.peerEvaluationDueTime").value("15:00"));
    }

    @Test
    void adminTimUpdateSection() throws Exception {
        // Given
        Map<String, Object> sectionDto = new HashMap<>();
        sectionDto.put("sectionName", "2023-2024 (updated)");
        sectionDto.put("startDate", "08-16-2023");
        sectionDto.put("endDate", "04-30-2024");

        String json = this.jsonMapper.writeValueAsString(sectionDto);

        // When and then
        this.mockMvc.perform(put(this.baseUrl + "/sections/2").contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.adminTimToken))
                .andExpect(jsonPath("$.flag").value(false))
                .andExpect(jsonPath("$.code").value(StatusCode.FORBIDDEN))
                .andExpect(jsonPath("$.message").value("No permission."));
    }

//    @Test
//    void deleteSection() {
//    }

    @Test
    void adminBingyangSetUpActiveWeeks() throws Exception {
        // Given
        List<String> activeWeeks = List.of("2023-W31", "2023-W32", "2023-W33", "2023-W34", "2023-W35");
        String json = this.jsonMapper.writeValueAsString(activeWeeks);

        // When and then
        this.mockMvc.perform(post(this.baseUrl + "/sections/2/weeks").contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.adminBingyangToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.message").value("Set active weeks successfully"));
    }

    @Test
    void instructorBillSetUpActiveWeeks() throws Exception {
        // Given
        List<String> activeWeeks = List.of("2023-W31", "2023-W32", "2023-W33", "2023-W34", "2023-W35");
        String json = this.jsonMapper.writeValueAsString(activeWeeks);

        // When and then
        this.mockMvc.perform(post(this.baseUrl + "/sections/2/weeks").contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.instructorBillToken))
                .andExpect(jsonPath("$.flag").value(false))
                .andExpect(jsonPath("$.code").value(StatusCode.FORBIDDEN))
                .andExpect(jsonPath("$.message").value("No permission."));
    }

    @Test
    void adminTimSetUpActiveWeeks() throws Exception {
        // Given
        List<String> activeWeeks = List.of("2023-W31", "2023-W32", "2023-W33", "2023-W34", "2023-W35");
        String json = this.jsonMapper.writeValueAsString(activeWeeks);

        // When and then
        this.mockMvc.perform(post(this.baseUrl + "/sections/2/weeks").contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.adminTimToken))
                .andExpect(jsonPath("$.flag").value(false))
                .andExpect(jsonPath("$.code").value(StatusCode.FORBIDDEN))
                .andExpect(jsonPath("$.message").value("No permission."));
    }

    @Test
    void adminBingyangAssignRubric() throws Exception {
        this.mockMvc.perform(put(this.baseUrl + "/sections/2/rubrics/1").contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.adminBingyangToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.message").value("Assign rubric successfully"));
    }

    @Test
    void adminTimAssignRubric() throws Exception {
        this.mockMvc.perform(put(this.baseUrl + "/sections/3/rubrics/1").contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.adminTimToken))
                .andExpect(jsonPath("$.flag").value(false))
                .andExpect(jsonPath("$.code").value(StatusCode.FORBIDDEN))
                .andExpect(jsonPath("$.message").value("No permission."));
    }

    @Test

    void adminBingyangAssignInstructor() throws Exception {
        this.mockMvc.perform(put(this.baseUrl + "/sections/1/instructors/2").contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.adminBingyangToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.message").value("Assign instructor successfully"));
    }

    @Test
    void adminTimAssignInstructor() throws Exception {
        this.mockMvc.perform(put(this.baseUrl + "/sections/3/instructors/2").contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.adminTimToken))
                .andExpect(jsonPath("$.flag").value(false))
                .andExpect(jsonPath("$.code").value(StatusCode.FORBIDDEN))
                .andExpect(jsonPath("$.message").value("No permission."));
    }

    @Test
    void adminBingyangRemoveInstructor() throws Exception {
        this.mockMvc.perform(delete(this.baseUrl + "/sections/2/instructors/1").contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.adminBingyangToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.message").value("Remove instructor successfully"));
    }

    @Test
    void adminBingyangRemoveInstructorBill() throws Exception {
        this.mockMvc.perform(delete(this.baseUrl + "/sections/2/instructors/2").contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.adminBingyangToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.message").value("Remove instructor successfully"));

        // Verify that instructor Bill is no longer assigned to section 2
        this.mockMvc.perform(get(this.baseUrl + "/sections/2/instructors").contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.adminBingyangToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.message").value("Get instructors successfully"))
                .andExpect(jsonPath("$.data", Matchers.hasSize(1)));
    }

    @Test
    void adminTimRemoveInstructor() throws Exception {
        this.mockMvc.perform(delete(this.baseUrl + "/sections/2/instructors/1").contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.adminTimToken))
                .andExpect(jsonPath("$.flag").value(false))
                .andExpect(jsonPath("$.code").value(StatusCode.FORBIDDEN))
                .andExpect(jsonPath("$.message").value("No permission."));
    }

    @Test
    void adminBingyangTestSendEmailInvitations() throws Exception {
        // Given
        List<String> emails = List.of("l.santos@abc.edu", "m.sharp@abc.edu");

        // Add params to the request
        MultiValueMap<String, String> requestParams = new LinkedMultiValueMap<>();
        requestParams.add("courseId", "1");

        String json = this.jsonMapper.writeValueAsString(emails);

        // When and then
        // The payload is asserted, not just the envelope: a delivery failure is now reported in "failed" rather
        // than thrown, so without these two lines this test would go green against a completely broken mail path.
        this.mockMvc.perform(post(this.baseUrl + "/sections/2/students/email-invitations").contentType(MediaType.APPLICATION_JSON).content(json).params(requestParams).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.adminBingyangToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.message").value("Send email invitation successfully"))
                .andExpect(jsonPath("$.data.invited").value(Matchers.contains("l.santos@abc.edu", "m.sharp@abc.edu")))
                .andExpect(jsonPath("$.data.failed").isEmpty())
                .andExpect(jsonPath("$.data.alreadyExists").isEmpty());
    }

    @Test
    @DisplayName("An address that already has an account is skipped rather than invited again")
    void adminBingyangInvitesAStudentWhoHasAlreadyRegistered() throws Exception {
        // j.smith@abc.edu is a seeded student who has registered; v.gordon@abc.edu has not. This is what
        // re-inviting a roster looks like, and the registered student must not be emailed a link she cannot use.
        // Submitted in a casing the roster happens to use, which the service normalizes before it does anything.
        // The stored account still carries whatever casing registration wrote, so the column collation is what
        // matches the two here; this exercises that against real MySQL, where the unit test stubs the repository
        // and so proves nothing about the query at all.
        List<String> emails = List.of("J.Smith@abc.edu", "v.gordon@abc.edu");

        MultiValueMap<String, String> requestParams = new LinkedMultiValueMap<>();
        requestParams.add("courseId", "1");

        String json = this.jsonMapper.writeValueAsString(emails);

        this.mockMvc.perform(post(this.baseUrl + "/sections/2/students/email-invitations").contentType(MediaType.APPLICATION_JSON).content(json).params(requestParams).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.adminBingyangToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.data.alreadyExists").value(Matchers.contains("j.smith@abc.edu")))
                .andExpect(jsonPath("$.data.invited").value(Matchers.contains("v.gordon@abc.edu")))
                .andExpect(jsonPath("$.data.failed").isEmpty());

        // And the skipped address left no invitation behind, so it cannot surface in the pending listing
        this.mockMvc.perform(get(this.baseUrl + "/sections/2/students/pending-invitations").accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.adminBingyangToken))
                .andExpect(jsonPath("$.data").value(Matchers.not(Matchers.hasItem("j.smith@abc.edu"))))
                .andExpect(jsonPath("$.data").value(Matchers.hasItem("v.gordon@abc.edu")));
    }

    @Test
    @DisplayName("A batch holding a malformed address is refused whole, naming the malformed entries")
    void adminBingyangInvitesABatchWithMalformedAddresses() throws Exception {
        // One good address and the use case's two bad examples (UC-STU-invite-students 4a)
        List<String> emails = List.of("v.gordon@abc.edu", "john.doe.tcu.edu", "john.doe@tcu.edu f.smith@tcu.edu");

        MultiValueMap<String, String> requestParams = new LinkedMultiValueMap<>();
        requestParams.add("courseId", "1");

        String json = this.jsonMapper.writeValueAsString(emails);

        this.mockMvc.perform(post(this.baseUrl + "/sections/2/students/email-invitations").contentType(MediaType.APPLICATION_JSON).content(json).params(requestParams).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.adminBingyangToken))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.flag").value(false))
                .andExpect(jsonPath("$.code").value(StatusCode.INVALID_ARGUMENT))
                .andExpect(jsonPath("$.message").value("These addresses are not valid email addresses"))
                .andExpect(jsonPath("$.data").value(Matchers.contains("john.doe.tcu.edu", "john.doe@tcu.edu f.smith@tcu.edu")));

        // Nothing was saved, not even the good address: the pending invitations are still only the seeded one
        this.mockMvc.perform(get(this.baseUrl + "/sections/2/students/pending-invitations").accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.adminBingyangToken))
                .andExpect(jsonPath("$.data").value(Matchers.contains("l.santos@abc.edu")));
    }

    @Test
    @DisplayName("A body of null is refused as malformed, not answered with a 500")
    void adminBingyangInvitesWithANullBody() throws Exception {
        MultiValueMap<String, String> requestParams = new LinkedMultiValueMap<>();
        requestParams.add("courseId", "1");

        this.mockMvc.perform(post(this.baseUrl + "/sections/2/students/email-invitations").contentType(MediaType.APPLICATION_JSON).content("null").params(requestParams).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.adminBingyangToken))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.flag").value(false))
                .andExpect(jsonPath("$.code").value(StatusCode.INVALID_ARGUMENT));
    }

    @Test
    @DisplayName("The course admin sees the students she invited who have not registered yet")
    void adminBingyangFindsPendingStudentInvitations() throws Exception {
        // The seeded data invites l.santos@abc.edu to section 2 as a student and e.musk@abc.edu as an instructor,
        // and neither has registered. Only the student invitation belongs in this listing.
        this.mockMvc.perform(get(this.baseUrl + "/sections/2/students/pending-invitations").accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.adminBingyangToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.message").value("Find pending invitations successfully"))
                .andExpect(jsonPath("$.data").value(Matchers.contains("l.santos@abc.edu")));
    }

    @Test
    @DisplayName("A course admin who does not own the section cannot see its pending invitations")
    void adminTimFindsPendingStudentInvitations() throws Exception {
        this.mockMvc.perform(get(this.baseUrl + "/sections/2/students/pending-invitations").accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.adminTimToken))
                .andExpect(jsonPath("$.flag").value(false))
                .andExpect(jsonPath("$.code").value(StatusCode.FORBIDDEN))
                .andExpect(jsonPath("$.message").value("No permission."));
    }

    @Test
    void adminTimTestSendEmailInvitations() throws Exception {
        // Given
        List<String> emails = List.of("l.santos@abc.edu", "m.sharp@abc.edu");

        // Add params to the request
        MultiValueMap<String, String> requestParams = new LinkedMultiValueMap<>();
        requestParams.add("courseId", "1");

        String json = this.jsonMapper.writeValueAsString(emails);

        // When and then
        this.mockMvc.perform(post(this.baseUrl + "/sections/2/students/email-invitations").contentType(MediaType.APPLICATION_JSON).content(json).params(requestParams).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.adminTimToken))
                .andExpect(jsonPath("$.flag").value(false))
                .andExpect(jsonPath("$.code").value(StatusCode.FORBIDDEN))
                .andExpect(jsonPath("$.message").value("No permission."));
    }

    @Test
    void adminBingyangGetInstructors() throws Exception {
        this.mockMvc.perform(get(this.baseUrl + "/sections/2/instructors").contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.adminBingyangToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.message").value("Get instructors successfully"))
                .andExpect(jsonPath("$.data").isArray());
    }

    @Test
    void instructorBillGetInstructors() throws Exception {
        this.mockMvc.perform(get(this.baseUrl + "/sections/2/instructors").contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.instructorBillToken))
                .andExpect(jsonPath("$.flag").value(false))
                .andExpect(jsonPath("$.code").value(StatusCode.FORBIDDEN))
                .andExpect(jsonPath("$.message").value("No permission."));
    }

    @Test
    void studentJohnGetInstructors() throws Exception {
        this.mockMvc.perform(get(this.baseUrl + "/sections/2/instructors").contentType(MediaType.APPLICATION_JSON).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentJohnToken))
                .andExpect(jsonPath("$.flag").value(false))
                .andExpect(jsonPath("$.code").value(StatusCode.FORBIDDEN))
                .andExpect(jsonPath("$.message").value("No permission."));
    }

    @Test
    @DisplayName("A student's address is reported, and the rest of the instructor batch is still handled (10c)")
    void adminBingyangInviteOrAddInstructorsWithAStudentAddress() throws Exception {
        // John Smith is a seeded student; f.smith@tcu.edu has no account. Bill is already in both seeded course
        // sections, so adding an instructor is covered by InstructorServiceTest, not here.
        MultiValueMap<String, String> requestParams = new LinkedMultiValueMap<>();
        requestParams.add("courseId", "1");
        String json = this.jsonMapper.writeValueAsString(List.of("j.smith@abc.edu", "f.smith@tcu.edu"));

        this.mockMvc.perform(post(this.baseUrl + "/sections/2/instructors/invite-or-add").contentType(MediaType.APPLICATION_JSON).content(json).params(requestParams).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.adminBingyangToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.data.notAnInstructor").value(Matchers.contains("j.smith@abc.edu")))
                .andExpect(jsonPath("$.data.invited").value(Matchers.contains("f.smith@tcu.edu")))
                .andExpect(jsonPath("$.data.added").isEmpty())
                .andExpect(jsonPath("$.data.alreadyExists").isEmpty())
                .andExpect(jsonPath("$.data.failed").isEmpty());

        // The invitation emailed before nothing went wrong is kept, so its link works
        assertThat(this.userInvitationRepository.findById("f.smith@tcu.edu")).isPresent();
    }

    @Test
    @DisplayName("A malformed entry refuses the whole instructor batch before anything is added or sent (4a)")
    void adminBingyangInviteOrAddInstructorsWithAMalformedEntry() throws Exception {
        MultiValueMap<String, String> requestParams = new LinkedMultiValueMap<>();
        requestParams.add("courseId", "1");
        String json = this.jsonMapper.writeValueAsString(List.of("f.smith@tcu.edu", "john.doe.tcu.edu"));

        this.mockMvc.perform(post(this.baseUrl + "/sections/2/instructors/invite-or-add").contentType(MediaType.APPLICATION_JSON).content(json).params(requestParams).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.adminBingyangToken))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.flag").value(false))
                .andExpect(jsonPath("$.code").value(StatusCode.INVALID_ARGUMENT))
                .andExpect(jsonPath("$.data").value(Matchers.contains("john.doe.tcu.edu")));

        // Nothing changed: course section 2 still has its two seeded instructors, and no invitation was saved
        this.mockMvc.perform(get(this.baseUrl + "/sections/2/instructors").accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.adminBingyangToken))
                .andExpect(jsonPath("$.data", Matchers.hasSize(2)));
        assertThat(this.userInvitationRepository.findById("f.smith@tcu.edu")).isEmpty();
    }

    @Test
    @DisplayName("A course admin who does not own the course section cannot invite or add its instructors")
    void adminTimInviteOrAddInstructors() throws Exception {
        MultiValueMap<String, String> requestParams = new LinkedMultiValueMap<>();
        requestParams.add("courseId", "1");
        String json = this.jsonMapper.writeValueAsString(List.of("f.smith@tcu.edu"));

        this.mockMvc.perform(post(this.baseUrl + "/sections/2/instructors/invite-or-add").contentType(MediaType.APPLICATION_JSON).content(json).params(requestParams).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.adminTimToken))
                .andExpect(jsonPath("$.flag").value(false))
                .andExpect(jsonPath("$.code").value(StatusCode.FORBIDDEN))
                .andExpect(jsonPath("$.message").value("No permission."));
    }
}
