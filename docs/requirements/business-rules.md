# **Project Pulse**

# **Business Rules**

# **Version 1.0**

# **Revision History**

| Date          | Version | Description | Author   |
| ------------- | ------- | ----------- | -------- |
| \<dd/mmm/yy\> | \<x.x\> | \<details\> | \<name\> |
|               |         |             |          |
|               |         |             |          |
|               |         |             |          |

# **Introduction**

## **Purpose**

This document catalogs the business rules for Project Pulse — the policies, constraints, computations, and access rules that originate outside the system and apply across multiple use cases and functional requirements. Each rule carries a stable `BR-<slug>` identifier — a name-based slug coined from the rule's gist. Use cases cite rules by identifier in their business rules field (see [use-cases.md](use-cases.md)) and the Software Requirements Specification references them where a functional or quality requirement enforces one, rather than restating the rule text. Identifiers are stable handles, never renumbered; the thematic grouping into sections is organizational only and does not affect a rule's identity.

## **Scope**

These business rules apply across Project Pulse. The course-administration rules govern who may create and configure course sections, invite and manage student and instructor accounts, form teams and assign their members, and manage rubrics. The performance-tracking rules govern how teams are staffed with their single instructor and how the weekly activity report and peer evaluation workflows are constrained (active weeks, submission windows, edit and visibility policy). The requirements-authoring rules govern who may perform which actions on a team's requirements (access and ownership), how artifacts are identified and kept unique, how concurrent editing is controlled, how deletion preserves integrity, how the review-and-submission workflow constrains editing, how the AI assistants behave, how project source material is handled, and how comments and feedback are governed. Defined terms are catalogued in [project-glossary.md](project-glossary.md).

# **Course Administration**

- **BR-section-admin-only:** Only a course admin may create or edit a course section, configure its active-weeks window (per BR-active-weeks), assign a rubric to it, or remove an instructor from it.
- **BR-invitations-admin-only:** Only a course admin may invite students to a course section or invite or add instructors to a course section. Each invitation is delivered by email with a registration link unique to the invitee.
- **BR-account-self-setup:** A student or instructor sets up her own account by using the unique registration link from her invitation email; the system permits self-setup only against an unconsumed invitation.
- **BR-team-admin-only:** Only a course admin may create, edit, or delete a team within a course section, and only a course admin may assign students or instructors to a team or remove them from one. How many instructors a team may have (at most one) is governed by BR-team-single-instructor.
- **BR-student-lifecycle:** A course admin, or an instructor assigned to the student's course section, may deactivate or reactivate a student — deactivation revokes the student's access while preserving her submitted work. Only a course admin may delete a student; deletion is physical and unrecoverable and also removes the student's weekly activity reports and peer evaluations.
- **BR-instructor-lifecycle:** Only a course admin may deactivate or reactivate an instructor; deactivation revokes the instructor's access while retaining her record.
- **BR-rubric-admin-only:** Only a course admin may create, edit, or delete a rubric or its criteria.

# **Teams and Instructor Assignment**

- **BR-team-single-instructor:** Each team has at most one instructor, its TCU instructor, and may have none until one is assigned; an instructor may supervise several teams.

# **Weekly Activity Report and Peer Evaluation**

- **BR-active-weeks:** A student may submit a peer evaluation only for a week that is one of her course section's active weeks; combined with the previous-week rule (BR-evaluation-submission-window), each active week is evaluated during the *following* calendar week — so the first active week is evaluated in the second active week, and the last active week is evaluated in the week after the active window closes (which need not itself be active). The gate is on the evaluated week being active, not on the date of submission. A weekly activity report, by contrast, may be submitted regardless of the active-weeks window. A course section's active weeks are configured per section by its course admin (BR-section-admin-only, UC-SEC-setup-active-weeks).
    - *Active-weeks guidance (instructor reference, not enforced by the system): fall sections usually run weeks 5 through 15 of the semester (winter holidays inactive) and spring sections weeks 1 through 15. The enforced window is whatever the course admin configures per section.*
