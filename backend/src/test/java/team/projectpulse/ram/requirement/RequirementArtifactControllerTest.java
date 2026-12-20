package team.projectpulse.ram.requirement;

import org.springframework.dao.DataIntegrityViolationException;
import team.projectpulse.ram.TestKeys;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceException;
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
import team.projectpulse.AbstractIntegrationTest;
import team.projectpulse.ram.document.DocumentRepository;
import team.projectpulse.ram.document.DocumentSectionRepository;
import team.projectpulse.ram.document.DocumentStatus;
import team.projectpulse.ram.document.DocumentType;
import team.projectpulse.ram.collaboration.CommentRepository;
import team.projectpulse.ram.collaboration.CommentThreadRepository;
import team.projectpulse.ram.document.RequirementDocument;
import team.projectpulse.system.StatusCode;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

public class RequirementArtifactControllerTest extends AbstractIntegrationTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    DocumentRepository documentRepository;

    @Autowired
    DocumentSectionRepository documentSectionRepository;

    @Autowired
    RequirementArtifactRepository requirementArtifactRepository;

    @Autowired
    CommentThreadRepository commentThreadRepository;

    @Autowired
    CommentRepository commentRepository;

    @Autowired
    EntityManager entityManager;

    String adminBingyangToken; // Bingyang is the instructor of section 2

    String adminTimToken; // Tim is the instructor of section 3

    String studentJohnToken; // John is on team 1 in section 2

    String studentEricToken; // Eric is on team 1 in section 2

    String studentWoodyToken; // Woody is on team 2 in section 2

    String studentMavisToken; // Mavis is on team 3 in section 2, which has no requirement documents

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

        resultActions = this.mockMvc.perform(post(this.baseUrl + "/users/login").with(httpBasic("m.huber@abc.edu", "123456"))); // httpBasic() is from spring-security-test.
        mvcResult = resultActions.andDo(print()).andReturn();
        contentAsString = mvcResult.getResponse().getContentAsString();
        json = new JSONObject(contentAsString);
        this.studentMavisToken = "Bearer " + json.getJSONObject("data").getString("token");
    }

    @Test

    void findRequirementArtifactsByCriteria1() throws Exception {
        String json = """
                {
                    "type": "FUNCTIONAL_REQUIREMENT"
                }
                """;
        this.mockMvc.perform(post(this.baseUrl + "/teams/1/requirement-artifacts/search").contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.adminBingyangToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.message").value("Find requirement artifacts successfully."))
                .andExpect(jsonPath("$.data.content", Matchers.hasSize(3)))
                .andExpect(jsonPath("$.data.content[0].id").value(9))
                .andExpect(jsonPath("$.data.content[0].title").value("User authentication"))
                .andExpect(jsonPath("$.data.content[0].type").value("FUNCTIONAL_REQUIREMENT"));
    }

    @Test

    void findRequirementArtifactsByCriteria2() throws Exception {
        String json = """
                {
                    "priority": "CRITICAL"
                }
                """;
        this.mockMvc.perform(post(this.baseUrl + "/teams/1/requirement-artifacts/search").contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentJohnToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.message").value("Find requirement artifacts successfully."))
                .andExpect(jsonPath("$.data.content", Matchers.hasSize(4)));
    }

    @Test

    void findRequirementArtifactsByCriteria3() throws Exception {
        String json = """
                {
                    "content": "user"
                }
                """;
        this.mockMvc.perform(post(this.baseUrl + "/teams/1/requirement-artifacts/search").contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentEricToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.message").value("Find requirement artifacts successfully."))
                .andExpect(jsonPath("$.data.content", Matchers.hasSize(3)));
    }

    /**
     * UC-ART-create-artifact step 5 and extension 5a: the editor's duplicate check is this search with the new item's
     * type and title. A title that is only part of the stored one, in another case, still finds it.
     */
    @Test
    void createArtifact_Extension5a_DuplicateSearchMatchesTypeAndTitleIgnoringCase() throws Exception {
        String json = """
                {
                    "type": "FUNCTIONAL_REQUIREMENT",
                    "title": "AUTHENTICATION"
                }
                """;
        this.mockMvc.perform(post(this.baseUrl + "/teams/1/requirement-artifacts/search").param("page", "0").param("size", "5").contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentJohnToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.data.content", Matchers.hasSize(1)))
                .andExpect(jsonPath("$.data.content[0].id").value(9))
                .andExpect(jsonPath("$.data.content[0].title").value("User authentication"));

        // The same words under another type are not a duplicate.
        String otherType = """
                {
                    "type": "RISK",
                    "title": "authentication"
                }
                """;
        this.mockMvc.perform(post(this.baseUrl + "/teams/1/requirement-artifacts/search").contentType(MediaType.APPLICATION_JSON).content(otherType).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentJohnToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.data.content", Matchers.hasSize(0)));
    }

    @Test
    void findRequirementArtifactById_Admin() throws Exception {
        this.mockMvc.perform(get(this.baseUrl + "/teams/1/requirement-artifacts/9").accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.adminBingyangToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.message").value("Find requirement artifact successfully."))
                .andExpect(jsonPath("$.data.id").value(9))
                .andExpect(jsonPath("$.data.title").value("User authentication"))
                .andExpect(jsonPath("$.data.type").value("FUNCTIONAL_REQUIREMENT"));
    }

    @Test
    void findRequirementArtifactById_SameTeam() throws Exception {
        this.mockMvc.perform(get(this.baseUrl + "/teams/1/requirement-artifacts/9").accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentJohnToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.message").value("Find requirement artifact successfully."))
                .andExpect(jsonPath("$.data.id").value(9))
                .andExpect(jsonPath("$.data.title").value("User authentication"))
                .andExpect(jsonPath("$.data.type").value("FUNCTIONAL_REQUIREMENT"));
    }

    @Test
    void findRequirementArtifactById_NotSameTeam() throws Exception {
        this.mockMvc.perform(get(this.baseUrl + "/teams/1/requirement-artifacts/9").accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentWoodyToken))
                .andExpect(jsonPath("$.flag").value(false))
                .andExpect(jsonPath("$.code").value(StatusCode.FORBIDDEN))
                .andExpect(jsonPath("$.message").value("No permission."));
    }

    @Test
    void addRequirementArtifact_SameTeam() throws Exception {
        String json = """
                {
                    "type": "QUALITY_ATTRIBUTE",
                    "artifactKey": "QA-data-encryption",
                    "title": "Data encryption",
                    "content": "The system shall encrypt sensitive user data.",
                    "priority": "HIGH",
                    "notes": "Refer to industry standards for encryption."
                }
                """;
        this.mockMvc.perform(post(this.baseUrl + "/teams/1/requirement-artifacts").contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentJohnToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.message").value("Add requirement artifact successfully"))
                .andExpect(jsonPath("$.data.id").isNumber())
                .andExpect(jsonPath("$.data.title").value("Data encryption"))
                .andExpect(jsonPath("$.data.artifactKey").value("QA-data-encryption"))
                .andExpect(jsonPath("$.data.type").value("QUALITY_ATTRIBUTE"))
                .andExpect(jsonPath("$.data.homeDocumentType").value("SRS"))
                .andExpect(jsonPath("$.data.version").value(0));
    }

    @Test
    void addRequirementArtifact_NotSameTeam() throws Exception {
        String json = """
                {
                    "type": "QUALITY_ATTRIBUTE",
                    "artifactKey": "QA-data-encryption",
                    "title": "Data encryption",
                    "content": "The system shall encrypt sensitive user data.",
                    "priority": "HIGH",
                    "notes": "Refer to industry standards for encryption."
                }
                """;
        this.mockMvc.perform(post(this.baseUrl + "/teams/1/requirement-artifacts").contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentWoodyToken))
                .andExpect(jsonPath("$.flag").value(false))
                .andExpect(jsonPath("$.code").value(StatusCode.FORBIDDEN))
                .andExpect(jsonPath("$.message").value("No permission."));
    }

    @Test

    void updateRequirementArtifact() throws Exception {
        int version = artifactVersion(9);
        String json = """
                {
                    "id": 9,
                    "type": "FUNCTIONAL_REQUIREMENT",
                    "artifactKey": "FR-user-authentication",
                    "title": "New Title: User authentication and authorization",
                    "content": "New Content: The system shall authenticate users and manage their access rights.",
                    "priority": "CRITICAL",
                    "notes": "Update: Include authorization mechanisms.",
                    "version": %d
                }
                """.formatted(version);
        this.mockMvc.perform(put(this.baseUrl + "/teams/1/requirement-artifacts/9").contentType(MediaType.APPLICATION_JSON).content(json).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentJohnToken))
                .andExpect(jsonPath("$.flag").value(true))
                .andExpect(jsonPath("$.code").value(StatusCode.SUCCESS))
                .andExpect(jsonPath("$.message").value("Update requirement artifact successfully"))
                .andExpect(jsonPath("$.data.id").value(9))
                .andExpect(jsonPath("$.data.title").value("New Title: User authentication and authorization"))
                .andExpect(jsonPath("$.data.artifactKey").value("FR-user-authentication"))
                .andExpect(jsonPath("$.data.type").value("FUNCTIONAL_REQUIREMENT"))
                .andExpect(jsonPath("$.data.version").value(version + 1));
    }

    @Test
    void findRequirementArtifactById_OtherTeamsArtifactThroughOwnTeamUrl() throws Exception {
        // Woody is a student on team 2; requirement artifact 9 belongs to team 1.
        // The URL names team 2, so the membership guard passes and only service-layer
        // scoping can stop this. This isolates the service layer from the route rules.
        this.mockMvc.perform(get(this.baseUrl + "/teams/2/requirement-artifacts/9").accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentWoodyToken))
                .andExpect(jsonPath("$.flag").value(false))
                .andExpect(jsonPath("$.code").value(StatusCode.NOT_FOUND));
    }


    // ---- UC-ART-create-artifact (docs/design/art.md, Tests) ----
    // The seed gives team 1 four documents. Its SRS is document 1: its NON_USE_CASE_FUNCTIONAL_REQUIREMENTS list (frListId)
    // holds FR-user-authentication, FR-input-validation and FR-change-notification, and ASSUMPTIONS_DEPENDENCIES is another list. Its Vision and Scope is document 2, with no risks,
    // features or business assumptions seeded. Team 2 has documents 3 and 4; team 1's Business Rules is document 5 and its
    // Architectural Design document 6, with no items seeded; team 3 has none.

    private static final long TEAM_1_VISION_SCOPE_ID = 2L;
    private static final long TEAM_1_ARCHITECTURAL_DESIGN_ID = 6L;

    @Test
    void createArtifact_ArchitectureItems_EachInItsHome() throws Exception {
        // docs/design/tpl.md: the four architecture types are created like any list type, into the Architectural Design.
        JSONObject decision = create(1, item("KEY_DECISION", "Deployment shape", "One deployable: the front end ships inside the back end's package.")
                .put("artifactKey", "KD-deployment-shape"), this.studentJohnToken);
        assertThat(decision.getBoolean("flag")).as(decision.toString()).isTrue();
        assertThat(decision.getJSONObject("data").getString("homeDocumentType")).isEqualTo("ARCHITECTURAL_DESIGN");
        assertThat(itemKeys(TEAM_1_ARCHITECTURAL_DESIGN_ID, "KEY_DECISIONS")).containsExactly("KD-deployment-shape");

        JSONObject scenario = create(1, item("QUALITY_SCENARIO", "Cross employee order denied", "A patron requests another patron's order by its ID; it is refused."), this.studentJohnToken);
        assertThat(scenario.getBoolean("flag")).as(scenario.toString()).isTrue();
        assertThat(itemKeys(TEAM_1_ARCHITECTURAL_DESIGN_ID, "QUALITY_SCENARIOS")).containsExactly("QS-cross-employee-order-denied");

        // A technical risk and then technical debt share one list, in the order they were created.
        JSONObject risk = create(1, item("TECHNICAL_RISK", "Payroll API unavailable", "Nobody has seen the Payroll System's interface."), this.studentJohnToken);
        JSONObject debt = create(1, item("TECHNICAL_DEBT", "No rate limiting", "Sign-in has no rate limit yet."), this.studentJohnToken);
        assertThat(risk.getBoolean("flag")).as(risk.toString()).isTrue();
        assertThat(debt.getBoolean("flag")).as(debt.toString()).isTrue();
        assertThat(itemKeys(TEAM_1_ARCHITECTURAL_DESIGN_ID, "RISKS_AND_TECHNICAL_DEBT")).containsExactly("TRI-payroll-api-unavailable", "TD-no-rate-limiting");
    }

    @Test
    void createArtifact_Extension4a_TechnicalDebtWithARiskPrefix_Refused() throws Exception {
        // The prefix belongs to the type: TRI- is a technical risk's, so technical debt cannot take it.
        JSONObject refused = create(1, item("TECHNICAL_DEBT", "No rate limiting", "Sign-in has no rate limit yet.")
                .put("artifactKey", "TRI-no-rate-limiting"), this.studentJohnToken);
        assertThat(refused.getInt("code")).isEqualTo(StatusCode.INVALID_ARGUMENT);
        assertThat(itemKeys(TEAM_1_ARCHITECTURAL_DESIGN_ID, "RISKS_AND_TECHNICAL_DEBT")).isEmpty();
    }

    @Test
    void createArtifact_Extension8b_NoArchitecturalDesign_Refused() throws Exception {
        // Woody is on team 2, which the seed gives a Vision and Scope and an SRS but no Architectural Design.
        JSONObject refused = create(2, item("KEY_DECISION", "Deployment shape", "One deployable."), this.studentWoodyToken);
        assertThat(refused.getInt("code")).isEqualTo(StatusCode.INVALID_ARGUMENT);
        assertThat(refused.getString("message")).isEqualTo("The team's Architectural Design has not been created yet. The course admin creates the team's documents.");
    }

    @Test
    void createArtifact_MainFlow_FromASection_AppendedWithItsKeyAndNoLockNeeded() throws Exception {
        long visionScopeId = TEAM_1_VISION_SCOPE_ID;
        // John holds no document section lock: the server does not check it for items (BR-edit-lock-required).
        JSONObject first = create(1, item("RISK", "Team turnover", "A team member may leave mid-semester."), this.studentJohnToken);
        assertThat(first.getBoolean("flag")).as(first.toString()).isTrue();
        assertThat(first.getJSONObject("data").getString("artifactKey")).isEqualTo("RI-team-turnover");
        assertThat(first.getJSONObject("data").getInt("version")).isZero();
        assertThat(first.getJSONObject("data").getString("homeDocumentType")).isEqualTo("VISION_SCOPE");

        JSONObject second = create(1, item("RISK", "Scope creep", "The client may keep adding features."), this.studentJohnToken);
        assertThat(second.getJSONObject("data").getString("artifactKey")).isEqualTo("RI-scope-creep");

        assertThat(itemKeys(visionScopeId, "RISKS")).containsExactly("RI-team-turnover", "RI-scope-creep");
    }

    @Test
    void createArtifact_MainFlow_FromTheCatalog_HomeFromTheType() throws Exception {
        long visionScopeId = TEAM_1_VISION_SCOPE_ID;
        JSONObject created = create(1, item("FEATURE", "Requirement graph", "Browse every artifact and its links."), this.studentJohnToken);
        assertThat(created.getBoolean("flag")).as(created.toString()).isTrue();
        assertThat(itemKeys(visionScopeId, "MAJOR_FEATURES")).containsExactly(created.getJSONObject("data").getString("artifactKey"));
    }

    @Test
    void createArtifact_AssumptionsAndDependencies_EachKindHasOneHome() throws Exception {
        // The system-level kind goes to the SRS, the business-level kind to the Vision and Scope; neither names a home.
        long visionScopeId = TEAM_1_VISION_SCOPE_ID;
        JSONObject assumption = create(1, item("ASSUMPTION", "Campus SSO stays available", "The university single sign-on remains available."), this.studentJohnToken);
        assertThat(assumption.getBoolean("flag")).as(assumption.toString()).isTrue();
        assertThat(itemKeys(1L, "ASSUMPTIONS_DEPENDENCIES")).containsExactly(assumption.getJSONObject("data").getString("artifactKey"));

        JSONObject businessDependency = create(1, item("BUSINESS_DEPENDENCY", "Course schedule", "The release depends on the semester calendar."), this.studentJohnToken);
        assertThat(businessDependency.getBoolean("flag")).as(businessDependency.toString()).isTrue();
        assertThat(businessDependency.getJSONObject("data").getString("artifactKey")).isEqualTo("BDE-course-schedule");
        assertThat(businessDependency.getJSONObject("data").getString("homeDocumentType")).isEqualTo("VISION_SCOPE");
        assertThat(itemKeys(visionScopeId, "ASSUMPTIONS_DEPENDENCIES")).containsExactly("BDE-course-schedule");
    }

    @Test
    void createArtifact_TypeWithNoListHome_Refused() throws Exception {
        for (String type : List.of("GLOSSARY_TERM", "USE_CASE", "PRECONDITION", "POSTCONDITION", "USER_STORY")) {
            JSONObject refused = create(1, item(type, "Not here", "Created through its own use case."), this.studentJohnToken);
            assertThat(refused.getBoolean("flag")).as(type).isFalse();
            assertThat(refused.getInt("code")).as(type).isEqualTo(StatusCode.INVALID_ARGUMENT);
            assertThat(refused.getString("message")).as(type).contains("is not created here");
        }
        // The article follows the sound: "a use case", "a user story", and "an" only before a, e, i, o.
        assertThat(create(1, item("USE_CASE", "Not here", "x"), this.studentJohnToken).getString("message")).startsWith("A use case is not created here");
        assertThat(create(1, item("USER_STORY", "Not here", "x"), this.studentJohnToken).getString("message")).startsWith("A user story is not created here");
        assertThat(create(1, item("GLOSSARY_TERM", "Not here", "x"), this.studentJohnToken).getString("message")).startsWith("A glossary term is not created here");
    }

    @Test
    void createArtifact_HomeDocumentTypeInTheBody_Ignored() throws Exception {
        // The type alone names the home: a body naming another document changes nothing.
        long visionScopeId = TEAM_1_VISION_SCOPE_ID;
        JSONObject created = create(1, item("RISK", "Team turnover", "A team member may leave.").put("homeDocumentType", "SRS"), this.studentJohnToken);
        assertThat(created.getBoolean("flag")).as(created.toString()).isTrue();
        assertThat(created.getJSONObject("data").getString("homeDocumentType")).isEqualTo("VISION_SCOPE");
        assertThat(itemKeys(visionScopeId, "RISKS")).containsExactly(created.getJSONObject("data").getString("artifactKey"));
    }

    @Test
    void createArtifact_UnknownEnumValue_Malformed() throws Exception {
        JSONObject refused = create(1, item("OTHER", "Legacy", "The removed fallback type."), this.studentJohnToken);
        assertThat(refused.getInt("code")).isEqualTo(StatusCode.INVALID_ARGUMENT);
        assertThat(refused.getString("message")).isEqualTo("The request is malformed.");
    }

    @Test
    void createArtifact_Extension4a_FieldErrors() throws Exception {
        JSONObject refused = create(1, new JSONObject().put("title", "  ").put("content", ""), this.studentJohnToken);
        assertThat(refused.getInt("code")).isEqualTo(StatusCode.INVALID_ARGUMENT);
        JSONObject errors = refused.getJSONObject("data");
        assertThat(errors.has("type")).as(errors.toString()).isTrue();
        assertThat(errors.has("title")).as(errors.toString()).isTrue();
        assertThat(errors.has("content")).as(errors.toString()).isTrue();
        // 4a1, the nature and location of the error: the message the toast shows names every reason, in field order.
        assertThat(refused.getString("message")).isEqualTo("Requirement artifact content must not be empty. "
                + "Requirement artifact title must not be empty. Requirement artifact type must not be null.");

        // The limit is 1,000 characters (docs/design/art.md, Title length); it was 255 until issue #225.
        JSONObject tooLong = create(1, item("FUNCTIONAL_REQUIREMENT", "x".repeat(1001), "Content."), this.studentJohnToken);
        assertThat(tooLong.getInt("code")).isEqualTo(StatusCode.INVALID_ARGUMENT);
        assertThat(tooLong.getJSONObject("data").getString("title")).isEqualTo("Title must be at most 1,000 characters.");
        assertThat(tooLong.getString("message")).isEqualTo("Title must be at most 1,000 characters.");
    }

    @Test
    void createArtifact_TitleOfOneThousandCharacters_Saved() throws Exception {
        // A success metric's title is "the indicator and the target, by when" (VISION_SCOPE.yml), often a long sentence.
        String title = "On-time submission of weekly activity reports rises by 20% within one term. ".repeat(14).substring(0, 1000);
        JSONObject created = create(1, item("SUCCESS_METRIC", title, "Source: the system's submission records."), this.studentJohnToken);
        assertThat(created.getBoolean("flag")).as(created.toString()).isTrue();
        assertThat(created.getJSONObject("data").getString("title")).isEqualTo(title);
    }

    @Test
    void updateArtifact_Extension6a_TitleTooLong_Refused() throws Exception {
        int version = artifactVersion(9);
        String titleBefore = this.requirementArtifactRepository.findById(9L).orElseThrow().getTitle();

        JSONObject refused = update(9, item("FUNCTIONAL_REQUIREMENT", "x".repeat(1001), "The system shall let users sign in.").put("version", version), this.studentJohnToken);
        assertThat(refused.getInt("code")).isEqualTo(StatusCode.INVALID_ARGUMENT);
        assertThat(refused.getString("message")).isEqualTo("Title must be at most 1,000 characters.");
        assertThat(this.requirementArtifactRepository.findById(9L).orElseThrow().getTitle()).isEqualTo(titleBefore);
        assertThat(artifactVersion(9)).isEqualTo(version);
    }

    @Test
    void createArtifact_Extension8a_HomeDocumentLockedForReview_Refused() throws Exception {
        RequirementDocument srs = this.documentRepository.findByTeamTeamIdAndType(1, DocumentType.SRS).orElseThrow();
        srs.setStatus(DocumentStatus.SUBMITTED);
        this.documentRepository.saveAndFlush(srs);

        JSONObject refused = create(1, item("FUNCTIONAL_REQUIREMENT", "Late addition", "The system shall do one more thing."), this.studentJohnToken);
        assertThat(refused.getInt("code")).isEqualTo(StatusCode.INVALID_ARGUMENT);
        assertThat(refused.getString("message")).isEqualTo("The Software Requirements Specification is locked for review, so it cannot be changed.");
        assertThat(itemKeys(1L, "NON_USE_CASE_FUNCTIONAL_REQUIREMENTS")).containsExactly("FR-user-authentication", "FR-input-validation", "FR-change-notification");
    }

    @Test
    void createArtifact_Extension8a_ActorFromTheUseCaseEditor_VisionAndScopeLockedForReview_Refused() throws Exception {
        // The use case editor's actor entry point (UC-DOC-create-use-case 3a, UC-DOC-edit-use-case 6c) is refused
        // like any other create when the actor's home document is locked for review.
        RequirementDocument visionScope = this.documentRepository.findByTeamTeamIdAndType(1, DocumentType.VISION_SCOPE).orElseThrow();
        visionScope.setStatus(DocumentStatus.SUBMITTED);
        this.documentRepository.saveAndFlush(visionScope);
        List<String> before = itemKeys(TEAM_1_VISION_SCOPE_ID, "STAKEHOLDER_PROFILES");

        JSONObject refused = create(1, item("STAKEHOLDER", "Teaching Assistant", "Grades weekly reports."), this.studentJohnToken);
        assertThat(refused.getInt("code")).isEqualTo(StatusCode.INVALID_ARGUMENT);
        assertThat(refused.getString("message")).isEqualTo("The " + visionScope.getTitle() + " is locked for review, so it cannot be changed.");
        assertThat(itemKeys(TEAM_1_VISION_SCOPE_ID, "STAKEHOLDER_PROFILES")).isEqualTo(before);
    }

    @Test
    void createArtifact_Extension8b_HomeDocumentNotCreated_Refused() throws Exception {
        // Mavis is on team 3, which has no documents.
        JSONObject refused = create(3, item("FUNCTIONAL_REQUIREMENT", "Export", "The system shall export data."), this.studentMavisToken);
        assertThat(refused.getInt("code")).isEqualTo(StatusCode.INVALID_ARGUMENT);
        assertThat(refused.getString("message")).isEqualTo("The team's Software Requirements Specification has not been created yet. The course admin creates the team's documents.");
    }

    @Test
    void createArtifact_BodyIdIgnored_AnotherTeamsRowUntouched() throws Exception {
        RequirementArtifact team2Fr = this.requirementArtifactRepository.findAll().stream()
                .filter(a -> "Data export".equals(a.getTitle()) && a.getTeam().getTeamId() == 2).findFirst().orElseThrow();
        JSONObject created = create(1, item("FUNCTIONAL_REQUIREMENT", "Overwritten", "Overwritten content.").put("id", team2Fr.getId()).put("version", 7), this.studentJohnToken);
        assertThat(created.getBoolean("flag")).as(created.toString()).isTrue();
        JSONObject data = created.getJSONObject("data");
        assertThat(data.getLong("id")).isNotEqualTo(team2Fr.getId());
        assertThat(data.getString("artifactKey")).isEqualTo("FR-overwritten"); // the key it was sent, appended after the seeded three
        assertThat(data.getInt("version")).isZero();
        assertThat(itemKeys(1L, "NON_USE_CASE_FUNCTIONAL_REQUIREMENTS")).containsExactly("FR-user-authentication", "FR-input-validation", "FR-change-notification", "FR-overwritten");

        this.entityManager.flush();
        this.entityManager.clear();
        RequirementArtifact reread = this.requirementArtifactRepository.findById(team2Fr.getId()).orElseThrow();
        assertThat(reread.getTeam().getTeamId()).isEqualTo(2);
        assertThat(reread.getTitle()).isEqualTo("Data export");
    }

    @Test
    void createArtifact_LockHolderUndisturbed() throws Exception {
        // John holds the functional requirement list's lock and is editing its prose; Eric adds an item to the same list meanwhile.
        this.mockMvc.perform(put(this.baseUrl + "/teams/1/documents/1/document-sections/" + frListId() + "/lock").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"reason\": \"Editing\"}").accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentJohnToken))
                .andExpect(jsonPath("$.flag").value(true));
        int version = sectionVersion(frListId());

        JSONObject created = create(1, item("FUNCTIONAL_REQUIREMENT", "Audit log", "The system shall log every change."), this.studentEricToken);
        assertThat(created.getBoolean("flag")).as(created.toString()).isTrue();
        this.entityManager.flush();
        assertThat(sectionVersion(frListId())).as("a create leaves the document section's version alone").isEqualTo(version);

        JSONObject body = new JSONObject().put("type", "LIST").put("content", "John's prose.").put("version", version);
        MvcResult result = this.mockMvc.perform(put(this.baseUrl + "/teams/1/documents/1/document-sections/" + frListId()).contentType(MediaType.APPLICATION_JSON)
                .content(body.toString()).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentJohnToken)).andReturn();
        JSONObject saved = new JSONObject(result.getResponse().getContentAsString());
        assertThat(saved.getBoolean("flag")).as(saved.toString()).isTrue();
        assertThat(saved.getJSONObject("data").getJSONArray("requirementArtifacts").length()).isEqualTo(4);
    }

    @Test
    void createArtifact_Instructor_OfTheTeamsCourseSectionAllowed_OfAnotherRefused() throws Exception {
        JSONObject created = create(1, item("FUNCTIONAL_REQUIREMENT", "Instructor example", "The system shall show an example."), this.adminBingyangToken);
        assertThat(created.getBoolean("flag")).as(created.toString()).isTrue();

        JSONObject refused = create(1, item("FUNCTIONAL_REQUIREMENT", "Not mine", "The system shall do something."), this.adminTimToken);
        assertThat(refused.getInt("code")).isEqualTo(StatusCode.FORBIDDEN);
    }

    // ---- UC-ART-edit-artifact, as far as the cutover needs (docs/design/art.md, Tests) ----

    @Test
    void updateArtifact_Extension10a_StaleVersionConflicts_MissingVersionRefused() throws Exception {
        int version = artifactVersion(9);
        JSONObject first = update(9, item("FUNCTIONAL_REQUIREMENT", "User sign-in", "The system shall let users sign in.").put("version", version), this.studentJohnToken);
        assertThat(first.getBoolean("flag")).as(first.toString()).isTrue();
        assertThat(first.getJSONObject("data").getInt("version")).isEqualTo(version + 1);

        JSONObject stale = update(9, item("FUNCTIONAL_REQUIREMENT", "Stale edit", "Written from an old copy.").put("version", version), this.studentEricToken);
        assertThat(stale.getBoolean("flag")).isFalse();
        assertThat(stale.getInt("code")).isEqualTo(StatusCode.CONFLICT);

        JSONObject noVersion = update(9, item("FUNCTIONAL_REQUIREMENT", "No version", "Sent without one."), this.studentJohnToken);
        assertThat(noVersion.getInt("code")).isEqualTo(StatusCode.INVALID_ARGUMENT);
        assertThat(noVersion.getString("message")).isEqualTo("The requirement artifact's version is required to save a change.");
    }

    @Test
    void updateArtifact_HomeDocumentLockedForReview_Refused() throws Exception {
        RequirementDocument srs = this.documentRepository.findByTeamTeamIdAndType(1, DocumentType.SRS).orElseThrow();
        srs.setStatus(DocumentStatus.SUBMITTED);
        this.documentRepository.saveAndFlush(srs);

        JSONObject refused = update(9, item("FUNCTIONAL_REQUIREMENT", "Changed under review", "Should not save.").put("version", artifactVersion(9)), this.studentJohnToken);
        assertThat(refused.getInt("code")).isEqualTo(StatusCode.INVALID_ARGUMENT);
        assertThat(refused.getString("message")).contains("locked for review");
    }

    @Test
    void updateArtifact_OtherTeamsArtifactThroughOwnTeamUrl_NotFound() throws Exception {
        // Woody is on team 2 and names team 2 in the URL, so the route rule passes; artifact 9 is team 1's.
        MvcResult result = this.mockMvc.perform(put(this.baseUrl + "/teams/2/requirement-artifacts/9").contentType(MediaType.APPLICATION_JSON)
                .content(item("FUNCTIONAL_REQUIREMENT", "Taken", "Not mine.").put("version", 0).toString()).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentWoodyToken)).andReturn();
        JSONObject response = new JSONObject(result.getResponse().getContentAsString());
        assertThat(response.getInt("code")).isEqualTo(StatusCode.NOT_FOUND);

        // Without a version it is still 404: the team-scoped load comes before the version check, so the answer for
        // another team's artifact never depends on what the body carries.
        MvcResult noVersion = this.mockMvc.perform(put(this.baseUrl + "/teams/2/requirement-artifacts/9").contentType(MediaType.APPLICATION_JSON)
                .content(item("FUNCTIONAL_REQUIREMENT", "Taken", "Not mine.").toString()).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentWoodyToken)).andReturn();
        assertThat(new JSONObject(noVersion.getResponse().getContentAsString()).getInt("code")).isEqualTo(StatusCode.NOT_FOUND);
    }

    @Test
    void updateArtifact_TypeWithNoListHome_Refused() throws Exception {
        // The generic PUT would otherwise bypass the use case lock, the shared-condition wording rule and the glossary.
        for (RequirementArtifactType type : List.of(RequirementArtifactType.GLOSSARY_TERM, RequirementArtifactType.USE_CASE, RequirementArtifactType.PRECONDITION)) {
            RequirementArtifact target = this.requirementArtifactRepository.findAll().stream()
                    .filter(a -> a.getType() == type && a.getTeam().getTeamId() == 1).findFirst()
                    .orElseThrow(() -> new AssertionError("No team 1 " + type + " in the seed data"));
            JSONObject refused = update(target.getId(), item(type.name(), "Renamed here", "Should not save.").put("version", target.getVersion()), this.studentJohnToken);
            assertThat(refused.getInt("code")).as(type.name()).isEqualTo(StatusCode.INVALID_ARGUMENT);
            assertThat(refused.getString("message")).as(type.name()).contains("is not edited here");
        }
    }

    // ---- UC-ART-delete-artifact (docs/design/art.md, Tests) ----
    // Team 1's seed: FR-user-authentication and FR-input-validation each derive from UC-create-use-case, BO-requirements-quality is the target of UC-create-use-case's link, stakeholders 1 and 2 are
    // UC-create-use-case's primary and secondary actors. FR-change-notification and the external system are referenced by nothing.

    @Test
    void deleteArtifact_MainFlow_RowGoneAndListClosesUp() throws Exception {
        long fr3 = idOf(1, "FR-change-notification");
        JSONObject deleted = deleteArtifact(1, fr3, artifactVersion(fr3), this.studentJohnToken);
        assertThat(deleted.getBoolean("flag")).as(deleted.toString()).isTrue();
        assertThat(deleted.getString("message")).isEqualTo("Delete requirement artifact successfully");

        this.entityManager.flush();
        this.entityManager.clear();
        assertThat(this.requirementArtifactRepository.findById(fr3)).isEmpty();
        MvcResult read = this.mockMvc.perform(get(this.baseUrl + "/teams/1/requirement-artifacts/" + fr3)
                .accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentJohnToken)).andReturn();
        assertThat(new JSONObject(read.getResponse().getContentAsString()).getInt("code")).isEqualTo(StatusCode.NOT_FOUND);
        assertThat(itemKeys(1L, "NON_USE_CASE_FUNCTIONAL_REQUIREMENTS")).containsExactly("FR-user-authentication", "FR-input-validation");
    }

    @Test
    void deleteArtifact_Extension4a_ReferencedArtifactRefused_ReferrersNamed() throws Exception {
        long fr1 = idOf(1, "FR-user-authentication");
        JSONObject refused = deleteArtifact(1, fr1, artifactVersion(fr1), this.studentJohnToken);
        assertThat(refused.getInt("code")).isEqualTo(StatusCode.INVALID_ARGUMENT);
        assertThat(refused.getString("message")).isEqualTo("FR-user-authentication cannot be deleted while other artifacts refer to it: the link FR-user-authentication DERIVES_FROM UC-create-use-case. Remove or repoint these references first.");
        JSONObject referrer = refused.getJSONArray("data").getJSONObject(0);
        assertThat(referrer.getString("artifactKey")).isEqualTo("UC-create-use-case");
        assertThat(referrer.getString("relation")).isEqualTo("LINK_FROM");
        assertThat(referrer.getString("linkType")).isEqualTo("DERIVES_FROM");

        long stakeholder = idOf(1, "STK-student");
        JSONObject actorRefused = deleteArtifact(1, stakeholder, artifactVersion(stakeholder), this.studentJohnToken);
        assertThat(actorRefused.getInt("code")).isEqualTo(StatusCode.INVALID_ARGUMENT);
        assertThat(actorRefused.getString("message")).contains("the link UC-create-use-case PRIMARY_ACTOR STK-student");

        this.entityManager.flush();
        this.entityManager.clear();
        assertThat(this.requirementArtifactRepository.findById(fr1)).isPresent();
        assertThat(this.requirementArtifactRepository.findById(stakeholder)).isPresent();
        assertThat(itemKeys(1L, "NON_USE_CASE_FUNCTIONAL_REQUIREMENTS")).containsExactly("FR-user-authentication", "FR-input-validation", "FR-change-notification");
    }

    @Test
    void deleteArtifact_Extension7a_StaleVersionConflicts_MissingVersionRefused() throws Exception {
        long fr3 = idOf(1, "FR-change-notification");
        int seen = artifactVersion(fr3);
        JSONObject edited = update(fr3, item("FUNCTIONAL_REQUIREMENT", "Notification", "The system shall notify teammates by email.").put("version", seen), this.studentEricToken);
        assertThat(edited.getBoolean("flag")).as(edited.toString()).isTrue();
        this.entityManager.flush();

        JSONObject stale = deleteArtifact(1, fr3, seen, this.studentJohnToken);
        assertThat(stale.getInt("code")).isEqualTo(StatusCode.CONFLICT);

        JSONObject noVersion = deleteArtifact(1, fr3, null, this.studentJohnToken);
        assertThat(noVersion.getInt("code")).isEqualTo(StatusCode.INVALID_ARGUMENT);
        assertThat(noVersion.getString("message")).isEqualTo("The requirement artifact's version is required to delete it.");
        assertThat(this.requirementArtifactRepository.findById(fr3)).isPresent();
    }

    @Test
    void deleteArtifact_Precondition3_HomeDocumentLockedForReview_Refused() throws Exception {
        RequirementDocument srs = this.documentRepository.findByTeamTeamIdAndType(1, DocumentType.SRS).orElseThrow();
        srs.setStatus(DocumentStatus.SUBMITTED);
        this.documentRepository.saveAndFlush(srs);

        long fr3 = idOf(1, "FR-change-notification");
        JSONObject refused = deleteArtifact(1, fr3, artifactVersion(fr3), this.studentJohnToken);
        assertThat(refused.getInt("code")).isEqualTo(StatusCode.INVALID_ARGUMENT);
        assertThat(refused.getString("message")).isEqualTo("The Software Requirements Specification is locked for review, so it cannot be changed.");
        assertThat(this.requirementArtifactRepository.findById(fr3)).isPresent();
    }

    @Test
    void deleteArtifact_TypeWithNoListHome_Refused() throws Exception {
        for (RequirementArtifactType type : List.of(RequirementArtifactType.GLOSSARY_TERM, RequirementArtifactType.USE_CASE, RequirementArtifactType.PRECONDITION)) {
            RequirementArtifact target = this.requirementArtifactRepository.findAll().stream()
                    .filter(a -> a.getType() == type && a.getTeam().getTeamId() == 1).findFirst()
                    .orElseThrow(() -> new AssertionError("No team 1 " + type + " in the seed data"));
            JSONObject refused = deleteArtifact(1, target.getId(), target.getVersion(), this.studentJohnToken);
            assertThat(refused.getInt("code")).as(type.name()).isEqualTo(StatusCode.INVALID_ARGUMENT);
            assertThat(refused.getString("message")).as(type.name()).contains("is not deleted here");
            assertThat(this.requirementArtifactRepository.findById(target.getId())).as(type.name()).isPresent();
        }
    }

    @Test
    void deleteArtifact_CrossTeam_NonMemberForbidden_OtherTeamsIdNotFound() throws Exception {
        long fr3 = idOf(1, "FR-change-notification");
        // Woody is on team 2: team 1's URL is refused at the route, and team 1's id through team 2's URL is not found.
        assertThat(deleteArtifact(1, fr3, 0, this.studentWoodyToken).getInt("code")).isEqualTo(StatusCode.FORBIDDEN);
        assertThat(deleteArtifact(2, fr3, 0, this.studentWoodyToken).getInt("code")).isEqualTo(StatusCode.NOT_FOUND);
        // Without a version too: the team-scoped load comes first, so the answer never depends on the version.
        assertThat(deleteArtifact(2, fr3, null, this.studentWoodyToken).getInt("code")).isEqualTo(StatusCode.NOT_FOUND);
        assertThat(this.requirementArtifactRepository.findById(fr3)).isPresent();
    }

    @Test
    void deleteArtifact_CommentThreadsGoWithIt() throws Exception {
        JSONObject created = create(1, item("FUNCTIONAL_REQUIREMENT", "Audit log", "The system shall log every change."), this.studentJohnToken);
        long id = created.getJSONObject("data").getLong("id");
        MvcResult thread = this.mockMvc.perform(post(this.baseUrl + "/teams/1/requirement-artifacts/" + id + "/comment-threads")
                .contentType(MediaType.APPLICATION_JSON).content("{\"content\": \"Which changes count?\"}")
                .accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentEricToken)).andReturn();
        long threadId = new JSONObject(thread.getResponse().getContentAsString()).getJSONObject("data").getLong("id");

        // Same transaction, no clear in between: the artifact's in-memory set must already hold the new thread, or the
        // cascade misses it and the flush fails.
        JSONObject deleted = deleteArtifact(1, id, artifactVersion(id), this.studentJohnToken);
        assertThat(deleted.getBoolean("flag")).as(deleted.toString()).isTrue();
        this.entityManager.flush();
        this.entityManager.clear();
        assertThat(this.commentThreadRepository.findById(threadId)).isEmpty();
        assertThat(this.commentRepository.findAll()).noneMatch(comment -> comment.getCommentThread().getId() == threadId);
    }

    @Test
    void deleteArtifact_Instructor_OfTheTeamsCourseSectionAllowed_OfAnotherRefused() throws Exception {
        long fr3 = idOf(1, "FR-change-notification");
        assertThat(deleteArtifact(1, fr3, artifactVersion(fr3), this.adminTimToken).getInt("code")).isEqualTo(StatusCode.FORBIDDEN);
        JSONObject deleted = deleteArtifact(1, fr3, artifactVersion(fr3), this.adminBingyangToken);
        assertThat(deleted.getBoolean("flag")).as(deleted.toString()).isTrue();
    }

    @Test
    void deleteArtifact_KeyFreeAgain() throws Exception {
        // Once an artifact is deleted, its key is free for a new one (DI-artifact-key-assignment).
        long fr3 = idOf(1, "FR-change-notification");
        assertThat(deleteArtifact(1, fr3, artifactVersion(fr3), this.studentJohnToken).getBoolean("flag")).isTrue();
        JSONObject next = create(1, item("FUNCTIONAL_REQUIREMENT", "Notify on change", "The system shall notify the team of every change.").put("artifactKey", "FR-change-notification"), this.studentJohnToken);
        assertThat(next.getBoolean("flag")).as(next.toString()).isTrue();
        assertThat(next.getJSONObject("data").getString("artifactKey")).isEqualTo("FR-change-notification");
    }

    @Test
    void deleteArtifact_ItemInAList_LeavesNoGap() throws Exception {
        // The functional requirement list holds FR-user-authentication to FR-change-notification; a create appends FR-audit-log, then FR-change-notification is deleted from between FR-input-validation and it.
        JSONObject created = create(1, item("FUNCTIONAL_REQUIREMENT", "Audit log", "The system shall log every change."), this.studentJohnToken);
        assertThat(created.getBoolean("flag")).as(created.toString()).isTrue();
        long fr3 = idOf(1, "FR-change-notification");
        assertThat(deleteArtifact(1, fr3, artifactVersion(fr3), this.studentJohnToken).getBoolean("flag")).isTrue();

        // Reload from the database, past this test's persistence context, so the stored indexes are what is read.
        this.entityManager.flush();
        this.entityManager.clear();
        assertThat(itemKeys(1L, "NON_USE_CASE_FUNCTIONAL_REQUIREMENTS")).containsExactly("FR-user-authentication", "FR-input-validation", "FR-audit-log");
    }

    @Test
    void deleteArtifact_LockHolderUndisturbed() throws Exception {
        // John holds the functional requirement list's lock and is editing its prose; Eric deletes an item of the same list meanwhile.
        this.mockMvc.perform(put(this.baseUrl + "/teams/1/documents/1/document-sections/" + frListId() + "/lock").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"reason\": \"Editing\"}").accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentJohnToken))
                .andExpect(jsonPath("$.flag").value(true));
        int version = sectionVersion(frListId());

        long fr3 = idOf(1, "FR-change-notification");
        assertThat(deleteArtifact(1, fr3, artifactVersion(fr3), this.studentEricToken).getBoolean("flag")).isTrue();
        this.entityManager.flush();
        assertThat(sectionVersion(frListId())).as("a delete leaves the document section's version alone").isEqualTo(version);

        JSONObject body = new JSONObject().put("type", "LIST").put("content", "John's prose.").put("version", version);
        MvcResult result = this.mockMvc.perform(put(this.baseUrl + "/teams/1/documents/1/document-sections/" + frListId()).contentType(MediaType.APPLICATION_JSON)
                .content(body.toString()).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentJohnToken)).andReturn();
        assertThat(new JSONObject(result.getResponse().getContentAsString()).getBoolean("flag")).isTrue();
    }

    @Test
    void findReferences_None_EmptyList() throws Exception {
        JSONObject found = references(1, idOf(1, "SYS-email-service"), this.studentJohnToken);
        assertThat(found.getBoolean("flag")).as(found.toString()).isTrue();
        assertThat(found.getJSONArray("data").length()).isZero();
    }

    @Test
    void findReferences_LinksInBothDirectionsAndActorLinks() throws Exception {
        JSONObject fr1 = references(1, idOf(1, "FR-user-authentication"), this.studentJohnToken).getJSONArray("data").getJSONObject(0);
        assertThat(fr1.getString("artifactKey")).isEqualTo("UC-create-use-case");
        assertThat(fr1.getString("relation")).isEqualTo("LINK_FROM");
        assertThat(fr1.getString("linkType")).isEqualTo("DERIVES_FROM");

        JSONObject bo1 = references(1, idOf(1, "BO-requirements-quality"), this.studentJohnToken).getJSONArray("data").getJSONObject(0);
        assertThat(bo1.getString("artifactKey")).isEqualTo("UC-create-use-case");
        assertThat(bo1.getString("relation")).isEqualTo("LINK_TO");

        JSONObject primary = references(1, idOf(1, "STK-student"), this.studentJohnToken).getJSONArray("data").getJSONObject(0);
        assertThat(primary.getString("artifactKey")).isEqualTo("UC-create-use-case");
        assertThat(primary.getString("relation")).isEqualTo("LINK_TO");
        assertThat(primary.getString("linkType")).isEqualTo("PRIMARY_ACTOR");

        JSONObject secondary = references(1, idOf(1, "STK-instructor"), this.studentJohnToken).getJSONArray("data").getJSONObject(0);
        assertThat(secondary.getString("artifactKey")).isEqualTo("UC-create-use-case");
        assertThat(secondary.getString("relation")).isEqualTo("LINK_TO");
        assertThat(secondary.getString("linkType")).isEqualTo("SECONDARY_ACTOR");
    }

    @Test
    void deleteArtifact_Extension4a_LinkAddedAfterTheCheck_Refused() throws Exception {
        long fr3 = idOf(1, "FR-change-notification");
        assertThat(references(1, fr3, this.studentJohnToken).getJSONArray("data").length()).isZero();

        // Between John's check and his confirm, Eric links FR-change-notification to UC-create-use-case.
        String link = new JSONObject().put("sourceArtifactId", fr3).put("targetArtifactId", idOf(1, "UC-create-use-case")).put("type", "DERIVES_FROM").toString();
        this.mockMvc.perform(post(this.baseUrl + "/teams/1/artifact-links").contentType(MediaType.APPLICATION_JSON).content(link)
                        .accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentEricToken))
                .andExpect(jsonPath("$.flag").value(true));

        JSONObject refused = deleteArtifact(1, fr3, artifactVersion(fr3), this.studentJohnToken);
        assertThat(refused.getInt("code")).isEqualTo(StatusCode.INVALID_ARGUMENT);
        assertThat(refused.getString("message")).contains("the link FR-change-notification DERIVES_FROM UC-create-use-case");
        assertThat(this.requirementArtifactRepository.findById(fr3)).isPresent();
    }

    @Test
    void findReferences_CrossTeam_NonMemberForbidden_OtherTeamsIdNotFound() throws Exception {
        long fr1 = idOf(1, "FR-user-authentication");
        assertThat(references(1, fr1, this.studentWoodyToken).getInt("code")).isEqualTo(StatusCode.FORBIDDEN);
        assertThat(references(2, fr1, this.studentWoodyToken).getInt("code")).isEqualTo(StatusCode.NOT_FOUND);
    }

    @Test
    void deleteArtifact_NoLinkCascade_ForeignKeyRefusesADeletePastTheCheck() {
        // Straight to the repository, past the service's reference check: without a cascade, the link's foreign key
        // refuses the delete instead of the link being deleted with the artifact.
        RequirementArtifact fr1 = this.requirementArtifactRepository.findById(idOf(1, "FR-user-authentication")).orElseThrow();
        assertThatThrownBy(() -> {
            this.requirementArtifactRepository.delete(fr1);
            this.entityManager.flush();
        }).isInstanceOf(PersistenceException.class);
    }

    // ---- Artifact keys (docs/design/art.md, "Artifact keys" and Tests) ----

    @Test
    void findKeyHolder_TeamsKeyFound_FreeAndOtherTeamsKeysNot_NonMemberForbidden() throws Exception {
        JSONObject found = keyHolder(1, "FR-user-authentication", this.studentJohnToken);
        assertThat(found.getBoolean("flag")).as(found.toString()).isTrue();
        JSONObject holder = found.getJSONObject("data");
        assertThat(holder.getLong("id")).isEqualTo(idOf(1, "FR-user-authentication"));
        assertThat(holder.getString("artifactKey")).isEqualTo("FR-user-authentication");
        assertThat(holder.getString("title")).isEqualTo("User authentication");
        assertThat(holder.getString("type")).isEqualTo("FUNCTIONAL_REQUIREMENT");

        // A free key, and team 2's FR-export-csv asked through team 1's URL, both have no holder.
        assertThat(keyHolder(1, "FR-not-taken", this.studentJohnToken).isNull("data")).isTrue();
        assertThat(keyHolder(1, "FR-export-csv", this.studentJohnToken).isNull("data")).isTrue();
        // Woody is on team 2, so team 1's route refuses him before the service runs.
        assertThat(keyHolder(1, "FR-user-authentication", this.studentWoodyToken).getInt("code")).isEqualTo(StatusCode.FORBIDDEN);
    }

    @Test
    void suggestKey_AiUnavailable_SuccessWithNoKey_NothingToGoOnRefused_NonMemberForbidden() throws Exception {
        // QS-llm-outage, the backend half: the tests set no LLM provider, so the proxy answers NOT_CONFIGURED. The
        // suggestion is then a success with no key, and a create still works (FR-AI-degradation).
        JSONObject unavailable = suggest(1, new JSONObject().put("type", "RISK").put("title", "Data loss").put("content", ""), this.studentJohnToken);
        assertThat(unavailable.getBoolean("flag")).as(unavailable.toString()).isTrue();
        assertThat(unavailable.getJSONObject("data").isNull("artifactKey")).isTrue();
        assertThat(unavailable.getJSONObject("data").getBoolean("aiAvailable")).isFalse();
        assertThat(create(1, item("RISK", "Data loss", "A crash loses unsaved edits."), this.studentJohnToken).getBoolean("flag")).isTrue();

        JSONObject nothing = suggest(1, new JSONObject().put("type", "RISK").put("title", " ").put("content", ""), this.studentJohnToken);
        assertThat(nothing.getInt("code")).isEqualTo(StatusCode.INVALID_ARGUMENT);
        assertThat(nothing.getString("message")).isEqualTo("Enter a title or content first, so there is something to suggest a key from.");

        JSONObject forbidden = suggest(1, new JSONObject().put("type", "RISK").put("title", "Data loss"), this.studentWoodyToken);
        assertThat(forbidden.getInt("code")).isEqualTo(StatusCode.FORBIDDEN);
    }

    @Test
    void keyIndex_DuplicateKeyPastTheService_RefusedByTheIndexAndRecognized() {
        // The backstop of BR-artifact-key-unique (migration V14, declared on RequirementArtifact): a second artifact of
        // team 1 with FR-user-authentication, saved straight through the repository so no check runs, fails on the
        // index, and ArtifactKeys recognizes the violation as the key clash RequirementArtifactService turns into 8c.
        RequirementArtifact existing = this.requirementArtifactRepository.findById(idOf(1, "FR-user-authentication")).orElseThrow();
        RequirementArtifact duplicate = new RequirementArtifact(existing.getTeam(), RequirementArtifactType.FUNCTIONAL_REQUIREMENT, "Copy", "A copy.", "");
        duplicate.setArtifactKey("FR-user-authentication");

        assertThatThrownBy(() -> this.requirementArtifactRepository.saveAndFlush(duplicate))
                .isInstanceOfSatisfying(DataIntegrityViolationException.class,
                        violation -> assertThat(ArtifactKeys.isKeyIndexViolation(violation)).isTrue());
    }

    @Test
    void createArtifact_Extension4a_KeyFormat_Refused() throws Exception {
        List<String> before = itemKeys(TEAM_1_VISION_SCOPE_ID, "RISKS");
        Object[] keys = {JSONObject.NULL, "RI-Data", "RI-1abc", "RI--x", "RI-x-", "RI-" + "a".repeat(41), "FR-data-loss"};
        for (Object key : keys) {
            JSONObject refused = create(1, item("RISK", "Data loss", "A crash loses unsaved edits.").put("artifactKey", key), this.studentJohnToken);
            assertThat(refused.getBoolean("flag")).as(String.valueOf(key)).isFalse();
            assertThat(refused.getInt("code")).as(String.valueOf(key)).isEqualTo(StatusCode.INVALID_ARGUMENT);
        }
        assertThat(create(1, item("RISK", "Data loss", "x").put("artifactKey", "FR-data-loss"), this.studentJohnToken).getString("message"))
                .isEqualTo("The artifact key of a risk starts with RI-.");
        assertThat(itemKeys(TEAM_1_VISION_SCOPE_ID, "RISKS")).isEqualTo(before);
    }

    @Test
    void createArtifact_Extension4b_KeyHeld_RefusedNamingTheHolder_OtherTeamUnaffected() throws Exception {
        JSONObject refused = create(1, item("FUNCTIONAL_REQUIREMENT", "Sign in", "The system shall let users sign in.")
                .put("artifactKey", "FR-user-authentication"), this.studentJohnToken);
        assertThat(refused.getInt("code")).isEqualTo(StatusCode.INVALID_ARGUMENT);
        assertThat(refused.getString("message")).isEqualTo("FR-user-authentication is already used by FR-user-authentication: User authentication.");
        JSONObject holder = refused.getJSONObject("data");
        assertThat(holder.getLong("id")).isEqualTo(idOf(1, "FR-user-authentication"));
        assertThat(holder.getString("type")).isEqualTo("FUNCTIONAL_REQUIREMENT");

        // Keys are unique within a team (BR-artifact-key-unique): team 2 may hold the same key.
        JSONObject team2 = create(2, item("FUNCTIONAL_REQUIREMENT", "Sign in", "The system shall let users sign in.")
                .put("artifactKey", "FR-user-authentication"), this.studentWoodyToken);
        assertThat(team2.getBoolean("flag")).as(team2.toString()).isTrue();
    }

    @Test
    void updateArtifact_RenameKey_Extensions6a6b10a() throws Exception {
        long fr2 = idOf(1, "FR-input-validation");
        JSONObject body = item("FUNCTIONAL_REQUIREMENT", "Validation", "The system shall validate user inputs.");

        // 6a: a malformed new key.
        JSONObject malformed = update(fr2, new JSONObject(body.toString()).put("artifactKey", "FR-Validate").put("version", artifactVersion(fr2)), this.studentJohnToken);
        assertThat(malformed.getInt("code")).isEqualTo(StatusCode.INVALID_ARGUMENT);

        // 6b: a key another artifact holds, named with the holder as data.
        JSONObject held = update(fr2, new JSONObject(body.toString()).put("artifactKey", "FR-user-authentication").put("version", artifactVersion(fr2)), this.studentJohnToken);
        assertThat(held.getString("message")).startsWith("FR-user-authentication is already used by");
        assertThat(held.getJSONObject("data").getString("artifactKey")).isEqualTo("FR-user-authentication");

        // A free new key is the rename; the artifact's links are untouched (it derives from the seeded use case).
        int linksBefore = this.requirementArtifactRepository.findById(fr2).orElseThrow().getOutgoingArtifactLinks().size();
        JSONObject renamed = update(fr2, new JSONObject(body.toString()).put("artifactKey", "FR-validate-inputs").put("version", artifactVersion(fr2)), this.studentJohnToken);
        assertThat(renamed.getBoolean("flag")).as(renamed.toString()).isTrue();
        assertThat(renamed.getJSONObject("data").getString("artifactKey")).isEqualTo("FR-validate-inputs");
        this.entityManager.flush();
        this.entityManager.clear();
        assertThat(this.requirementArtifactRepository.findById(fr2).orElseThrow().getOutgoingArtifactLinks()).hasSize(linksBefore);

        // 10a: a stale version with a new key is a 409, and the key stays.
        JSONObject stale = update(fr2, new JSONObject(body.toString()).put("artifactKey", "FR-validate-everything").put("version", 0), this.studentJohnToken);
        assertThat(stale.getInt("code")).isEqualTo(StatusCode.CONFLICT);
        assertThat(this.requirementArtifactRepository.findById(fr2).orElseThrow().getArtifactKey()).isEqualTo("FR-validate-inputs");
    }

    private JSONObject suggest(int teamId, JSONObject body, String token) throws Exception {
        MvcResult result = this.mockMvc.perform(post(this.baseUrl + "/teams/" + teamId + "/requirement-artifacts/key-suggestion").contentType(MediaType.APPLICATION_JSON)
                .content(body.toString()).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, token)).andReturn();
        return new JSONObject(result.getResponse().getContentAsString());
    }

    private JSONObject keyHolder(int teamId, String artifactKey, String token) throws Exception {
        MvcResult result = this.mockMvc.perform(get(this.baseUrl + "/teams/" + teamId + "/requirement-artifacts/key-holder").param("artifactKey", artifactKey)
                .accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, token)).andReturn();
        return new JSONObject(result.getResponse().getContentAsString());
    }

    private JSONObject references(int teamId, long artifactId, String token) throws Exception {
        MvcResult result = this.mockMvc.perform(get(this.baseUrl + "/teams/" + teamId + "/requirement-artifacts/" + artifactId + "/references")
                .accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, token)).andReturn();
        return new JSONObject(result.getResponse().getContentAsString());
    }

    private JSONObject deleteArtifact(int teamId, long artifactId, Integer version, String token) throws Exception {
        String url = this.baseUrl + "/teams/" + teamId + "/requirement-artifacts/" + artifactId + (version == null ? "" : "?version=" + version);
        MvcResult result = this.mockMvc.perform(delete(url).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, token)).andReturn();
        return new JSONObject(result.getResponse().getContentAsString());
    }

    /** The id of team {@code teamId}'s artifact with key {@code artifactKey}, such as "FR-change-notification". */
    private long idOf(int teamId, String artifactKey) {
        return this.requirementArtifactRepository.findAll().stream()
                .filter(a -> a.getTeam().getTeamId() == teamId && artifactKey.equals(a.getArtifactKey()))
                .findFirst().orElseThrow(() -> new AssertionError("No " + artifactKey + " for team " + teamId)).getId();
    }

    private static JSONObject item(String type, String title, String content) throws Exception {
        return new JSONObject().put("type", type).put("title", title).put("content", content).put("priority", "MEDIUM").put("notes", "");
    }

    // A body with no artifactKey gets one as a student might choose it (TestKeys), so tests about other rules need not
    // name one. A test about keys puts its own, or JSONObject.NULL to send none.
    private JSONObject create(int teamId, JSONObject body, String token) throws Exception {
        if (!body.has("artifactKey") && body.has("type") && body.has("title")) {
            body.put("artifactKey", TestKeys.keyFor(body.getString("type"), body.getString("title")));
        }
        MvcResult result = this.mockMvc.perform(post(this.baseUrl + "/teams/" + teamId + "/requirement-artifacts").contentType(MediaType.APPLICATION_JSON)
                .content(body.toString()).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, token)).andReturn();
        return new JSONObject(result.getResponse().getContentAsString());
    }

    // A body with no artifactKey sends the artifact's current one, as the editor does, so an edit renames nothing.
    private JSONObject update(long artifactId, JSONObject body, String token) throws Exception {
        if (!body.has("artifactKey")) {
            String currentKey = this.requirementArtifactRepository.findById(artifactId).map(RequirementArtifact::getArtifactKey).orElse(null);
            if (currentKey != null) {
                body.put("artifactKey", currentKey);
            }
        }
        MvcResult result = this.mockMvc.perform(put(this.baseUrl + "/teams/1/requirement-artifacts/" + artifactId).contentType(MediaType.APPLICATION_JSON)
                .content(body.toString()).accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, token)).andReturn();
        return new JSONObject(result.getResponse().getContentAsString());
    }

    /** The artifact keys of a document's list section, in list order, as the document section GET serves them. */
    private List<String> itemKeys(long documentId, String sectionKey) throws Exception {
        long sectionId = this.documentSectionRepository.findByDocumentIdAndSectionKey(documentId, sectionKey).orElseThrow().getId();
        MvcResult result = this.mockMvc.perform(get(this.baseUrl + "/teams/1/documents/" + documentId + "/document-sections/" + sectionId)
                .accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentJohnToken)).andReturn();
        JSONArray items = new JSONObject(result.getResponse().getContentAsString()).getJSONObject("data").getJSONArray("requirementArtifacts");
        java.util.List<String> keys = new java.util.ArrayList<>();
        for (int i = 0; i < items.length(); i++) {
            keys.add(items.getJSONObject(i).getString("artifactKey"));
        }
        return keys;
    }

    private int artifactVersion(long artifactId) throws Exception {
        MvcResult result = this.mockMvc.perform(get(this.baseUrl + "/teams/1/requirement-artifacts/" + artifactId)
                .accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentJohnToken)).andReturn();
        return new JSONObject(result.getResponse().getContentAsString()).getJSONObject("data").getInt("version");
    }

    private int sectionVersion(long sectionId) throws Exception {
        MvcResult result = this.mockMvc.perform(get(this.baseUrl + "/teams/1/documents/1/document-sections/" + sectionId)
                .accept(MediaType.APPLICATION_JSON).header(HttpHeaders.AUTHORIZATION, this.studentJohnToken)).andReturn();
        return new JSONObject(result.getResponse().getContentAsString()).getJSONObject("data").getInt("version");
    }

}
