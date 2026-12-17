package team.projectpulse.ram.document;

import org.hamcrest.Matchers;
import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.ResultActions;
import jakarta.persistence.EntityManager;
import team.projectpulse.AbstractIntegrationTest;
import team.projectpulse.system.StatusCode;

import java.time.Duration;
import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

public class DocumentSectionControllerTest extends AbstractIntegrationTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    EntityManager entityManager;

    String adminBingyangToken; // Bingyang is the instructor of section 2

    String adminTimToken; // Tim is the instructor of section 3

    String studentJohnToken; // John is on team 1 in section 2

    String studentEricToken; // Eric is on team 1 in section 2

    String studentWoodyToken; // Woody is on team 2 in section 2

    @Value("${api.endpoint.base-url}")
    String baseUrl;

    @BeforeEach
    void setUp() throws Exception {
        ResultActions resultActions = this.mockMvc.perform(post(this.baseUrl + "/users/login").with(httpBasic("b.wei@abc.edu", "123456"))); // httpBasic() is from spring-security-test.
        MvcResult mvcResult = resultActions.andDo(print()).andReturn();
        String contentAsString = mvcResult.getResponse().getContentAsString();
        JSONObject json = new JSONObject(contentAsString);
        this.adminBingyangToken = "Bearer " + json.getJSONObject("data").getString("token");

        resultActions = this.mockMvc.perform(post(this.baseUrl + "/users/login").with(httpBasic("t.cook@abc.edu", "123456"))); // httpBasic() is from spring-security-test.
        mvcResult = resultActions.andDo(print()).andReturn();
        contentAsString = mvcResult.getResponse().getContentAsString();
        json = new JSONObject(contentAsString);
        this.adminTimToken = "Bearer " + json.getJSONObject("data").getString("token");

        resultActions = this.mockMvc.perform(post(this.baseUrl + "/users/login").with(httpBasic("j.smith@abc.edu", "123456"))); // httpBasic() is from spring-security-test.
        mvcResult = resultActions.andDo(print()).andReturn();
        contentAsString = mvcResult.getResponse().getContentAsString();
        json = new JSONObject(contentAsString);
        this.studentJohnToken = "Bearer " + json.getJSONObject("data").getString("token");

        resultActions = this.mockMvc.perform(post(this.baseUrl + "/users/login").with(httpBasic("e.hudson@abc.edu", "123456"))); // httpBasic() is from spring-security-test.
        mvcResult = resultActions.andDo(print()).andReturn();
        contentAsString = mvcResult.getResponse().getContentAsString();
        json = new JSONObject(contentAsString);
        this.studentEricToken = "Bearer " + json.getJSONObject("data").getString("token");

        resultActions = this.mockMvc.perform(post(this.baseUrl + "/users/login").with(httpBasic("w.allen@abc.edu", "123456"))); // httpBasic() is from spring-security-test.
        mvcResult = resultActions.andDo(print()).andReturn();
        contentAsString = mvcResult.getResponse().getContentAsString();
        json = new JSONObject(contentAsString);
        this.studentWoodyToken = "Bearer " + json.getJSONObject("data").getString("token");
    }

    @Test
    void findDocumentSectionById() throws Exception {
        this.mockMvc.perform(get(this.baseUrl + "/teams/1/documents/1/document-sections/1").accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentJohnToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.message").value("Find document section successfully"))
                .andExpect(jsonPath("$.data.id").value(1))
                .andExpect(jsonPath("$.data.sectionKey").value("INTRODUCTION"))
                .andExpect(jsonPath("$.data.type").value("RICH_TEXT"))
                .andExpect(jsonPath("$.data.title").value("Introduction"));
    }

    @Test
    void findDocumentSectionById_NotSameTeam() throws Exception {
        this.mockMvc.perform(get(this.baseUrl + "/teams/1/documents/1/document-sections/1").accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentWoodyToken))
                .andExpect(jsonPath("$.flag").value(false))
                .andExpect(jsonPath("$.code").value(StatusCode.FORBIDDEN))
                .andExpect(jsonPath("$.message").value("No permission."));
    }

    @Test

    void updateDocumentSectionContent1() throws Exception {
        String json = """
                {
                    "reason": "Locking section for editing"
                }
                """;

        this.mockMvc.perform(put(this.baseUrl + "/teams/1/documents/1/document-sections/" + frListId() + "/lock").contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.adminBingyangToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.message").value("Lock document section successfully"))
                .andExpect(jsonPath("$.data.locked").value(true))
                .andExpect(jsonPath("$.data.documentSectionId").value(frListId()))
                .andExpect(jsonPath("$.data.reason").value("Locking section for editing"));

        int version = fetchSectionVersion(1, 1, frListId(), this.adminBingyangToken);
        json = """
                {
                    "id": %d,
                    "sectionKey": "NON_USE_CASE_FUNCTIONAL_REQUIREMENTS",
                    "type": "LIST",
                    "title": "Non-Use Case Functional Requirements",
                    "content": "Updated section content goes here.",
                    "requirementArtifacts": [
                        {
                            "id": 9,
                            "type": "FUNCTIONAL_REQUIREMENT",
                            "artifactKey": "FR-user-authentication",
                            "title": "User authentication",
                            "content": "The system shall allow users to log in using their email and password.",
                            "priority": "CRITICAL",
                            "notes": ""
                        },
                        {
                            "id": 10,
                            "type": "FUNCTIONAL_REQUIREMENT",
                            "artifactKey": "FR-input-validation",
                            "title": "Validation",
                            "content": "The system shall validate user inputs to ensure data integrity and prevent errors.",
                            "priority": "CRITICAL",
                            "notes": ""
                        },
                        {
                            "type": "FUNCTIONAL_REQUIREMENT",
                            "title": "Exclusive Locking Mechanism",
                            "content": "When a student begins editing a section, the system shall acquire an exclusive lock for that section for that student.",
                            "priority": "HIGH",
                            "notes": "This requirement is crucial to prevent concurrent edits."
                        }
                    ],
                    "guidance": "Describe functional requirements that are not easily expressed as use cases.\\n\\nUse structured formats such as:\\n- \\"The system shall…\\" statements\\n- EARS (Easy Approach to Requirements Syntax)\\n",
                    "version": %d
                }
                """.formatted(frListId(), version);

        this.mockMvc.perform(put(this.baseUrl + "/teams/1/documents/1/document-sections/" + frListId()).contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.adminBingyangToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.message").value("Update document section content successfully"))
                .andExpect(jsonPath("$.data.id").value(frListId()))
                .andExpect(jsonPath("$.data.content").value("Updated section content goes here."))
                // The save stores the content only: the list keeps its three seeded items, and the new entry sent
                // with them is not created (UC-DOC-edit-document; items go through the artifact endpoints).
                .andExpect(jsonPath("$.data.requirementArtifacts", Matchers.hasSize(3)))
                .andExpect(jsonPath("$.data.requirementArtifacts[0].artifactKey").value("FR-user-authentication"));
    }

    @Test

    void updateDocumentSectionContent2() throws Exception {
        String json = """
                {
                    "reason": "Locking section for editing"
                }
                """;

        this.mockMvc.perform(put(this.baseUrl + "/teams/1/documents/1/document-sections/" + frListId() + "/lock").contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentJohnToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.message").value("Lock document section successfully"))
                .andExpect(jsonPath("$.data.locked").value(true))
                .andExpect(jsonPath("$.data.documentSectionId").value(frListId()))
                .andExpect(jsonPath("$.data.reason").value("Locking section for editing"));

        int version = fetchSectionVersion(1, 1, frListId(), this.studentJohnToken);
        json = """
                {
                    "id": %d,
                    "sectionKey": "NON_USE_CASE_FUNCTIONAL_REQUIREMENTS",
                    "type": "LIST",
                    "title": "Non-Use Case Functional Requirements",
                    "content": "Updated section content goes here.",
                    "requirementArtifacts": [
                        {
                            "type": "FUNCTIONAL_REQUIREMENT",
                            "title": "Exclusive Locking Mechanism",
                            "content": "When a student begins editing a section, the system shall acquire an exclusive lock for that section for that student.",
                            "priority": "HIGH",
                            "notes": "This requirement is crucial to prevent concurrent edits."
                        }
                    ],
                    "guidance": "Describe functional requirements that are not easily expressed as use cases.\\n\\nUse structured formats such as:\\n- \\"The system shall…\\" statements\\n- EARS (Easy Approach to Requirements Syntax)\\n",
                    "version": %d
                }
                """.formatted(frListId(), version);

        this.mockMvc.perform(put(this.baseUrl + "/teams/1/documents/1/document-sections/" + frListId()).contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentJohnToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.message").value("Update document section content successfully"))
                .andExpect(jsonPath("$.data.id").value(frListId()))
                .andExpect(jsonPath("$.data.content").value("Updated section content goes here."))
                // A list sent with only one entry neither drops the seeded items nor adds the new one.
                .andExpect(jsonPath("$.data.requirementArtifacts", Matchers.hasSize(3)));
    }

    @Test

    void updateDocumentSectionWithoutRequirementsArtifacts() throws Exception {
        String json = """
                {
                    "reason": "Locking section for editing"
                }
                """;

        this.mockMvc.perform(put(this.baseUrl + "/teams/1/documents/1/document-sections/1/lock").contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentJohnToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.message").value("Lock document section successfully"))
                .andExpect(jsonPath("$.data.locked").value(true))
                .andExpect(jsonPath("$.data.documentSectionId").value(1))
                .andExpect(jsonPath("$.data.reason").value("Locking section for editing"));

        int version = fetchSectionVersion(1, 1, 1, this.studentJohnToken);
        json = """
                {
                    "id": 1,
                    "sectionKey": "INTRODUCTION",
                    "type": "RICH_TEXT",
                    "content": "Updated section content goes here.",
                    "version": %d
                }
                """.formatted(version);

        this.mockMvc.perform(put(this.baseUrl + "/teams/1/documents/1/document-sections/1").contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentJohnToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.message").value("Update document section content successfully"))
                .andExpect(jsonPath("$.data.id").value(1))
                .andExpect(jsonPath("$.data.content").value("Updated section content goes here."));
    }

    @Test
    void updateDocumentSection_NoVersion_Refused() throws Exception {
        // A save without a version is refused with 400, and the version is checked before the lock: Eric, who does not
        // hold the lock, gets the same 400 rather than the lock's 423.
        this.mockMvc.perform(put(this.baseUrl + "/teams/1/documents/1/document-sections/1/lock").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"reason\": \"Locking section for editing\"}").accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentJohnToken))
                .andExpect(jsonPath("$.flag").value(true));
        int version = fetchSectionVersion(1, 1, 1, this.studentJohnToken);
        String json = """
                {
                    "id": 1,
                    "sectionKey": "INTRODUCTION",
                    "type": "RICH_TEXT",
                    "content": "Sent without a version."
                }
                """;

        this.mockMvc.perform(put(this.baseUrl + "/teams/1/documents/1/document-sections/1").contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentJohnToken))
                .andExpect(jsonPath("$.flag").value(false))
                .andExpect(jsonPath("$.code").value(StatusCode.INVALID_ARGUMENT))
                .andExpect(jsonPath("$.message").value("The document section's version is required to save a change."));
        this.mockMvc.perform(put(this.baseUrl + "/teams/1/documents/1/document-sections/1").contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentEricToken))
                .andExpect(jsonPath("$.code").value(StatusCode.INVALID_ARGUMENT))
                .andExpect(jsonPath("$.message").value("The document section's version is required to save a change."));
        assertThat(fetchSectionVersion(1, 1, 1, this.studentJohnToken)).isEqualTo(version);
    }

    @Test

    void updateDocumentSectionWithoutRequirementsArtifacts_LockedByAnotherUser() throws Exception {
        String json = """
                {
                    "reason": "Locking section for editing"
                }
                """;

        this.mockMvc.perform(put(this.baseUrl + "/teams/1/documents/1/document-sections/1/lock").contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentJohnToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.message").value("Lock document section successfully"))
                .andExpect(jsonPath("$.data.locked").value(true))
                .andExpect(jsonPath("$.data.documentSectionId").value(1))
                .andExpect(jsonPath("$.data.reason").value("Locking section for editing"));

        int version = fetchSectionVersion(1, 1, 1, this.studentJohnToken);
        json = """
                {
                    "id": 1,
                    "sectionKey": "INTRODUCTION",
                    "type": "RICH_TEXT",
                    "content": "Updated section content goes here.",
                    "version": %d
                }
                """.formatted(version);

        this.mockMvc.perform(put(this.baseUrl + "/teams/1/documents/1/document-sections/1").contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentEricToken))
                .andExpect(jsonPath("$.flag").value(false))
                .andExpect(jsonPath("$.code").value(StatusCode.LOCKED))
                .andExpect(jsonPath("$.message").value("Document section is locked by another user. You cannot update its content."));
    }

    @Test

    void updateDocumentSectionWithoutRequirementsArtifacts_NotLocked() throws Exception {
        int version = fetchSectionVersion(1, 1, 2, this.studentJohnToken);
        String json = """
                {
                    "id": 1,
                    "sectionKey": "INTRODUCTION",
                    "type": "RICH_TEXT",
                    "content": "Updated section content goes here.",
                    "version": %d
                }
                """.formatted(version);

        this.mockMvc.perform(put(this.baseUrl + "/teams/1/documents/1/document-sections/2").contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentJohnToken))
                .andExpect(jsonPath("$.flag").value(false))
                .andExpect(jsonPath("$.code").value(StatusCode.CONFLICT))
                .andExpect(jsonPath("$.message").value(NOT_LOCKED_MESSAGE));
    }

    @Test
    void updateDocumentSectionWithoutRequirementsArtifacts_NotSameTeam() throws Exception {
        String json = """
                {
                    "id": 1,
                    "sectionKey": "INTRODUCTION",
                    "type": "RICH_TEXT",
                    "content": "Updated section content goes here."
                }
                """;

        this.mockMvc.perform(put(this.baseUrl + "/teams/1/documents/1/document-sections/1").contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentWoodyToken))
                .andExpect(jsonPath("$.flag").value(false))
                .andExpect(jsonPath("$.code").value(StatusCode.FORBIDDEN))
                .andExpect(jsonPath("$.message").value("No permission."));
    }

    @Test
    void getDocumentSectionLockStatus() throws Exception {
        this.mockMvc.perform(get(this.baseUrl + "/teams/1/documents/1/document-sections/1/lock").accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentJohnToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.message").value("Find lock status successfully"))
                .andExpect(jsonPath("$.data.locked").value(true))
                .andExpect(jsonPath("$.data.documentSectionId").value(1));
    }

    @Test
    void getDocumentSectionLockStatus_NotSameTeam() throws Exception {
        this.mockMvc.perform(get(this.baseUrl + "/teams/1/documents/1/document-sections/1/lock").accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentWoodyToken))
                .andExpect(jsonPath("$.flag").value(false))
                .andExpect(jsonPath("$.code").value(StatusCode.FORBIDDEN))
                .andExpect(jsonPath("$.message").value("No permission."));
    }

    @Test
    void lockDocumentSection() throws Exception {
        String json = """
                {
                    "reason": "Locking section for editing"
                }
                """;

        this.mockMvc.perform(put(this.baseUrl + "/teams/1/documents/1/document-sections/2/lock").contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentJohnToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.message").value("Lock document section successfully"))
                .andExpect(jsonPath("$.data.locked").value(true))
                .andExpect(jsonPath("$.data.documentSectionId").value(2))
                .andExpect(jsonPath("$.data.reason").value("Locking section for editing"));
    }

    @Test
    void lockDocumentSection_NotSameTeam() throws Exception {
        String json = """
                {
                    "reason": "Locking section for editing"
                }
                """;

        this.mockMvc.perform(put(this.baseUrl + "/teams/1/documents/1/document-sections/2/lock").contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentWoodyToken))
                .andExpect(jsonPath("$.flag").value(false))
                .andExpect(jsonPath("$.code").value(StatusCode.FORBIDDEN))
                .andExpect(jsonPath("$.message").value("No permission."));
    }

    @Test
    void lockDocumentSection_AlreadyLocked() throws Exception {
        String json = """
                {
                    "reason": "Locking section for editing"
                }
                """;

        this.mockMvc.perform(put(this.baseUrl + "/teams/1/documents/1/document-sections/1/lock").contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentEricToken))
                .andExpect(jsonPath("$.flag").value(false))
                .andExpect(jsonPath("$.code").value(StatusCode.LOCKED));
    }

    @Test

    void unlockDocumentSection() throws Exception {
        this.mockMvc.perform(delete(this.baseUrl + "/teams/1/documents/1/document-sections/1/lock").accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentJohnToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.message").value("Unlock document section successfully"));
    }

    @Test
    void unlockDocumentSection_DifferentOwner() throws Exception {
        this.mockMvc.perform(delete(this.baseUrl + "/teams/1/documents/1/document-sections/1/lock").accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentEricToken))
                .andExpect(jsonPath("$.flag").value(false))
                .andExpect(jsonPath("$.code").value(StatusCode.FORBIDDEN))
                .andExpect(jsonPath("$.message").value("Only the lock owner or an instructor can unlock this section."));
    }

    @Test

    void unlockDocumentSection_Instructor() throws Exception {
        this.mockMvc.perform(delete(this.baseUrl + "/teams/1/documents/1/document-sections/1/lock").accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.adminBingyangToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.message").value("Unlock document section successfully"));
    }

    private int fetchSectionVersion(int teamId, int documentId, int documentSectionId, String token) throws Exception {
        MvcResult result = this.mockMvc.perform(
                        get(this.baseUrl + "/teams/" + teamId + "/documents/" + documentId + "/document-sections/" + documentSectionId)
                                .accept(MediaType.APPLICATION_JSON)
                                .header(HttpHeaders.AUTHORIZATION, token)
                )
                .andReturn();
        String content = result.getResponse().getContentAsString();
        JSONObject json = new JSONObject(content);
        return json.getJSONObject("data").getInt("version");
    }


    @Test
    void findDocumentSectionById_OtherTeamsSectionThroughOwnTeamUrl() throws Exception {
        // Woody is a student on team 2; document 1 and section 1 belong to team 1. The URL
        // names team 2, so the membership guard passes and only the scoped query stops this.
        this.mockMvc.perform(get(this.baseUrl + "/teams/2/documents/1/document-sections/1").accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentWoodyToken))
                .andExpect(jsonPath("$.flag").value(false))
                .andExpect(jsonPath("$.code").value(StatusCode.NOT_FOUND));
    }


    @Test
    void getDocumentSectionLockStatus_OtherTeamsSectionThroughOwnTeamUrl() throws Exception {
        // Woody is a student on team 2; document 1 and section 1 belong to team 1. The lock
        // lookup used to load the section by primary key, leaking another team's lock state.
        this.mockMvc.perform(get(this.baseUrl + "/teams/2/documents/1/document-sections/1/lock").accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentWoodyToken))
                .andExpect(jsonPath("$.flag").value(false))
                .andExpect(jsonPath("$.code").value(StatusCode.NOT_FOUND));
    }


    // ---- The document section save after requirement artifacts became first-class (docs/design/art.md, Tests) ----
    // Team 1's SRS is document 1. Its NON_USE_CASE_FUNCTIONAL_REQUIREMENTS list (frListId) holds FR-user-authentication,
    // FR-input-validation and FR-change-notification; ASSUMPTIONS_DEPENDENCIES is another list; section 1 is the RICH_TEXT
    // INTRODUCTION.

    @Test
    void sectionSave_ProseOnly_ItemsSentWithItChangeNothing() throws Exception {
        lockSectionAs(frListId(), this.studentJohnToken);
        JSONArray items = currentItems(frListId(), this.studentJohnToken);
        items.getJSONObject(0).put("title", "Retitled through the section save");
        items.remove(1);
        items.put(newItem("FUNCTIONAL_REQUIREMENT", "Exclusive locking", "The system shall lock a document section for one student at a time."));
        int version = fetchSectionVersion(1, 1, frListId(), this.studentJohnToken);

        JSONObject saved = putSection(frListId(), version, items, this.studentJohnToken);
        assertThat(saved.getBoolean("flag")).as(saved.toString()).isTrue();
        JSONArray savedItems = saved.getJSONObject("data").getJSONArray("requirementArtifacts");
        assertThat(savedItems.length()).isEqualTo(3);
        assertThat(savedItems.getJSONObject(0).getString("title")).isEqualTo("User authentication");
        assertThat(savedItems.getJSONObject(1).getString("artifactKey")).isEqualTo("FR-input-validation");
    }

    @Test
    void findDocumentSectionById_ItemsCarryTheirVersion() throws Exception {
        JSONArray items = currentItems(frListId(), this.studentJohnToken);
        assertThat(items.length()).isEqualTo(3);
        assertThat(items.getJSONObject(0).get("version")).isInstanceOf(Integer.class);
        assertThat(items.getJSONObject(0).getString("homeDocumentType")).isEqualTo("SRS");
    }

    @Test
    void sectionSave_InstructorOfAnotherCourseSection_Refused() throws Exception {
        JSONObject refused = putSection(frListId(), 0, new JSONArray(), this.adminTimToken);
        assertThat(refused.getBoolean("flag")).isFalse();
        assertThat(refused.getInt("code")).isEqualTo(StatusCode.FORBIDDEN);
    }

    @Test
    void findDocumentSectionById_ReturnsAdmittedTypes() throws Exception {
        this.mockMvc.perform(get(this.baseUrl + "/teams/1/documents/1/document-sections/" + srsSectionId("ASSUMPTIONS_DEPENDENCIES")).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentJohnToken))
                .andExpect(jsonPath("$.data.sectionKey").value("ASSUMPTIONS_DEPENDENCIES"))
                .andExpect(jsonPath("$.data.artifactTypes", Matchers.contains("ASSUMPTION", "DEPENDENCY")));
        this.mockMvc.perform(get(this.baseUrl + "/teams/1/documents/1/document-sections/1").accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentJohnToken))
                .andExpect(jsonPath("$.data.type").value("RICH_TEXT"))
                .andExpect(jsonPath("$.data.artifactTypes", Matchers.hasSize(0)));
    }

    private void lockSectionAs(int documentSectionId, String token) throws Exception {
        this.mockMvc.perform(put(this.baseUrl + "/teams/1/documents/1/document-sections/" + documentSectionId + "/lock").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"reason\": \"Adding items\"}").accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, token))
                .andExpect(jsonPath("$.flag").value(true));
    }

    /** The document section's items exactly as the GET serves them, which is what the editor sends back. */
    private JSONArray currentItems(int documentSectionId, String token) throws Exception {
        MvcResult result = this.mockMvc.perform(get(this.baseUrl + "/teams/1/documents/1/document-sections/" + documentSectionId)
                .accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, token)).andReturn();
        return new JSONObject(result.getResponse().getContentAsString()).getJSONObject("data").getJSONArray("requirementArtifacts");
    }

    private static JSONObject newItem(String type, String title, String content) throws Exception {
        return new JSONObject().put("type", type).put("title", title).put("content", content).put("priority", "MEDIUM").put("notes", "");
    }

    /** Saves a LIST document section of team 1's document 1, sending these items, which the save ignores. */
    private JSONObject putSection(int documentSectionId, int version, JSONArray items, String token) throws Exception {
        JSONObject body = new JSONObject().put("type", "LIST").put("requirementArtifacts", items).put("version", version);
        MvcResult result = this.mockMvc.perform(put(this.baseUrl + "/teams/1/documents/1/document-sections/" + documentSectionId)
                .contentType(MediaType.APPLICATION_JSON).content(body.toString()).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, token)).andReturn();
        return new JSONObject(result.getResponse().getContentAsString());
    }

    // ---- Lock renewal on save and release on leaving (docs/design/doc.md, Tests) ----
    // The seed has John holding the lock on section 1, team 1's SRS INTRODUCTION (RICH_TEXT), for the default 15 minutes.
    // Section 2 is unlocked. A test moves a lock's expiry by a JPQL update, so no clock needs injecting.

    private static final String NOT_LOCKED_MESSAGE = "You don't hold the lock on this section (it may have expired), so your changes were not saved. Copy them, then lock it again.";

    @Test
    void sectionSave_RenewsTheLock() throws Exception {
        // John's lock ends 1 minute from now; his save moves it to about 15 minutes from now (UC-DOC-edit-document step 9).
        setSectionLockExpiry(1, Instant.now().plus(Duration.ofMinutes(1)));
        int version = fetchSectionVersion(1, 1, 1, this.studentJohnToken);

        JSONObject saved = putRichText(1, version, "Renewed by this save.", this.studentJohnToken);

        assertThat(saved.getBoolean("flag")).as(saved.toString()).isTrue();
        Instant replied = Instant.parse(saved.getJSONObject("data").getJSONObject("lock").getString("expiresAt"));
        assertThat(replied).isAfter(Instant.now().plus(Duration.ofMinutes(10)));
        assertThat(sectionLockExpiry(1)).isAfter(Instant.now().plus(Duration.ofMinutes(10)));
    }

    @Test
    void sectionSave_UnchangedContent_RenewsTheLock() throws Exception {
        // Resending the stored content changes nothing but still renews, so Save works as "keep my lock".
        setSectionLockExpiry(1, Instant.now().plus(Duration.ofMinutes(1)));
        JSONObject stored = fetchSection(1, this.studentJohnToken);

        JSONObject saved = putRichText(1, stored.getInt("version"), stored.optString("content", null), this.studentJohnToken);

        assertThat(saved.getBoolean("flag")).as(saved.toString()).isTrue();
        assertThat(sectionLockExpiry(1)).isAfter(Instant.now().plus(Duration.ofMinutes(10)));
    }

    @Test
    void sectionSave_StaleVersion_DoesNotRenew() throws Exception {
        Instant before = Instant.now().plus(Duration.ofMinutes(1));
        setSectionLockExpiry(1, before);
        int version = fetchSectionVersion(1, 1, 1, this.studentJohnToken);

        JSONObject refused = putRichText(1, version - 1, "Saved from a stale editor.", this.studentJohnToken);

        assertThat(refused.getInt("code")).as(refused.toString()).isEqualTo(StatusCode.CONFLICT);
        assertThat(sectionLockExpiry(1)).isCloseTo(before, within(Duration.ofMillis(1)));
        assertThat(fetchSection(1, this.studentJohnToken).getJSONObject("lock").getBoolean("locked")).isTrue();
    }

    @Test
    void sectionSave_ExpiredLock_RefusedAsNotLocked() throws Exception {
        // Extension 9a: John's lock ended a minute ago; his save is refused and the content stays as it was.
        JSONObject before = fetchSection(1, this.studentJohnToken);
        setSectionLockExpiry(1, Instant.now().minus(Duration.ofMinutes(1)));

        JSONObject refused = putRichText(1, before.getInt("version"), "Typed after the lock expired.", this.studentJohnToken);

        assertThat(refused.getInt("code")).as(refused.toString()).isEqualTo(StatusCode.CONFLICT);
        assertThat(refused.getString("message")).isEqualTo(NOT_LOCKED_MESSAGE);
        assertThat(fetchSection(1, this.studentJohnToken).optString("content", null)).isEqualTo(before.optString("content", null));
    }

    @Test
    void sectionLock_ExpiredLockTakenByTeammate_FormerHolderSaveIsLocked() throws Exception {
        setSectionLockExpiry(1, Instant.now().minus(Duration.ofMinutes(1)));
        int version = fetchSectionVersion(1, 1, 1, this.studentJohnToken);

        lockSectionAs(1, this.studentEricToken);
        JSONObject refused = putRichText(1, version, "John's late save.", this.studentJohnToken);

        assertThat(refused.getInt("code")).as(refused.toString()).isEqualTo(StatusCode.LOCKED);
    }

    @Test
    void sectionLock_AskedAgainByHolder_ExpiryUnchanged() throws Exception {
        Instant before = Instant.now().plus(Duration.ofMinutes(1));
        setSectionLockExpiry(1, before);

        lockSectionAs(1, this.studentJohnToken);

        assertThat(sectionLockExpiry(1)).isCloseTo(before, within(Duration.ofMillis(1)));
    }

    @Test
    void sectionUnlock_NoOneHoldsIt_Succeeds() throws Exception {
        // Section 2 was never locked; section 1's lock has expired. A student's release of either changes nothing.
        setSectionLockExpiry(1, Instant.now().minus(Duration.ofMinutes(1)));

        for (int documentSectionId : new int[]{2, 1}) {
            this.mockMvc.perform(delete(this.baseUrl + "/teams/1/documents/1/document-sections/" + documentSectionId + "/lock").accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentEricToken))
                    .andExpect(jsonPath("$.flag").value(true))
                    .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS));
        }
        assertThat(fetchSection(1, this.studentJohnToken).getJSONObject("lock").getBoolean("locked")).isFalse();
    }

    /** Moves the expiry of document section {@code documentSectionId}'s lock, then clears the context so requests reread it. */
    private void setSectionLockExpiry(long documentSectionId, Instant expiresAt) {
        this.entityManager.flush();
        this.entityManager.createQuery("update DocumentSectionLock l set l.expiresAt = :expiresAt where l.documentSection.id = :id")
                .setParameter("expiresAt", expiresAt).setParameter("id", documentSectionId).executeUpdate();
        this.entityManager.clear();
    }

    /** The stored expiry of document section {@code documentSectionId}'s lock, read after a flush. */
    private Instant sectionLockExpiry(long documentSectionId) {
        this.entityManager.flush();
        this.entityManager.clear();
        return this.entityManager.createQuery("select l.expiresAt from DocumentSectionLock l where l.documentSection.id = :id", Instant.class)
                .setParameter("id", documentSectionId).getSingleResult();
    }

    private JSONObject fetchSection(int documentSectionId, String token) throws Exception {
        MvcResult result = this.mockMvc.perform(get(this.baseUrl + "/teams/1/documents/1/document-sections/" + documentSectionId)
                .accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, token)).andReturn();
        return new JSONObject(result.getResponse().getContentAsString()).getJSONObject("data");
    }

    /** Saves a RICH_TEXT document section of team 1's document 1. */
    private JSONObject putRichText(int documentSectionId, int version, String content, String token) throws Exception {
        JSONObject body = new JSONObject().put("type", "RICH_TEXT").put("content", content == null ? JSONObject.NULL : content).put("version", version);
        MvcResult result = this.mockMvc.perform(put(this.baseUrl + "/teams/1/documents/1/document-sections/" + documentSectionId)
                .contentType(MediaType.APPLICATION_JSON).content(body.toString()).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, token)).andReturn();
        return new JSONObject(result.getResponse().getContentAsString());
    }

}