- **BR-team-assignment-required:** Only a student authors a weekly activity report or a peer evaluation, and only once she is assigned to a team. A student enrolls in a course section before she is assigned to a team, so until that assignment she has no team whose work she could report on and no teammates she could evaluate, and she may not submit either record. The rule governs authoring only. What she may read is governed by BR-team-scoped-access and, for peer evaluations, by BR-evaluation-visibility: a student on no team reads an empty report rather than a refusal, and a student removed from a team still reads the peer evaluations her teammates wrote of her while she was on it. An instructor or course admin does not author them at all; she reads the records of the course sections she is assigned to or owns, per BR-section-scoped-access. A submission that fails either condition is rejected by naming the unmet condition, not as a permission refusal.
- **BR-evaluation-editable-until-close:** A peer evaluation remains editable by its evaluator while its submission window is open — re-submitting updates the existing evaluation in place. The system applies no separate finalize or completion action; the close of the submission window (BR-evaluation-submission-window) is itself the lock that makes the evaluation read-only.
- **BR-evaluation-submission-window:** A student may submit a peer evaluation only for the previous week, and has that one week to complete it; both the initial submission and any later edits must occur within this window. A student who fails to complete a peer evaluation in that window cannot make it up, and an evaluation can no longer be changed once its window has closed.
- **BR-evaluation-private-comment:** When submitting a peer evaluation, the evaluator may optionally include a private comment about the teammate being evaluated. A private comment is visible only to the instructor assigned to the course section (and course admin, per BR-role-based-access); it is never shown to the evaluatee or any other student on the team. Private comments exist to give students a safe channel to raise concerns early.
- **BR-evaluation-visibility:** For a peer evaluation, a student may see only her own rubric criterion scores, public comments (not private comments — see BR-evaluation-private-comment), and overall grade.
- **BR-submission-owed:** For a given week, a student owes a weekly activity report until at least one activity of hers is recorded for that week, in any status, and owes a peer evaluation until she has evaluated every member of her current team whose account is active, herself included, for that week. Only a student who is on a team and whose account is active owes either record (BR-team-assignment-required, BR-student-lifecycle). Deleting her last activity for a week makes the report owed again. This is the one definition of "has not submitted": reminders and every report that lists who has not turned something in apply it, and none restates it.

# **Access and Ownership**

- **BR-team-scoped-access:** A team is the ownership boundary for all student work. A student may access team-owned work only within a team she belongs to; she may not access another team's requirements graph, documents, project source material, weekly activity reports, or peer evaluations. Team membership is a necessary condition, not a sufficient one: what a student may do with a given kind of work inside her own team is governed by the rule for that kind of work (peer evaluations are narrowed to her own results by BR-evaluation-visibility and BR-evaluation-private-comment, while requirement content and her team's weekly activity reports are hers to reach throughout the team). (This is the default "Security/access concerns" rule cited by the authoring use cases.)
- **BR-section-scoped-access:** A course section is the ownership boundary for instructor access. An instructor may access the student work, teams, and configuration only of the course sections she is assigned to, and a course admin only of the course sections belonging to the courses she owns. Within such a course section she reaches every team's work: the team boundary of BR-team-scoped-access constrains students, not instructors.
- **BR-role-based-access:** The system enforces role-based access control across the course admin, instructor, and student roles; each operation is permitted only for the roles authorized for it. A course admin is also an instructor of her course and holds every instructor capability in addition to her course-ownership privileges.
- **BR-document-creation:** Only a course admin may create a team's requirement documents, and each document type is created at most once per team — an existing document cannot be regenerated or overwritten.
- **BR-section-config-access:** Only an instructor assigned to a course section may view or edit that course section's teaching context, per-assistant assistant instructions, and cross-document review criteria, and may enable or disable its AI assistants.

# **Identity and Uniqueness**

- **BR-artifact-key-unique:** Every artifact key is unique within a team. An artifact key is name-based (a type prefix and a slug the student may choose); it does not change when the artifact's content is edited, and changes only when a student deliberately renames it.
- **BR-glossary-term-unique:** A glossary term name is unique within a team's glossary, so each term carries a single authoritative definition.
- **BR-use-case-name-unique:** A use case name is unique within a team's Use Cases document.
- **BR-link-constraints:** A requirement link is unique on the combination of (source artifact, target artifact, link type); an artifact may not link to itself; and a link type is permitted only between artifact types for which it is defined (see the link-type compatibility matrix below).

**Link-type compatibility matrix (BR-link-constraints).** Each link is read source → target, and no artifact may link to itself. The matrix classifies *requirement* artifact types into four abstraction tiers, plus a set of *cross-cutting* artifact types:

- Tier 1 — Business/Vision: Business Problem, Business Opportunity, Business Objective, Success Metric
- Tier 2 — Feature: Feature
- Tier 3 — Behavioral: Use Case, User Story
- Tier 4 — Detailed/system: Functional Requirement, Quality Attribute, External Interface Requirement, Constraint, Data Requirement, Operating Environment
- Cross-cutting: Stakeholder, External System, Risk, Assumption, Dependency, Business Rule, glossary term
- Architecture: Key Decision, Quality Scenario, Technical Risk, Technical Debt

Precondition and Postcondition belong to no tier; they take part only in REFERENCES and ENABLES links. The architecture types belong to no tier either: they are architecture items, not requirements, and they take part in REFERENCES links and in the MITIGATES and IMPACTS links named below.

A lower tier number is a higher level of abstraction (Tier 1 is the highest). The permitted source → target combinations per link type are:

| Link type | Permitted source → target | Direction rule |
| ---- | ---- | ---- |
| DERIVES_FROM | A Tier 1–4 requirement artifact → a Tier 1–4 requirement artifact | Source tier number ≥ target tier number (a link must not point from a higher-level artifact down to a lower-level one); same-tier decomposition is allowed. Use DERIVES_FROM when the source was decomposed/derived from the target. |
| REALIZES | A Tier 2–4 requirement artifact → a Tier 1–4 requirement artifact | Same tier-direction constraint as DERIVES_FROM. Use REALIZES when the source fulfills or satisfies the target rather than being decomposed from it (e.g., use case → Feature, Feature → Business Objective). A future release adds design/implementation artifacts as sources → Tier 4 targets. |
| REFERENCES | Any artifact → any artifact | The general-purpose catch-all; no tier constraint. Use it (and only it) when an endpoint is a glossary term, or when no more specific link type applies. |
| IMPACTS | Quality Attribute, Constraint, Business Rule, Risk, Dependency, Technical Risk, or Technical Debt → any requirement artifact | Source is a cross-cutting or constraining artifact whose change or presence affects the target. IMPACTS records change impact, not conformance: a business rule that the target must obey CONSTRAINS it instead. |
| CONSTRAINS | Business Rule → Use Case or Functional Requirement | The target must conform to the source business rule. A use case names its business rules this way (BR-use-case-business-rules). |
| MITIGATES | Functional Requirement, Quality Attribute, Constraint, Business Rule, use case, Feature, or Key Decision → a Risk or a Technical Risk | Target must be a Risk (business-level) or a Technical Risk (in the system's technical design). |
| MOTIVATES | Stakeholder, Business Problem, or Business Opportunity → any requirement artifact | Source expresses a need or driver that motivates the target. |
| ENABLES | Postcondition → Precondition | Source must be a postcondition and target a precondition. Use ENABLES when the outcome of one use case is what makes another use case's precondition true. The two conditions keep their own wording. For example, "The student is assigned to a team." ends one use case and is required before another can start. |
| PRIMARY_ACTOR | Use Case → Stakeholder or External System | The source is the use case and the target is its primary actor (BR-use-case-actor-types). |
| SECONDARY_ACTOR | Use Case → Stakeholder or External System | The source is the use case and the target is one of its secondary actors (BR-use-case-actor-types). |

The artifact types named here are the canonical `RequirementArtifactType` set (glossary ↔ the SRS's Business Domain Model enum) — the **product's student-facing taxonomy** for typing artifacts in a team's own requirements graph, **not** this spec's own requirement-class/ID inventory (the two share names but are different lists; see the `RequirementArtifactType` note in the SRS's Business Domain Model). Stakeholder and Dependency are tracked artifact types. User stories are a deferred type (see the SRS's Business Domain Model); a User Story, when present, is a Tier 3 behavioral artifact.

# **Document Composition**

- **BR-artifact-home:** Every requirement artifact of a type that has a document section home is an item of exactly one list-type document section, its home, as the artifact type → authoring home table in the SRS's Business Domain Model assigns it; a list-type document section holds only artifacts of the types it is the home of. Each such type has exactly one home, so an artifact never moves between document sections; the business-level assumptions and dependencies of the Vision and Scope are their own types (Business Assumption, Business Dependency), apart from the SRS's Assumption and Dependency. An artifact created while editing a list-type document section takes one of the types that document section admits. An artifact's type never changes after creation. Glossary terms, use cases, preconditions, and postconditions have no document section home.
- **BR-section-artifact-removal:** Removing a requirement artifact from its home document section deletes the artifact, under BR-deletion-integrity. This is unlike a use case's preconditions and postconditions, where removing one removes only the reference (BR-use-case-condition-shared).

# **Use Case Composition**

- **BR-use-case-actor-types:** The primary actor and every secondary actor of a use case is a stakeholder or an external system of the team that owns the use case; no other requirement artifact may serve as an actor. A use case has exactly one primary actor and zero or more secondary actors, and no actor is both the primary actor and a secondary actor of the same use case.
- **BR-use-case-business-rules:** Every business rule of a use case is a business rule of the team that owns the use case; no other requirement artifact may serve as one. A use case has zero or more business rules, each recorded as a CONSTRAINS artifact link from the business rule to the use case, and removing a business rule from a use case removes only the link.
- **BR-use-case-condition-shared:** A precondition or postcondition is a requirement artifact of its team that any number of that team's use cases may reference. Its type is `PRECONDITION` or `POSTCONDITION` according to the list it belongs to, each use case orders its own preconditions and postconditions, and removing one from a use case removes only that reference.
- **BR-shared-condition-wording:** The wording of a precondition or postcondition is never changed through a use case, whether or not another use case references it; it is changed only on the condition itself, and the change applies to every use case that references it.

# **Editing and Locking**

- **BR-edit-lock-required:** Editing a document section's content or a use case requires an exclusive lock on that authoring destination, held by the editing student; at most one student may hold a given lock at a time. Creating, changing, moving, reordering, or deleting a requirement artifact that has a document section home, or changing a glossary term, requires no lock: a change based on a version of the artifact, or of its home document section's order, that a teammate has since changed is refused instead.
- **BR-lock-expiry:** An edit lock expires a configurable interval (default 15 minutes) after it is acquired or, if its holder has saved the authoring destination since, after her last save, and is then released automatically, freeing the authoring destination for another student; an expired lock is cleared the next time the destination is read or a lock on it is requested. Only a save renews a lock: the holder asking for the same lock again does not extend it.
- **BR-collab-no-overwrite:** Real-time collaboration shall not overwrite or corrupt content already saved by another collaborator.

# **Deletion Integrity**

- **BR-deletion-integrity:** A glossary term or requirement artifact that is still referenced by another artifact may not be deleted; the references must be removed or repointed first. Deletion is physical: a deleted item is permanently removed, cannot be recovered, and its key becomes free for a new item to use.

# **Review and Submission**

- **BR-review-lock:** On submission for review, a requirement document is locked for review and becomes read-only to all students on the team until an instructor returns it for revision.
- **BR-review-authority:** Only an instructor assigned to the course section may review, accept, or return that team's submitted documents; returning a document for revision unlocks it for student editing.

# **AI Assistants**

- **BR-assistant-enablement:** An AI assistant is available to a course section's students only while the instructor has enabled it for that course section. The drafting assistant is disabled by default.
- **BR-assistant-socratic:** Assistants are Socratic: they ask, critique, explain, structure, and route, but never author or silently insert finished requirement content on a student's behalf.
- **BR-explicit-acceptance:** Assistant-proposed content is applied only through explicit, per-item acceptance by the student; the system provides no "accept all" shortcut, and every finding or proposal carries an instructive rationale.
- **BR-authored-prevails:** Where a team's authored-and-verified requirements conflict with its imported project source material, the authored content prevails; an assistant shall not treat the (possibly stale) pitch materials as authoritative over current verified requirements.

# **Project Source Material**

- **BR-source-material-import:** Only a member of the team that owns the project may import its project source material; imported materials are project inputs, not authored requirement content, and are not graded as requirements.

# **Comments and Feedback**

- **BR-comment-access:** A comment may be created and resolved by any student on the team that owns the commented requirement document, document section, or requirement artifact, and by the instructor assigned to the course section. Because comments record discussion and feedback rather than authored requirement content, commenting and resolving are permitted regardless of whether the document is locked for review; the review lock (BR-review-lock) restricts edits to requirement content only, not commenting.
