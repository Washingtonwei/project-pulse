# **Project Pulse**

# **Use Cases**

# **Version 1.0**

# **Revision History**

| Date | Version | Description | Author |
| ----- | ----- | ----- | ----- |
| \<dd/mmm/yy\> | \<x.x\> | \<details\> | \<name\> |
|  |  |  |  |
|  |  |  |  |
|  |  |  |  |

# **Introduction**

## **Purpose**

This document is the behavioral specification of Project Pulse — every user-initiated workflow it supports, written as a use case in the Wiegers & Beatty template (the field-by-field guidance follows below). Each use case carries a stable `UC-<AREA>-<slug>` identifier — a short area code (e.g., `SEC`, `WAR`, `DOC`, `AI`) plus a kebab-case name-based slug coined from the use case's name, unique within its area. Identifiers are stable handles, never renumbered; the area grouping is organizational only and does not affect a use case's identity. **A use case is itself a high-level functional requirement:** its "The system…" steps plus its Associated Information are its detailed functional specification, so the Software Requirements Specification does not restate use-case flows as separate functional requirements.

## **Scope**

This catalog covers Project Pulse end to end — the shared foundation (course sections, teams, students, instructors, accounts, rubrics), the performance-tracking workflows (weekly activity reports, peer evaluations, and reminders to the students who have not submitted them), and the Requirements Authoring & Management (RAM) areas (templates and provisioning, glossary, documents, artifacts, links, validation, collaboration, review and submission, export, AI configuration, and AI assistants). Other docs cite use cases by identifier rather than restate their flows: the [Software Requirements Specification](software-requirements-specification.md) lists each `UC-<AREA>-<slug>` in its Use Cases section as a high-level functional requirement, [traceability.md](../traceability.md) carries one row per use case mapping it to the non-use-case `FR-<AREA>-<slug>`s it honors, the area design doc that realizes it, and the code modules and tests that implement it, and per-area design docs cite the use cases they design. In the other direction, this document cites business rules ([business-rules.md](business-rules.md), `BR-<slug>`) in each use case's Business Rules field and uses defined terms from [project-glossary.md](project-glossary.md) verbatim.

# **Use Case Template**

The headings below describe each field of the use-case template (Wiegers & Beatty). The use cases themselves begin in the [Use Case List](#use-case-list) section.

***Use Case ID and Name***
*Give each use case a unique integer sequence number identifier. State a concise name for the use case that indicates the value the use case would provide to some user. Begin with an action verb, followed by an object.*

***Author and Date Created***
*Enter the name of the person who initially wrote this use case and the date it was written.*

***Primary and Secondary Actors***
*An actor is a person or other entity external to the software system being specified who interacts with the system and performs use cases to accomplish tasks. Different actors often correspond to different user classes, or roles, identified from the customer community that will use the product. Name the primary actor that will be initiating this use case and any other secondary actors who will participate in completing execution of the use case.*

***Trigger***
*Identify the business event, system event, or user action that initiates the use case. This trigger alerts the system that it should begin testing the preconditions for the use case so it can judge whether to proceed with execution.*

***Description***
*Provide a brief description of the reason for and outcome of this use case, or a high-level description of the sequence of actions and the outcome of executing the use case.*

***Preconditions***
*List any activities that must take place, or any conditions that must be true, before the use case can be started. The system must be able to test each precondition. Number each precondition. Example: PRE-1: User's identity has been authenticated.*

***Postconditions***
*Describe the state of the system at the successful conclusion of the use case execution. Label each postcondition in the form POST-X, where X is a sequence number. Example: POST-1: Price of item in the database has been updated with the new value.*

***Main Success Scenario/Normal Flow***
*Provide a description of the user actions and corresponding system responses that will take place during execution of the use case under normal, expected conditions. This dialog sequence will ultimately lead to accomplishing the goal stated in the use case name and description. Show a numbered list of actions performed by the actor, alternating with responses provided by the system. The normal flow is numbered "X.0", where "X" is the use case ID.*

***Extensions:***

- ***Alternative Flows***
  *Document other successful usage scenarios that can take place within this use case. State the alternative flow, and describe any differences in the sequence of steps that take place. Number each alternative flow in the form "X.Y", where "X" is the use case ID and Y is a sequence number for the alternative flow. For example, "5.3" would indicate the third alternative flow for use case number 5. Indicate where each alternative flow would branch off from the normal flow, and if pertinent, where it would rejoin the normal flow.*

- ***Exceptions***
  *Describe any anticipated error conditions that could occur during execution of the use case and how the system is to respond to those conditions. Number each alternative flow in the form "X.Y.EZ", where "X" is the use case ID, Y indicates the normal (0) or alternative (>0) flow during which this exception could take place, "E" indicates an exception, and "Z" is a sequence number for the exceptions. For example "5.0.E2" would indicate the second exception for the normal flow for use case number 5. Indicate where in the normal (or an alternative) flow each exception could occur.*

***Priority***
*Indicate the relative priority of implementing the functionality required to allow this use case to be executed. Use the same priority scheme as that used for the functional requirements.*

***Frequency of Use***
*Estimate the number of times this use case will be performed per some appropriate unit of time. This gives an early indicator of throughput, concurrent usage loads, and transaction capacity.*

***Business Rules***
*List any business rules that influence this use case. Don't include the business rule text here, just its identifier so the reader can find it in another repository when needed.*

***Associated Information***
*Identify any additional requirements, such as quality attributes, for the use case that may need to be addressed during design or implementation. Also list any associated functional requirements that aren't a direct part of the use case flows but which a developer needs to know about. Describe what should happen if the use case execution fails for some unanticipated or systemic reason (e.g., loss of network connectivity, timeout). If the use case results in a durable state change in a database or the outside world, state whether the change is rolled back, completed correctly, partially completed with a known state, or left in an undetermined state as a result of the exception.*

***Assumptions***
*List any assumptions that were made regarding this use case or how it might execute.*

# **Use Case List**

The catalog of use cases begins below, grouped by area. Each area is an unnumbered H2 sub-heading and each use case an H3 carrying an area-prefixed ID (`UC-<AREA>-<slug>`). The catalog spans both the foundation and performance-tracking areas — Rubric, Course Section, Team, Student, Instructor, Account, Weekly Activity Report, Peer Evaluation, and Notifications — and the requirements-authoring areas that follow them (Templates and Provisioning, Glossary, Requirement Documents, Requirement Artifacts, Artifact Links and Tracing, Validation, Collaboration, Review and Submission, Export, AI Configuration, and AI Assistants).

The note below is **not** the catalog. It records scope context only: a few Project Pulse capabilities not yet specified as use cases, and work that is **deferred or on hold**. Anything that has been specified appears as a `UC-<AREA>-<slug>` below — not in this note.

**Existing Project Pulse capabilities** (used but not yet specified as use cases):
- The course admin creates a course (course sections are created in the Course Section area below)
- The course admin transfers teams or students between course sections
- The course admin selects built-in templates for a team (hardcoded for the MVP; document creation is specified as UC-TPL-provision-documents)

**Deferred or on hold** (not yet specified as use cases):
- Instructor Dashboard, Feedback, and Grading:
  - View course and team dashboard
  - Open a team requirement document
  - Provide inline feedback and comments
  - Grade a document using a rubric
- Template Management (on hold):
  - Create a custom template
  - Customize a requirement template — document section structure / headings / ordering, required vs. optional vs. conditional document sections, per-template validation rules, document-section-level AI prompts, and per-document-section rubrics

## **Rubric**

### **UC-RUB-create-rubric: The course admin creates a rubric**

**UC ID and Name:** UC-RUB-create-rubric: Create a rubric
**Created By:**
**Date Created:**
**Primary Actor:** course admin
**Secondary Actors:**
**Trigger:** The course admin indicates to create a new rubric.
**Description:** The course admin wants to create a new rubric, so that the students can use it for assessing peer performance effectively.

**Preconditions:**
- PRE-1. The course admin is logged into the system.

**Postconditions:**
- POST-1. The new rubric is stored in the system.

**Main Success Scenario:**
1. The course admin indicates to create a new rubric.
2. The system asks the course admin to enter the details of this new rubric according to the "Details" defined in the Associated Information of this use case.
3. The course admin enters the details of this new rubric and confirms that she has finished.
4. The system validates the course admin's inputs according to the "Details" defined in the Associated Information of this use case.
5. The system displays the details of the new rubric and asks the course admin to confirm the creation.
6. The course admin either confirms the creation (continues the normal flow) or chooses to modify the details (return to step 3).
7. The system saves the new rubric and informs the course admin that this rubric has been created.
8. Use case ends.

**Extensions:**
- **4a. Input validation rule violation:**
  - 4a1. The system alerts the course admin that an input validation rule is violated and displays the nature and location of the error.
  - 4a2. The course admin corrects the mistake and returns to step 4 of the normal flow.

**Priority:** High
**Frequency of Use:** 1 user, 1 usage per year.
**Business Rules:** BR-rubric-admin-only

**Associated Information:**
- Details:  Rubric name (must be unique): E.g., Peer Eval Rubric v1 Several criteria: each criterion has a name, a description, and a max score (must be positive and can be a decimal number). For example: Criterion 1: Criterion: Quality of work Description: How do you rate the quality of this teammate's work? (1-10)  Max score: 10 Criterion 2: Criterion: Productivity Description: How productive is this teammate? (1-10)  Max score: 10 Criterion 3: Criterion: Initiative Description: How proactive is this teammate? (1-10)  Max score: 10 Criterion 4: Criterion: Courtesy Description: Does this teammate treat others with respect? (1-10)  Max score: 10 Criterion 5: Criterion: Open-mindedness Description: How well does this teammate handle criticism of their work? (1-10)  Max score: 10 Criterion 6: Criterion: Engagement in meetings Description: How is this teammate's performance during meetings? (1-10) Max score: 10 The course admin shall be able to cancel the use case at any time prior to submitting it.

**Assumptions:**
**Open Issues:**

### **UC-RUB-find-rubrics: The course admin finds rubrics**

**UC ID and Name:** UC-RUB-find-rubrics: Find rubrics
**Created By:**
**Date Created:**
**Primary Actor:** course admin
**Secondary Actors:**
**Trigger:** The course admin indicates to find rubrics.
**Description:** The course admin wants to find the rubrics defined in her course so that she can review, edit, delete, or assign one.

**Preconditions:**
- PRE-1. The course admin is logged into the system.

**Postconditions:**
- POST-1. A list of matching rubrics in the course admin's course is returned and displayed. It is possible that the list is empty.

**Main Success Scenario:**
1. The course admin indicates to find rubrics.
2. The system asks the course admin to enter search values according to the "Search criteria" defined in the Associated Information of this use case.
3. The course admin enters one or more search values and confirms that she has finished entering.
4. The system finds all rubrics in the course admin's course that match the provided search criteria.
5. The system displays the matching rubrics according to the "Search results display strategy" and the "Sort criteria" defined in the Associated Information of this use case.
6. Use case ends.

**Extensions:**
- **4a. No matching rubrics are found:**
  - 4a1. The system alerts the course admin that no matching rubrics are found.
  - 4a2. The course admin either chooses to UC-RUB-create-rubric: Create a rubric, or terminates the use case, or returns to step 2 of the normal flow.

**Priority:** High
**Frequency of Use:** Occasional; mostly at course setup and around evaluation milestones.
**Business Rules:** BR-role-based-access — rubrics are scoped to the course admin's course.

**Associated Information:**

Search criteria:

| Search property name | Data type | Validation rule | Security/access concerns | Reference to glossary |
| ---- | ---- | ---- | ---- | ---- |
| rubric name | String | Optional | Course-scoped to the course admin's course |  |

Search results display strategy (specify which properties to display for each matching rubric): rubric name, criteria

Sort criteria: rubric name in ascending order

**Related Use Cases:** UC-RUB-create-rubric: Create a rubric.
**Assumptions:**
**Open Issues:**

### **UC-RUB-view-rubric: The course admin views a rubric**

**UC ID and Name:** UC-RUB-view-rubric: View a rubric
**Created By:**
**Date Created:**
**Primary Actor:** course admin
**Secondary Actors:**
**Trigger:** The course admin indicates to view the details of a rubric.
**Description:** The course admin wants to view the details of a rubric, including its criteria, so that she can decide what to do next.

**Preconditions:**
- PRE-1. The course admin is logged into the system.
- PRE-2. The rubric belongs to the course admin's course.

**Postconditions:**
- POST-1. The details of the specified rubric are displayed to the course admin.

**Main Success Scenario:**
1. The course admin finds a list of rubrics through UC-RUB-find-rubrics: Find rubrics.
2. The course admin chooses to view the details of one specific rubric.
3. The system retrieves and displays the details of this rubric according to the "Details" defined in the Associated Information of this use case.
4. Use case ends.

**Extensions:**
**Priority:** High
**Frequency of Use:** Occasional.
**Business Rules:** BR-role-based-access — a course admin may view only rubrics in her own course.

**Associated Information:**

Details:

| Property name | Data type | Editability | Security/access concerns | Reference to glossary |
| ---- | ---- | ---- | ---- | ---- |
| rubric name | String |  |  |  |
| criteria (each: criterion name, description, max score) |  |  |  |  |

**Related Use Cases:** UC-RUB-find-rubrics: Find rubrics; UC-RUB-edit-rubric: Edit a rubric.
**Assumptions:**
**Open Issues:**

### **UC-RUB-edit-rubric: The course admin edits a rubric**

**UC ID and Name:** UC-RUB-edit-rubric: Edit a rubric
**Created By:**
**Date Created:**
**Primary Actor:** course admin
**Secondary Actors:**
**Trigger:** The course admin indicates to edit a rubric.
**Description:** The course admin wants to edit a rubric (for example, rename it) so that it stays accurate for peer assessment.

**Preconditions:**
- PRE-1. The course admin is logged into the system.
- PRE-2. The rubric belongs to the course admin's course.

**Postconditions:**
- POST-1. The updated rubric is stored in the system.

**Main Success Scenario:**
1. The course admin selects a rubric to edit (found through UC-RUB-find-rubrics: Find rubrics).
2. The system displays the current details of the rubric for editing according to the "Details" defined in the Associated Information of this use case.
3. The course admin changes the details and confirms that she has finished.
4. The system validates the course admin's inputs.
5. The system saves the updated rubric and informs the course admin that the rubric has been updated.
6. Use case ends.

**Extensions:**
- **4a. Input validation rule violation:**
  - 4a1. The system alerts the course admin that an input validation rule is violated and displays the nature and location of the error.
  - 4a2. The course admin corrects the mistake and returns to step 4 of the normal flow.

**Priority:** Medium
**Frequency of Use:** Rare; rubrics are stable once defined.
**Business Rules:** BR-rubric-admin-only, BR-role-based-access — only a course admin may edit a rubric in her own course. To change a rubric's criteria membership, see UC-RUB-add-criterion and UC-RUB-remove-criterion.

**Associated Information:**

Details:

| Property name | Data type | Editability | Security/access concerns | Reference to glossary |
| ---- | ---- | ---- | ---- | ---- |
| rubric name | String | Editable; must be unique |  |  |

**Related Use Cases:** UC-RUB-find-rubrics: Find rubrics; UC-RUB-add-criterion: Add a criterion to a rubric; UC-RUB-remove-criterion: Remove a criterion from a rubric.
**Assumptions:**
**Open Issues:**

### **UC-RUB-delete-rubric: The course admin deletes a rubric**

**UC ID and Name:** UC-RUB-delete-rubric: Delete a rubric
**Created By:**
**Date Created:**
**Primary Actor:** course admin
**Secondary Actors:**
**Trigger:** The course admin indicates to delete a rubric.
**Description:** The course admin wants to delete a rubric that is no longer needed.

**Preconditions:**
- PRE-1. The course admin is logged into the system.
- PRE-2. The rubric belongs to the course admin's course.

**Postconditions:**
- POST-1. The rubric is removed from the system.

**Main Success Scenario:**
1. The course admin selects a rubric to delete (found through UC-RUB-find-rubrics: Find rubrics).
2. The system asks the course admin to confirm the deletion.
3. The course admin confirms the deletion.
4. The system deletes the rubric and informs the course admin that the rubric has been deleted.
5. Use case ends.

**Extensions:**
- **3a. The course admin cancels the deletion:**
  - 3a1. The system keeps the rubric and the use case ends.

**Priority:** Medium
**Frequency of Use:** Rare.
**Business Rules:** BR-rubric-admin-only, BR-role-based-access — only a course admin may delete a rubric in her own course.

**Associated Information:**

**Related Use Cases:** UC-RUB-find-rubrics: Find rubrics.
**Assumptions:**
**Open Issues:**

### **UC-RUB-add-criterion: The course admin adds a criterion to a rubric**

**UC ID and Name:** UC-RUB-add-criterion: Add a criterion to a rubric
**Created By:**
**Date Created:**
**Primary Actor:** course admin
**Secondary Actors:**
**Trigger:** The course admin indicates to add a criterion to a rubric.
**Description:** The course admin wants to add an existing criterion to a rubric so that the rubric assesses that dimension of peer performance.

**Preconditions:**
- PRE-1. The course admin is logged into the system.
- PRE-2. Both the rubric and the criterion belong to the course admin's course.

**Postconditions:**
- POST-1. The criterion is part of the rubric's criteria.

**Main Success Scenario:**
1. The course admin selects a rubric (found through UC-RUB-find-rubrics: Find rubrics).
2. The course admin selects a criterion to add (found through UC-RUB-find-criteria: Find criteria).
3. The system adds the criterion to the rubric and confirms that the criterion has been added.
4. Use case ends.

**Extensions:**
- **3a. The criterion is already part of the rubric:**
  - 3a1. The system leaves the rubric unchanged and informs the course admin; the use case ends.

**Priority:** Medium
**Frequency of Use:** At rubric setup and occasional revision.
**Business Rules:** BR-rubric-admin-only, BR-role-based-access — the rubric and criterion must be in the course admin's own course.

**Associated Information:**

**Related Use Cases:** UC-RUB-remove-criterion: Remove a criterion from a rubric; UC-RUB-find-criteria: Find criteria; UC-RUB-create-criterion: Create a criterion.
**Assumptions:**
**Open Issues:**

### **UC-RUB-remove-criterion: The course admin removes a criterion from a rubric**

**UC ID and Name:** UC-RUB-remove-criterion: Remove a criterion from a rubric
**Created By:**
**Date Created:**
**Primary Actor:** course admin
**Secondary Actors:**
**Trigger:** The course admin indicates to remove a criterion from a rubric.
**Description:** The course admin wants to remove a criterion from a rubric so that the rubric no longer assesses that dimension.

**Preconditions:**
- PRE-1. The course admin is logged into the system.
- PRE-2. The rubric belongs to the course admin's course and currently includes the criterion.

**Postconditions:**
- POST-1. The criterion is no longer part of the rubric's criteria. The criterion itself continues to exist in the course.

**Main Success Scenario:**
1. The course admin selects a rubric (found through UC-RUB-find-rubrics: Find rubrics).
2. The course admin selects one of the rubric's criteria to remove.
3. The system removes the criterion from the rubric and confirms that the criterion has been removed.
4. Use case ends.

**Extensions:**
**Priority:** Medium
**Frequency of Use:** At rubric setup and occasional revision.
**Business Rules:** BR-rubric-admin-only, BR-role-based-access — only a course admin may modify a rubric in her own course.

**Associated Information:**

**Related Use Cases:** UC-RUB-add-criterion: Add a criterion to a rubric.
**Assumptions:**
**Open Issues:**

### **UC-RUB-assign-rubric: The course admin assigns a rubric to a course section**

**UC ID and Name:** UC-RUB-assign-rubric: Assign a rubric to a course section
**Created By:**
**Date Created:**
**Primary Actor:** course admin
**Secondary Actors:**
**Trigger:** The course admin indicates to assign a rubric to a course section.
**Description:** The course admin wants to set the rubric a course section uses so that the section's students evaluate their peers with that rubric.

**Preconditions:**
- PRE-1. The course admin is logged into the system.
- PRE-2. Both the course section and the rubric belong to the course admin's course.

**Postconditions:**
- POST-1. The course section's rubric is set to the chosen rubric; peer evaluations in that course section use it.

**Main Success Scenario:**
1. The course admin selects a course section (found through UC-SEC-find-sections: Find course sections).
2. The course admin selects a rubric to assign (found through UC-RUB-find-rubrics: Find rubrics).
3. The system assigns the rubric to the course section and confirms that the rubric has been assigned.
4. Use case ends.

**Extensions:**
**Priority:** High
**Frequency of Use:** Once per course section at setup; rarely changed.
**Business Rules:** BR-section-admin-only, BR-role-based-access — the course section and rubric must be in the course admin's own course.

**Associated Information:**
- A course section uses one rubric at a time; assigning a new rubric replaces the previous assignment. The currently assigned rubric is shown when viewing the course section (UC-SEC-view-section).

**Related Use Cases:** UC-SEC-find-sections: Find course sections; UC-SEC-view-section: View a course section; UC-RUB-find-rubrics: Find rubrics.
**Assumptions:**
**Open Issues:**

### **UC-RUB-find-criteria: The course admin finds criteria**

**UC ID and Name:** UC-RUB-find-criteria: Find criteria
**Created By:**
**Date Created:**
**Primary Actor:** course admin
**Secondary Actors:**
**Trigger:** The course admin indicates to find criteria.
**Description:** The course admin wants to find the peer evaluation criteria defined in her course so that she can review, edit, delete, or add one to a rubric.

**Preconditions:**
- PRE-1. The course admin is logged into the system.

**Postconditions:**
- POST-1. A list of matching criteria in the course admin's course is returned and displayed. It is possible that the list is empty.

**Main Success Scenario:**
1. The course admin indicates to find criteria.
2. The system asks the course admin to enter search values according to the "Search criteria" defined in the Associated Information of this use case.
3. The course admin enters one or more search values and confirms that she has finished entering.
4. The system finds all criteria in the course admin's course that match the provided search criteria.
5. The system displays the matching criteria according to the "Search results display strategy" and the "Sort criteria" defined in the Associated Information of this use case.
6. Use case ends.

**Extensions:**
- **4a. No matching criteria are found:**
  - 4a1. The system alerts the course admin that no matching criteria are found.
  - 4a2. The course admin either chooses to UC-RUB-create-criterion: Create a criterion, or terminates the use case, or returns to step 2 of the normal flow.

**Priority:** High
**Frequency of Use:** Occasional; mostly at course setup and rubric revision.
**Business Rules:** BR-role-based-access — criteria are scoped to the course admin's course.

**Associated Information:**

Search criteria:

| Search property name | Data type | Validation rule | Security/access concerns | Reference to glossary |
| ---- | ---- | ---- | ---- | ---- |
| criterion name | String | Optional | Course-scoped to the course admin's course |  |

Search results display strategy (specify which properties to display for each matching criterion): criterion name, description, max score

Sort criteria: criterion name in ascending order

**Related Use Cases:** UC-RUB-create-criterion: Create a criterion.
**Assumptions:**
**Open Issues:**

### **UC-RUB-view-criterion: The course admin views a criterion**

**UC ID and Name:** UC-RUB-view-criterion: View a criterion
**Created By:**
**Date Created:**
**Primary Actor:** course admin
**Secondary Actors:**
**Trigger:** The course admin indicates to view the details of a criterion.
**Description:** The course admin wants to view the details of a peer evaluation criterion so that she can decide what to do next.

**Preconditions:**
- PRE-1. The course admin is logged into the system.
- PRE-2. The criterion belongs to the course admin's course.

**Postconditions:**
- POST-1. The details of the specified criterion are displayed to the course admin.

**Main Success Scenario:**
1. The course admin finds a list of criteria through UC-RUB-find-criteria: Find criteria.
2. The course admin chooses to view the details of one specific criterion.
3. The system retrieves and displays the details of this criterion according to the "Details" defined in the Associated Information of this use case.
4. Use case ends.

**Extensions:**
**Priority:** Medium
**Frequency of Use:** Occasional.
**Business Rules:** BR-role-based-access — a course admin may view only criteria in her own course.

**Associated Information:**

Details:

| Property name | Data type | Editability | Security/access concerns | Reference to glossary |
| ---- | ---- | ---- | ---- | ---- |
| criterion name | String |  |  |  |
| description | String |  |  |  |
| max score | Decimal |  |  |  |

**Related Use Cases:** UC-RUB-find-criteria: Find criteria; UC-RUB-edit-criterion: Edit a criterion.
**Assumptions:**
**Open Issues:**

### **UC-RUB-create-criterion: The course admin creates a criterion**

**UC ID and Name:** UC-RUB-create-criterion: Create a criterion
**Created By:**
**Date Created:**
**Primary Actor:** course admin
**Secondary Actors:**
**Trigger:** The course admin indicates to create a new criterion.
**Description:** The course admin wants to create a new peer evaluation criterion so that it can be added to one or more rubrics.

**Preconditions:**
- PRE-1. The course admin is logged into the system.

**Postconditions:**
- POST-1. The new criterion is stored in the course admin's course.

**Main Success Scenario:**
1. The course admin indicates to create a new criterion.
2. The system asks the course admin to enter the details of this new criterion according to the "Details" defined in the Associated Information of this use case.
3. The course admin enters the details and confirms that she has finished.
4. The system validates the course admin's inputs.
5. The system saves the new criterion and informs the course admin that the criterion has been created.
6. Use case ends.

**Extensions:**
- **4a. Input validation rule violation:**
  - 4a1. The system alerts the course admin that an input validation rule is violated and displays the nature and location of the error.
  - 4a2. The course admin corrects the mistake and returns to step 4 of the normal flow.

**Priority:** High
**Frequency of Use:** Occasional; mostly at course setup.
**Business Rules:** BR-rubric-admin-only, BR-role-based-access — criteria are created within the course admin's own course.

**Associated Information:**

Details:

| Property name | Data type | Validation rule | Security/access concerns | Reference to glossary |
| ---- | ---- | ---- | ---- | ---- |
| criterion name | String | Required |  |  |
| description | String | Required |  |  |
| max score | Decimal | Required; must be positive (may be a decimal) |  |  |

**Related Use Cases:** UC-RUB-add-criterion: Add a criterion to a rubric.
**Assumptions:**
**Open Issues:**

### **UC-RUB-edit-criterion: The course admin edits a criterion**

**UC ID and Name:** UC-RUB-edit-criterion: Edit a criterion
**Created By:**
**Date Created:**
**Primary Actor:** course admin
**Secondary Actors:**
**Trigger:** The course admin indicates to edit a criterion.
**Description:** The course admin wants to edit a peer evaluation criterion (its name, description, or max score) so that it stays accurate.

**Preconditions:**
- PRE-1. The course admin is logged into the system.
- PRE-2. The criterion belongs to the course admin's course.

**Postconditions:**
- POST-1. The updated criterion is stored in the system.

**Main Success Scenario:**
1. The course admin selects a criterion to edit (found through UC-RUB-find-criteria: Find criteria).
2. The system displays the current details of the criterion for editing.
3. The course admin changes the details and confirms that she has finished.
4. The system validates the course admin's inputs.
5. The system saves the updated criterion and informs the course admin that the criterion has been updated.
6. Use case ends.

**Extensions:**
- **4a. Input validation rule violation:**
  - 4a1. The system alerts the course admin that an input validation rule is violated and displays the nature and location of the error.
  - 4a2. The course admin corrects the mistake and returns to step 4 of the normal flow.

**Priority:** Medium
**Frequency of Use:** Rare.
**Business Rules:** BR-rubric-admin-only, BR-role-based-access — only a course admin may edit a criterion in her own course.

**Associated Information:**

Details:

| Property name | Data type | Editability | Security/access concerns | Reference to glossary |
| ---- | ---- | ---- | ---- | ---- |
| criterion name | String | Editable |  |  |
| description | String | Editable |  |  |
| max score | Decimal | Editable; must be positive |  |  |

**Related Use Cases:** UC-RUB-find-criteria: Find criteria.
**Assumptions:**
**Open Issues:**

### **UC-RUB-delete-criterion: The course admin deletes a criterion**

**UC ID and Name:** UC-RUB-delete-criterion: Delete a criterion
**Created By:**
**Date Created:**
**Primary Actor:** course admin
**Secondary Actors:**
**Trigger:** The course admin indicates to delete a criterion.
**Description:** The course admin wants to delete a peer evaluation criterion that is no longer needed.

**Preconditions:**
- PRE-1. The course admin is logged into the system.
- PRE-2. The criterion belongs to the course admin's course.

**Postconditions:**
- POST-1. The criterion is removed from the system.

**Main Success Scenario:**
1. The course admin selects a criterion to delete (found through UC-RUB-find-criteria: Find criteria).
2. The system asks the course admin to confirm the deletion.
3. The course admin confirms the deletion.
4. The system deletes the criterion and informs the course admin that the criterion has been deleted.
5. Use case ends.

**Extensions:**
- **3a. The course admin cancels the deletion:**
  - 3a1. The system keeps the criterion and the use case ends.

**Priority:** Medium
**Frequency of Use:** Rare.
**Business Rules:** BR-rubric-admin-only, BR-role-based-access — only a course admin may delete a criterion in her own course.

**Associated Information:**

**Related Use Cases:** UC-RUB-find-criteria: Find criteria; UC-RUB-remove-criterion: Remove a criterion from a rubric.
**Assumptions:**
**Open Issues:**

## **Course Section**

### **UC-SEC-find-sections: The course admin finds course sections**

**UC ID and Name:** UC-SEC-find-sections: Find course sections
**Created By:**
**Date Created:**
**Primary Actor:** course admin
**Secondary Actors:**
**Trigger:** The course admin indicates to find course sections.
**Description:** The course admin wants to find course sections which match specific criteria, so that she can decide what to do next.

**Preconditions:**
- PRE-1. The course admin is logged into the system.

**Postconditions:**
- POST-1. A list of matching course sections is returned and displayed to the course admin. It is possible that the list is empty.

**Main Success Scenario:**
1. The course admin indicates to find course sections.
2. The system asks the course admin to enter search values according to the "Search criteria" defined in the Associated Information of this use case.
3. The course admin enters one or more search values and confirms that she has finished entering.
4. The system finds all course sections that match the provided search criteria values.
5. The system displays the matching course sections according to the "Search results display strategy" and the "Sort criteria" defined in the Associated Information of this use case.
6. Use case ends.

**Extensions:**
- **4a. No matching course sections are found:**
  - 4a1. The system alerts the course admin that no matching course sections are found.
  - 4a2. The course admin either chooses to UC-SEC-create-section: Create a course section or chooses to terminate the use case or chooses to return to step 2 of the normal flow.

**Priority:** High
**Frequency of Use:** 1 user, average of 5 usages per week.
**Business Rules:**

**Associated Information:**

Search criteria (aka search fields, search attributes/properties, search details, searchable qualities):

| Search property name | Data type | Validation rule | Security/access concerns | Reference to glossary |
| ---- | ---- | ---- | ---- | ---- |
| course section name | String | Optional |  |  |

Search results display strategy (specify which properties to display for each matching course section): course section name, team names

Sort criteria: course section name in descending order, team names are in ascending order

**Related Use Cases:**
**Assumptions:**
**Open Issues:**

### **UC-SEC-view-section: The course admin views a course section**

**UC ID and Name:** UC-SEC-view-section: View a course section
**Created By:**
**Date Created:**
**Primary Actor:** course admin
**Secondary Actors:**
**Trigger:** The course admin indicates to view the details of a course section.
**Description:** The course admin wants to view the details of a course section, so that she can get a better idea of the course section.

**Preconditions:**
- PRE-1. The course admin is logged into the system.

**Postconditions:**
- POST-1. The details of the specified course section are displayed to the course admin.

**Main Success Scenario:**
1. The course admin indicates to view the details of a course section.
2. The course admin finds a list of course sections through UC-SEC-find-sections: Find course sections.
3. The course admin views the list and chooses to view the details of one specific course section.
4. The system retrieves and displays the details of this course section according to the "Details" defined in the Associated Information and the "Security/access concerns" defined in the Business Rules of this use case.
5. The course admin views the details of this course section.
6. Use case ends.

**Extensions:**
**Priority:** High
**Frequency of Use:** 1 user, average of 5 usages per week.
**Business Rules:**

**Associated Information:**

Details:

| Property name | Data type | Editability | Security/access concerns | Reference to glossary |
| ---- | ---- | ---- | ---- | ---- |
| course section name | String |  |  |  |
| startDate | String |  |  |  |
| endDate | String |  |  |  |
| Teams, team members, and instructors |  |  |  |  |
| instructors not assigned to a team |  |  |  |  |
| students not assigned to a team |  |  |  |  |
| Rubric used |  |  |  |  |

**Related Use Cases:**
**Assumptions:**
**Open Issues:**

### **UC-SEC-create-section: The course admin creates a course section**

**UC ID and Name:** UC-SEC-create-section: Create a course section
**Created By:**
**Date Created:**
**Primary Actor:** course admin
**Secondary Actors:**
**Trigger:** The course admin indicates to create a new course section.
**Description:** The course admin wants to create a new course section, so that she can invite students to join the course section.

**Preconditions:**
- PRE-1. The course admin is logged into the system.

**Postconditions:**
- POST-1. The new course section is stored in the system.

**Main Success Scenario:**
1. The course admin indicates to create a new course section.
2. The system asks the course admin to enter the details of this new course section according to the "Details" defined in the Associated Information of this use case.
3. The course admin enters the details of this new course section and confirms that she has finished.
4. The system asks the course admin to choose a rubric for the peer evaluation.
5. The course admin selects an existing rubric.
6. The system displays the criteria of the rubric.
7. The course admin confirms the usage of this rubric.
8. The system validates the course admin's inputs according to the "Details" defined in the Associated Information of this use case.
9. The system validates that the creation of the new course section will not duplicate any existing course section according to the "Duplication detection rules" defined in the Associated Information of this use case.
10. The system displays the details of the new course section and asks the course admin to confirm the creation.
11. The course admin either confirms the creation (continues the normal flow) or chooses to modify the details (return to step 3).
12. The system saves the new course section and informs the course admin that this course section has been created.
13. Use case ends.

**Extensions:**
- **5a. Rubric does not exist or the course admin wants to create a new rubric:**
  - 5a1. The course admin chooses to UC-RUB-create-rubric: Create a rubric.
  - 5a2. Returns to step 6 of the normal flow.
- **7a. The course admin indicates to edit some criteria in the rubric:**
  - 7a1. The course admin edits the name, description, and the max score of a criterion. See the Associated Information for more information.
  - 7a2. The system saves the changes.
  - 7a3. Returns to step 6 of the normal flow.
- **8a. Input validation rule violation:**
  - 8a1. The system alerts the course admin that an input validation rule is violated and displays the nature and location of the error.
  - 8a2. The course admin corrects the mistake and returns to step 8 of the normal flow.
- **9a. The system finds possible duplicates from the existing course sections:**
  - 9a1. The system alerts the course admin that the course section she is trying to create already exists in the system.
  - 9a2. The course admin either chooses to correct the mistake and return to step 8 of the normal flow or chooses to terminate the use case.

**Priority:** High
**Frequency of Use:** 1 user, 1 usage per year.
**Business Rules:** BR-section-admin-only

**Associated Information:**
- Details: course section name: E.g., Section 2023-2024 Start and end date of the course section: E.g., 08/21/2023 and 05/01/2024 Editing a rubric: When the course admin edits an existing rubric, behind the scenes, the system shall first duplicate the existing rubric and then let the course admin edit it. In other words, a new rubric is created. Duplication detection rules: course section name is used as the unique identifier for a course section. The course admin shall be able to cancel the use case at any time prior to submitting it.

**Assumptions:**
**Open Issues:**

### **UC-SEC-edit-section: The course admin edits a course section**

**UC ID and Name:** UC-SEC-edit-section: Edit a course section
**Created By:**
**Date Created:**
**Primary Actor:** course admin
**Secondary Actors:**
**Trigger:** The course admin indicates to change the details of an existing course section.
**Description:** The course admin wants to change the details of an existing course section, so that the course section information is correct and up-to-date.

**Preconditions:**
- PRE-1. The course admin is logged into the system.

**Postconditions:**
- POST-1. Changes made to the course section are stored in the system.

**Main Success Scenario:**
1. The course admin indicates to change the details of an existing course section.
2. The course admin views the details of this course section through UC-SEC-view-section: View a course section.
3. The course admin chooses to change the details of this course section.
4. The system asks the course admin to make changes to this course section where allowed according to the "Details" defined in the Associated Information and the "Security/access concerns" defined in the Business Rules of this use case.
5. The course admin makes changes to this course section until she confirms that she has finished changing.
6. The system validates the course admin's changes and alerts warning messages according to the "Details" defined in the Associated Information of this use case.
7. The course admin acknowledges the warnings and chooses to continue.
8. The system displays the updated details of this course section and alerts the course admin to confirm the change.
9. The course admin either confirms the change (continues the normal flow) or chooses to continue to change the details (return to step 5).
10. The system saves the changes, carries out the effect of change according to the "Details" defined in the Associated Information of this use case, and informs the course admin that this course section has been changed.
11. Use case ends.

**Extensions:**
- **6a. Input validation rule violation:**
  - 6a1. The system alerts the course admin that an input validation rule is violated and displays the nature and location of the error.
  - 6a2. The course admin corrects the mistake and returns to step 6 of the normal flow.

**Priority:** High
**Frequency of Use:** 1 user, average of 1 usage per year.
**Business Rules:** BR-section-admin-only

**Associated Information:**

Details:

| Property name | Data type | Editability | Validation rule | Effect of change | Warning | Reference to glossary |
| ---- | ---- | ---- | ---- | ---- | ---- | ---- |
| course section name | String | Yes |  |  |  |  |
| Start and end date of the course section |  | Yes |  |  |  |  |
| Rubric used |  | Yes |  |  |  |  |

The course admin shall be able to cancel the use case at any time prior to submitting it.

**Related Use Cases:**
**Assumptions:**
**Open Issues:**

### **UC-SEC-setup-active-weeks: The course admin sets up active weeks for a course section**

**UC ID and Name:** UC-SEC-setup-active-weeks: Set up active weeks for a course section
**Created By:**
**Date Created:**
**Primary Actor:** course admin
**Secondary Actors:**
**Trigger:** The course admin indicates to set up active weeks for a course section.
**Description:** The course admin wants to set up weeks for a course section, so that the senior design students know in which weeks they need to submit WARs and peer evaluations.

**Preconditions:**
- PRE-1. The course admin is logged into the system.
- PRE-2. At least one course section is created.

**Postconditions:**
- POST-1. The active weeks for a course section are stored in the system.

**Main Success Scenario:**
1. The course admin indicates to set up weeks for a course section.
2. The system displays all the weeks of this course section according to the start and end date of the course section.
3. The course admin specifies the weeks during which the students do not need to submit WARs and peer evaluations, and confirms that she has finished.
4. The system displays the active weeks of the course section and asks the course admin to confirm the setup.
5. The course admin either confirms the setup (continues the normal flow) or chooses to modify the details (return to step 3).
6. The system saves the active weeks for this course section and informs the course admin that this setup has been done.
7. Use case ends.

**Extensions:**
**Priority:** High
**Frequency of Use:** 1 user, 1 usage per year.
**Business Rules:** BR-section-admin-only, BR-active-weeks

**Associated Information:**
- The course admin shall be able to cancel the use case at any time prior to submitting it.

**Assumptions:**
**Open Issues:**

## **Team**

### **UC-TEA-find-teams: The course admin/instructor finds teams**

**UC ID and Name:** UC-TEA-find-teams: Find teams
**Created By:**
**Date Created:**
**Primary Actor:** course admin, instructor
**Secondary Actors:**
**Trigger:** The user indicates to find teams.
**Description:** The user wants to find teams which match specific criteria, so that she can decide what to do next.

**Preconditions:**
- PRE-1. The user is logged into the system.

**Postconditions:**
- POST-1. A list of matching teams is returned and displayed to the user. It is possible that the list is empty.

**Main Success Scenario:**
1. The user indicates to find teams.
2. The system asks the user to enter search values according to the "Search criteria" defined in the Associated Information of this use case.
3. The user enters one or more search values and confirms that she has finished entering.
4. The system finds all teams that match the provided search criteria values.
5. The system displays the matching teams according to the "Search results display strategy" and the "Sort criteria" defined in the Associated Information of this use case.
6. Use case ends.

**Extensions:**
- **4a. No matching teams are found:**
  - 4a1. The system alerts the user that no matching teams are found.
  - 4a2. The user either chooses to UC-TEA-create-team: Create a team or chooses to terminate the use case or chooses to return to step 2 of the normal flow.

**Priority:** High
**Frequency of Use:** 2 users, average of 2 usages per week.
**Business Rules:**

**Associated Information:**

Search criteria (aka search fields, search attributes/properties, search details, searchable qualities):

| Search property name | Data type | Validation rule | Default value | Reference to glossary |
| ---- | ---- | ---- | ---- | ---- |
| course section ID |  |  |  |  |
| course section name | String | Optional |  |  |
| Team name | String | Optional |  |  |
| instructor |  | Optional |  |  |

Search results display strategy (specify which properties to display for each matching team): Team name, Team description, Team website URL, Team members, instructors

Sort criteria: First, section name in descending order. Then, team name in ascending order.

**Related Use Cases:**
**Assumptions:**
**Open Issues:**

### **UC-TEA-view-team: The course admin/instructor views a team**

**UC ID and Name:** UC-TEA-view-team: View a team
**Created By:**
**Date Created:**
**Primary Actor:** course admin, instructor
**Secondary Actors:**
**Trigger:** The user indicates to view the details of a team.
**Description:** The user wants to view the details of a team, so that she can get a better idea of the team.

**Preconditions:**
- PRE-1. The user is logged into the system.

**Postconditions:**
- POST-1. The details of the specified team are displayed to the user.

**Main Success Scenario:**
1. The user indicates to view the details of a team.
2. The user finds a list of teams through UC-TEA-find-teams: Find teams.
3. The user views the list and chooses to view the details of one specific team.
4. The system retrieves and displays the details of this team according to the "Details" defined in the Associated Information and the "Security/access concerns" defined in the Business Rules of this use case.
5. The user views the details of this team.
6. Use case ends.

**Extensions:**
**Priority:** High
**Frequency of Use:** 2 users, average of 2 usages per week.
**Business Rules:**

**Associated Information:**

Details:

| Property name | Data type | Editability | Security/access concerns | Reference to glossary |
| ---- | ---- | ---- | ---- | ---- |
| Team name |  |  |  |  |
| Team description |  |  |  |  |
| Team website URL |  |  |  |  |
| Team members |  |  |  |  |
| instructors |  |  |  |  |

**Related Use Cases:**
**Assumptions:**
**Open Issues:**

### **UC-TEA-create-team: The course admin creates a team**

**UC ID and Name:** UC-TEA-create-team: Create a team
**Created By:**
**Date Created:**
**Primary Actor:** course admin
**Secondary Actors:**
**Trigger:** The course admin indicates to create a new team.
**Description:** The course admin wants to create a new team, so that students can be assigned to it.

**Preconditions:**
- PRE-1. The course admin is logged into the system.

**Postconditions:**
- POST-1. The new team is stored in the system.

**Main Success Scenario:**
1. The course admin indicates to create a new team for a course section.
2. The system asks the course admin to enter the details of this new team according to the "Details" defined in the Associated Information of this use case.
3. The course admin enters the details of this new team and confirms that she has finished.
4. The system validates the course admin's inputs according to the "Details" defined in the Associated Information of this use case.
5. The system validates that the creation of the new team will not duplicate any existing team according to the "Duplication detection rules" defined in the Associated Information of this use case.
6. The system displays the details of the new team and asks the course admin to confirm the creation.
7. The course admin either confirms the creation (continues the normal flow) or chooses to modify the details (return to step 3).
8. The system saves the new team and informs the course admin that this team has been created.
9. Use case ends.

**Extensions:**
- **4a. Input validation rule violation:**
  - 4a1. The system alerts the course admin that an input validation rule is violated and displays the nature and location of the error.
  - 4a2. The course admin corrects the mistake and returns to step 4 of the normal flow.
- **5a. The system finds possible duplicates from the existing teams:**
  - 5a1. The system alerts the course admin that the team she is trying to create already exists in the system.
  - 5a2. The course admin either chooses to correct the mistake and return to step 4 of the normal flow or chooses to terminate the use case.

**Priority:** High
**Frequency of Use:** 1 user, 5-10 usages per year.
**Business Rules:** BR-team-admin-only

**Associated Information:**
- Details: Senior design team name: E.g., Peer Evaluation Tool team Team description Team website URL Duplication detection rules: Team name must be unique The course admin shall be able to cancel the use case at any time prior to submitting it.

**Assumptions:**
**Open Issues:**

### **UC-TEA-edit-team: The course admin edits a team**

**UC ID and Name:** UC-TEA-edit-team: Edit a team
**Created By:**
**Date Created:**
**Primary Actor:** course admin
**Secondary Actors:**
**Trigger:** The course admin indicates to change the details of an existing team.
**Description:** The course admin wants to change the name of an existing team.

**Preconditions:**
- PRE-1. The course admin is logged into the system.

**Postconditions:**
- POST-1. Changes made to the team are stored in the system.

**Main Success Scenario:**
1. The course admin indicates to change the details of an existing team.
2. The course admin views the details of this team through UC-TEA-view-team: View a team.
3. The course admin chooses to change the details of this team.
4. The system asks the course admin to make changes to this team where allowed according to the "Details" defined in the Associated Information and the "Security/access concerns" defined in the Business Rules of this use case.
5. The course admin makes changes to this team until she confirms that she has finished changing.
6. The system validates the course admin's changes and alerts warning messages according to the "Details" defined in the Associated Information of this use case.
7. The course admin acknowledges the warnings and chooses to continue.
8. The system displays the updated details of this team and alerts the course admin to confirm the change.
9. The course admin either confirms the change (continues the normal flow) or chooses to continue to change the details (return to step 5).
10. The system saves the changes, carries out the effect of change according to the "Details" defined in the Associated Information of this use case, and informs the course admin that this team has been changed.
11. Use case ends.

**Extensions:**
- **6a. Team name conflict:**
  - 6a1. The system alerts the course admin that the team name has been used.
  - 6a2. The course admin corrects the mistake and returns to step 6 of the normal flow.

**Priority:** High
**Frequency of Use:** 1 user, average of 6 usages per year.
**Business Rules:** BR-team-admin-only

**Associated Information:**

Details:

| Property name | Data type | Editability | Validation rule | Effect of change | Warning | Reference to glossary |
| ---- | ---- | ---- | ---- | ---- | ---- | ---- |
| Team name | String | Yes |  |  |  |  |
| Team description |  | Yes |  |  |  |  |
| Team website URL |  | Yes |  |  |  |  |

No two teams can have the same name. The team name must be unique. The course admin shall be able to cancel the use case at any time prior to submitting it.

**Related Use Cases:**
**Assumptions:**
**Open Issues:**

### **UC-TEA-assign-students: The course admin assigns students to teams**

**UC ID and Name:** UC-TEA-assign-students: Assign students to teams
**Created By:**
**Date Created:**
**Primary Actor:** course admin
**Secondary Actors:** student
**Trigger:** The course admin indicates to assign students to teams.
**Description:** The course admin wants to assign students to teams, so that students can start to submit WARs and evaluate teammates every week.

**Preconditions:**
- PRE-1. Teams are created.
- PRE-2. Students have set up their accounts.
- PRE-3. The course admin is logged into the system.

**Postconditions:**
- POST-1. Every student is associated with one team.

**Main Success Scenario:**
1. The course admin indicates to assign students to teams.
2. The system displays a list of teams and a list of students.
3. The course admin selects a team and assigns a group of students to it.
4. The course admin repeats this step until she confirms that she has finished assigning students to all the teams.
5. The system displays the team assignment information and asks the course admin to confirm the assignment.
6. The course admin confirms the assignment.
7. The system notifies relevant actors about the assignment according to the "Notification" defined in the Associated Information of this use case.
8. Use case ends.

**Extensions:**
- **4a. The course admin finds a wrong team assignment:**
  - 4a1. The course admin removes a student from a team, reassign her to a new team, and returns to step 4 of the normal flow.

**Priority:** High
**Frequency of Use:** 1 user, 1 usage per year.
**Business Rules:** BR-team-admin-only

**Associated Information:**
- Notification: The system notifies the students about their team assignment. The course admin shall be able to cancel the process at any time prior to submitting it.

**Related Use Cases:**
**Assumptions:**
**Open Issues:**

### **UC-TEA-remove-student: The course admin removes a student from a team**

**UC ID and Name:** UC-TEA-remove-student: Remove a student from a team
**Created By:**
**Date Created:**
**Primary Actor:** course admin
**Secondary Actors:** student
**Trigger:** The course admin indicates to remove a student from a team.
**Description:** The course admin wants to remove a student from a team, so that this student can be assigned to a new team.

**Preconditions:**
- PRE-1. Teams are created.
- PRE-2. Students have set up their accounts.
- PRE-3. The course admin is logged into the system.
- PRE-4. Students have been assigned to teams.

**Postconditions:**
- POST-1. The student is removed from a team.

**Main Success Scenario:**
1. The course admin indicates to remove a student from a team.
2. The course admin views the details of the team through UC-TEA-view-team: View a team.
3. The course admin removes a student from this team.
4. The system displays the new team assignments and asks the course admin to confirm the removal. The course admin confirms the removal. The system notifies relevant actors about the assignment according to the "Notification" defined in the Associated Information of this use case.
5. Use case ends.

**Extensions:**
- **5a. The course admin finds a wrong team member removal:**
  - 5a1. The course admin corrects the wrong removal and returns to step 4 of the normal flow.

**Priority:** Low
**Frequency of Use:** Rare. 1 user, 1 usage per year.
**Business Rules:** BR-team-admin-only

**Associated Information:**
- Notification: The system notifies the student about her team removal. The course admin shall be able to cancel the process at any time prior to submitting it.

**Related Use Cases:** The course admin may immediately assign the student to a new team.
**Assumptions:**
**Open Issues:**

### **UC-TEA-delete-team: The course admin deletes a team**

**UC ID and Name:** UC-TEA-delete-team: Delete a team
**Created By:**
**Date Created:**
**Primary Actor:** course admin
**Secondary Actors:** student, instructor
**Trigger:** The course admin indicates to delete an existing team.
**Description:** The course admin wants to delete an existing team.

**Preconditions:**
- PRE-1. The course admin is logged into the system.
- PRE-2. There exists at least one team.

**Postconditions:**
- POST-1. The team is deleted from the system according to the "Deletion strategy" defined in the Associated Information of this use case.

**Main Success Scenario:**
1. The course admin indicates to delete an existing team.
2. The course admin views the details of this team through UC-TEA-view-team: View a team.
3. The course admin chooses to delete this team.
4. The system alerts the course admin of the consequences of this deletion according to the "Data integrity and deletion rules" defined in the Associated Information of this use case, warns the course admin about the deletion, and asks the course admin to confirm.
5. The course admin confirms the deletion.
6. The system deletes the team according to the "Deletion strategy" defined in the Associated Information of this use case and alerts the course admin that this team has been deleted.
7. The system notifies relevant actors about the deletion of the team according to the "Notification" defined in the Associated Information of this use case.
8. Use case ends.

**Extensions:**
**Priority:** Low
**Frequency of Use:** Rare. 1 user, 1 usage per year.
**Business Rules:** BR-team-admin-only

**Associated Information:**
- Data integrity and deletion rules: If a team already has students or instructors in it, deleting a team will automatically remove students and instructors from this team first. If a team already has WARs and peer evaluations,  deleting a team will automatically delete the associated WARs and peer evaluations. Deletion strategy: Team deletion is a physical delete. In other words, this will permanently remove the team and the associated WARs and peer evaluations from the database (cannot be recovered). Notification: students and instructors of the deleted team shall be notified. The course admin shall be able to cancel the use case at any time prior to submitting it.

**Related Use Cases:** The course admin may then choose to UC-TEA-assign-students: Assign students to teams and UC-INS-assign-instructors: Assign instructors to teams.
**Assumptions:**
**Open Issues:**

## **Student**

### **UC-STU-invite-students: The course admin invites students to join a course section**

**UC ID and Name:** UC-STU-invite-students: Invite students to join a course section
**Created By:**
**Date Created:**
**Primary Actor:** course admin
**Secondary Actors:** student
**Trigger:** The course admin indicates to invite students to join a course section.
**Description:** The course admin wants to send invitation emails to students, so that they can join a course section.

**Preconditions:**
- PRE-1. The course admin is logged into the system.

**Postconditions:**
- POST-1. An invitation email is sent to each invited address that does not already have an account.
- POST-2. The course admin is told which addresses were skipped as already having an account, and which could not be emailed.

**Main Success Scenario:**
1. The course admin indicates to invite students to join a course section.
2. The system asks the course admin to provide students' emails.
3. See the Associated Information section for format.
4. The course admin provides student emails and confirms that she has finished.
5. The system validates the course admin's inputs according to the email format defined in the Associated Information of this use case.
6. The system displays the number of emails.
7. The course admin either confirms to send the invitation (continues the normal flow) or chooses to modify the emails (returns to step 4).
8. The system sends out an email to each email address, with the invitation message defined in the Associated Information of this use case.
9. Use case ends.

**Extensions:**
- **4a. Input validation rule violation:**
  - 4a1. The system alerts the course admin that an input validation rule is violated and displays the nature and location of the error.
  - 4a2. The course admin corrects the mistake and returns to step 4 of the normal flow.
- **8a. The system cannot email one or more of the addresses:**
  - 8a1. The system continues with the remaining addresses rather than abandoning the batch, so that a single undeliverable address does not cost the other students their invitation.
  - 8a2. The system reports to the course admin which addresses it could not email, so that she can invite those again.
  - 8a3. Use case ends.
- **8b. One or more of the addresses already has an account:**
  - 8b1. The system creates no invitation for that address and sends it no email, since a registration link cannot be used by someone who has already registered.
  - 8b2. The system reports those addresses to the course admin alongside the ones it invited, so that re-inviting a whole roster reports where the course section stands.
  - 8b3. Use case ends.

**Priority:** High
**Frequency of Use:** 1 user, 1 usage per year.
**Business Rules:** BR-invitations-admin-only

**Associated Information:**
- Email format: emails are separated by semicolons, and the system ignores the spaces around them, any empty entry (such as one left by a trailing semicolon), and any address given twice. Each entry is a single email address of the form name@domain. E.g., Good: john.doe@tcu.edu; f.smith@tcu.edu; tim.johnson@tcu.edu; lily.p.lee@tcu.edu Good: john.doe@tcu.edu;f.smith@tcu.edu Good: john.doe@tcu.edu; f.smith@tcu.edu; Bad: john.doe@tcu.edu f.smith@tcu.edu (no semicolon between them, so it reads as one malformed address) Bad: john.doe.tcu.edu (no @)
- Invitation message: the same for every invitation; the course admin does not edit it. Subject: *Invitation to join Project Pulse*. Body: *Welcome! You have been invited to join Project Pulse. Please click the link below to register: [Register Now, the registration link]*
- The invitation link shall be unique for each student. The course admin shall be able to cancel the use case at any time prior to submitting it.

**Assumptions:** AS-new-student-accounts (an address that already has an account is skipped rather than invited, per extension 8b), AS-one-section-per-student
**Open Issues:**

### **UC-STU-view-pending-invitations: The course admin views the students who have not registered yet**

**UC ID and Name:** UC-STU-view-pending-invitations: View the students who have not registered yet
**Created By:**
**Date Created:**
**Primary Actor:** course admin
**Secondary Actors:**
**Trigger:** The course admin indicates to view the outstanding student invitations of a course section.
**Description:** The course admin wants to see which invited students have not created an account yet, so that she can follow up with those students instead of re-inviting the whole course section.

**Preconditions:**
- PRE-1. The course admin is logged into the system.
- PRE-2. The course admin owns the course section (BR-invitations-admin-only).

**Postconditions:**
- POST-1. The course admin is shown the invited students who have not registered.
- POST-2. The course admin is shown how many such students there are.

**Main Success Scenario:**
1. The course admin indicates to view the outstanding student invitations of a course section.
2. The system displays every address invited to that course section as a student that has not registered an account.
3. The system displays how many such addresses there are.
4. Use case ends.

**Extensions:**
- **2a. Every invited student has registered:**
  - 2a1. The system informs the course admin that no student invitation is outstanding.
  - 2a2. Use case ends.

**Priority:** Medium
**Frequency of Use:** 1 user, a few usages per course section per semester.
**Business Rules:** BR-invitations-admin-only

**Associated Information:**
- The listing shows email addresses only. An invitation also carries the registration token that its email delivers, and that token is never included in a listing.
- Registering deletes the invitation that was used, so a student leaves this listing by signing up, and no invitation is created for an address that already has an account (UC-STU-invite-students, extension 8b), so re-inviting a whole course section adds nobody to this listing who has already joined.
- Instructor invitations (UC-INS-invite-instructors) are not shown here; this listing is about students joining a course section.

**Assumptions:** AS-one-section-per-student (an invitation is keyed by the invited address alone, which is unambiguous only because a student is invited to one course section)
**Open Issues:**

### **UC-STU-find-students: The course admin/instructor finds students**

**UC ID and Name:** UC-STU-find-students: Find students
**Created By:**
**Date Created:**
**Primary Actor:** course admin, instructor
**Secondary Actors:**
**Trigger:** The user indicates to find students.
**Description:** The user wants to find students which match specific criteria, so that she can decide what to do next.

**Preconditions:**
- PRE-1. The user is logged into the system.

**Postconditions:**
- POST-1. A list of matching students is returned and displayed to the user. It is possible that the list is empty.

**Main Success Scenario:**
1. The user indicates to find students.
2. The system asks the user to enter search values according to the "Search criteria" defined in the Associated Information of this use case.
3. The user enters one or more search values and confirms that she has finished entering.
4. The system finds all students that match the provided search criteria values.
5. The system displays the matching students according to the "Search results display strategy" and the "Sort criteria" defined in the Associated Information of this use case.
6. Use case ends.

**Extensions:**
- **4a. No matching students are found:**
  - 4a1. The system alerts the user that no matching students are found.
  - 4a2. The user either chooses to UC-STU-invite-students: Invite students to join a course section or chooses to terminate the use case or chooses to return to step 2 of the normal flow.

**Priority:** High
**Frequency of Use:** 2 users, average of 2 usages per week.
**Business Rules:**

**Associated Information:**

Search criteria (aka search fields, search attributes/properties, search details, searchable qualities):

| Search property name | Data type | Validation rule | Security/access concerns | Reference to glossary |
| ---- | ---- | ---- | ---- | ---- |
| First name | String | Optional |  |  |
| Last name | String | Optional |  |  |
| Email | String | Optional |  |  |
| course section name | String | Optional |  |  |
| Team name | String | Optional |  |  |
| course section ID | Integer | Optional |  |  |
| Team Id | Integer | Optional |  |  |

Search results display strategy (specify which properties to display for each matching course section): First name, last name, team name

Sort criteria: First, section name in descending order. Then, student last name in ascending order.

**Related Use Cases:**
**Assumptions:**
**Open Issues:**

### **UC-STU-view-student: The course admin/instructor views a student**

**UC ID and Name:** UC-STU-view-student: View a student
**Created By:**
**Date Created:**
**Primary Actor:** course admin, instructor
**Secondary Actors:**
**Trigger:** The user indicates to view the details of a student.
**Description:** The user wants to view the details of a student, so that she can get a better idea of the student.

**Preconditions:**
- PRE-1. The user is logged into the system.

**Postconditions:**
- POST-1. The details of the specified student are displayed to the user.

**Main Success Scenario:**
1. The user indicates to view the details of a student.
2. The user finds a list of students through UC-STU-find-students: Find students.
3. The user views the list and chooses to view the details of one specific student.
4. The system retrieves and displays the details of this student according to the "Details" defined in the Associated Information and the "Security/access concerns" defined in the Business Rules of this use case.
5. The user views the details of this student.
6. Use case ends.

**Extensions:**
**Priority:** High
**Frequency of Use:** 1 user, average of 10 usages per week.
**Business Rules:**

**Associated Information:**

Details:

| Property name | Data type | Editability | Security/access concerns | Reference to glossary |
| ---- | ---- | ---- | ---- | ---- |
| First name |  |  |  |  |
| Last name |  |  |  |  |
| course section name |  |  |  |  |
| Team name |  |  |  |  |
| Peer evaluations |  |  |  |  |
| WARs |  |  |  |  |

**Related Use Cases:**
**Assumptions:**
**Open Issues:**

### **UC-STU-delete-student: The course admin deletes a student**

**UC ID and Name:** UC-STU-delete-student: Delete a student
**Created By:**
**Date Created:**
**Primary Actor:** course admin
**Secondary Actors:** student
**Trigger:** The course admin indicates to delete a student.
**Description:** The course admin wants to delete a student, because a student may drop out of the course section.

**Preconditions:**
- PRE-1. The course admin is logged into the system.
- PRE-2. There exists at least one student in the system.

**Postconditions:**
- POST-1. The student is deleted from the system according to the "Deletion strategy" defined in the Associated Information of this use case.

**Main Success Scenario:**
1. The course admin indicates to delete a student .
2. The course admin views the details of this student through UC-STU-view-student: View a student.
3. The course admin chooses to delete this student.
4. The system alerts the course admin of the consequences of this deletion according to the "Data integrity and deletion rules" defined in the Associated Information of this use case, warns the course admin about the deletion, and asks the course admin to confirm.
5. The course admin confirms the deletion.
6. The system deletes the student according to the "Deletion strategy" defined in the Associated Information of this use case and alerts the course admin that this student has been deleted.
7. Use case ends.

**Extensions:**
**Priority:** Low
**Frequency of Use:** Rare. 1 user, 1 usage per year.
**Business Rules:** BR-student-lifecycle

**Associated Information:**
- Data integrity and deletion rules: If a student already submits WARs and peer evaluations,  deleting a student will automatically delete the associated WARs and peer evaluations. Deletion strategy: student deletion is a physical delete. In other words, this will permanently remove the student and the associated WARs and peer evaluations from the database (cannot be recovered). The course admin shall be able to cancel the use case at any time prior to submitting it.

**Related Use Cases:**
**Assumptions:**
**Open Issues:**

### **UC-STU-deactivate-student: The course admin/instructor deactivates a student**

**UC ID and Name:** UC-STU-deactivate-student: Deactivate a student
**Created By:**
**Date Created:**
**Primary Actor:** course admin / instructor
**Secondary Actors:** student
**Trigger:** The course admin or instructor indicates to deactivate a student.
**Description:** The course admin or instructor wants to deactivate a student — for example, when a student withdraws from the course section — so that the student no longer has access to the system while her submitted work is retained.

**Preconditions:**
- PRE-1. The course admin or instructor is logged into the system.
- PRE-2. There exists at least one active student in the system.

**Postconditions:**
- POST-1. The student's account is deactivated.

**Main Success Scenario:**
1. The course admin or instructor indicates to deactivate a student.
2. The course admin or instructor views the details of this student through UC-STU-view-student: View a student.
3. The course admin or instructor chooses to deactivate this student.
4. The system alerts the course admin or instructor of the consequences of this deactivation defined in the Associated Information of this use case, warns about the deactivation, and asks for confirmation.
5. The course admin or instructor confirms the deactivation.
6. The system deactivates the student and alerts the course admin or instructor that this student has been deactivated.
7. Use case ends.

**Extensions:**
**Priority:** Low
**Frequency of Use:** Rare. Occurs occasionally when a student withdraws from a course section.
**Business Rules:** BR-student-lifecycle

**Associated Information:**
- Consequence of the deactivation: The student will no longer be able to log in or submit weekly activity reports and peer evaluations, but the student's account and her previously submitted work are kept in the system. Deactivation will NOT remove the student from the system, and the account can be reactivated in the future (UC-STU-reactivate-student: Reactivate a student). This is distinct from deletion (UC-STU-delete-student: Delete a student), which is a physical, unrecoverable delete. The course admin or instructor shall be able to cancel the use case at any time prior to submitting it.

**Related Use Cases:** UC-STU-delete-student: Delete a student; UC-STU-reactivate-student: Reactivate a student
**Assumptions:**
**Open Issues:**

### **UC-STU-reactivate-student: The course admin/instructor reactivates a student**

**UC ID and Name:** UC-STU-reactivate-student: Reactivate a student
**Created By:**
**Date Created:**
**Primary Actor:** course admin / instructor
**Secondary Actors:** student
**Trigger:** The course admin or instructor indicates to reactivate a deactivated student.
**Description:** The course admin or instructor wants to reactivate a deactivated student, so that the student regains access to the system.

**Preconditions:**
- PRE-1. The course admin or instructor is logged into the system.
- PRE-2. There exists at least one deactivated student in the system.

**Postconditions:**
- POST-1. The student's account is reactivated.

**Main Success Scenario:**
1. The course admin or instructor indicates to reactivate a deactivated student.
2. The course admin or instructor views the details of this student through UC-STU-view-student: View a student.
3. The course admin or instructor chooses to reactivate this student.
4. The system asks for confirmation.
5. The course admin or instructor confirms the reactivation.
6. The system reactivates the student and notifies this student that her account has been reactivated.
7. Use case ends.

**Extensions:**
**Priority:** Low
**Frequency of Use:** Rare. Occurs occasionally when a previously withdrawn student returns to a course section.
**Business Rules:** BR-student-lifecycle

**Associated Information:**
- The course admin or instructor shall be able to cancel the use case at any time prior to submitting it.

**Related Use Cases:** UC-STU-delete-student: Delete a student; UC-STU-deactivate-student: Deactivate a student
**Assumptions:**
**Open Issues:**

## **Instructor**

### **UC-INS-invite-instructors: The course admin invites or adds instructors to a course section**

**UC ID and Name:** UC-INS-invite-instructors: Invite or add instructors to a course section
**Created By:**
**Date Created:**
**Primary Actor:** course admin
**Secondary Actors:** instructor
**Trigger:** The course admin indicates to invite or add instructors to a course section.
**Description:** The course admin wants instructors to teach a course section, so that they can help supervise the senior design projects. An address that belongs to an instructor account is added to the course section right away; an address with no account is invited to register, and its instructor joins the course section when she sets up her account (UC-ACC-setup-instructor-account).

**Preconditions:**
- PRE-1. The course admin is logged into the system.

**Postconditions:**
- POST-1. Each address that belongs to an instructor account not yet in the course section is an instructor of the course section and of its course.
- POST-2. An invitation email is sent to each address that has no account.
- POST-3. The course admin is told which addresses were added, which were invited, which were already instructors of the course section, which belong to an account that is not an instructor's, and which could not be emailed.

**Main Success Scenario:**
1. The course admin indicates to invite or add instructors to a course section.
2. The system asks the course admin to provide instructors' emails.
3. See the Associated Information section for format.
4. The course admin provides instructor emails and confirms that she has finished.
5. The system validates the course admin's inputs according to the emails format defined in the Associated Information of this use case.
6. The system displays the number of emails.
7. The course admin either confirms to send the invitation (continues the normal flow) or chooses to modify the emails (returns to step 4).
8. The system adds each address that belongs to an instructor account to the course section and its course, and sends an invitation email to each address that has no account, with the invitation message defined in the Associated Information of this use case.
9. The system reports to the course admin which addresses it added and which it invited.
10. Use case ends.

**Extensions:**
- **4a. Input validation rule violation:**
  - 4a1. The system alerts the course admin that an input validation rule is violated and displays the nature and location of the error.
  - 4a2. The course admin corrects the mistake and returns to step 4 of the normal flow.
- **8a. The system cannot email one or more of the addresses:**
  - 8a1. The system continues with the remaining addresses rather than abandoning the batch, so that a single undeliverable address does not cost the other instructors their invitation.
  - 8a2. The system includes the addresses it could not email in its report at step 9, so that the course admin can invite those again.
  - 8a3. Returns to step 9 of the normal flow.
- **8b. One or more of the addresses already belongs to an instructor of the course section:**
  - 8b1. The system changes nothing for that address and sends it no email.
  - 8b2. The system includes those addresses in its report at step 9 as already instructors of the course section.
  - 8b3. Returns to step 9 of the normal flow.
- **8c. One or more of the addresses belongs to an account that is not an instructor's (for example, a student's):**
  - 8c1. The system neither adds nor invites that address, and continues with the remaining addresses, so that one wrong address does not cost the other instructors their place or their invitation.
  - 8c2. The system includes those addresses in its report at step 9 as not belonging to an instructor.
  - 8c3. Returns to step 9 of the normal flow.

**Priority:** High
**Frequency of Use:** 1 user, 1 usage per year.
**Business Rules:** BR-invitations-admin-only

**Associated Information:**
- Email format: emails are separated by semicolons, and the system ignores the spaces around them, any empty entry (such as one left by a trailing semicolon), and any address given twice. Each entry is a single email address of the form name@domain. E.g., Good: john.doe@tcu.edu; f.smith@tcu.edu; tim.johnson@tcu.edu; lily.p.lee@tcu.edu Good: john.doe@tcu.edu;f.smith@tcu.edu Good: john.doe@tcu.edu; f.smith@tcu.edu; Bad: john.doe@tcu.edu f.smith@tcu.edu (no semicolon between them, so it reads as one malformed address) Bad: john.doe.tcu.edu (no @)
- Invitation message: the same for every invitation; the course admin does not edit it. Subject: *Invitation to join Project Pulse*. Body: *Welcome! You have been invited to join Project Pulse. Please click the link below to register: [Register Now, the registration link]*
- The invitation link shall be unique for each instructor. The course admin shall be able to cancel the use case at any time prior to submitting it.
- Adding an instructor to a course section also makes her an instructor of the course section's course.

**Related Use Cases:** UC-INS-remove-from-section: Remove an instructor from a course section. UC-INS-assign-instructors: Assign instructors to teams (an instructor must be in the team's course section first).
**Assumptions:**
**Open Issues:**

### **UC-INS-assign-instructors: The course admin assigns instructors to teams**

**UC ID and Name:** UC-INS-assign-instructors: Assign instructors to teams
**Created By:**
**Date Created:**
**Primary Actor:** course admin
**Secondary Actors:** instructor
**Trigger:** The course admin indicates to assign instructors to teams.
**Description:** The course admin wants to assign instructors to teams, so that instructors can start to supervise teams assigned to them.

**Preconditions:**
- PRE-1. Teams are created.
- PRE-2. Instructors have set up their accounts.
- PRE-3. The course admin is logged into the system.

**Postconditions:**
- POST-1. Instructors are associated with teams.

**Main Success Scenario:**
1. The course admin indicates to assign instructors to teams.
2. The system displays a list of teams and a list of instructors .
3. The course admin selects a team and assigns an instructor to it.
4. The course admin repeats this step until she confirms that she has finished assigning instructors to all the teams.
5. The system displays the team assignment information and asks the course admin to confirm the assignment.
6. The course admin confirms the assignment.
7. The system notifies relevant actors about the assignment according to the "Notification" defined in the Associated Information of this use case.
8. Use case ends.

**Extensions:**
- **4a. The course admin finds a wrong team assignment:**
  - 4a1. The course admin removes an instructor from a team, reassign her to a new team, and returns to step 4 of the normal flow.

**Priority:** High
**Frequency of Use:** 1 user, 1 usage per year.
**Business Rules:** BR-team-admin-only, BR-team-single-instructor

**Associated Information:**
- Notification: The system notifies the instructors about their team assignment. The course admin shall be able to cancel the process at any time prior to submitting it.

**Related Use Cases:**
**Assumptions:** The instructor must be assigned to the course section of the team first.
**Open Issues:**

### **UC-INS-remove-instructor: The course admin removes an instructor from a team**

**UC ID and Name:** UC-INS-remove-instructor: Remove an instructor from a team
**Created By:**
**Date Created:**
**Primary Actor:** course admin
**Secondary Actors:** instructor
**Trigger:** The course admin indicates to remove an instructor from a team.
**Description:** The course admin wants to remove an instructor from a team, so that this instructor on longer supervises this team.

**Preconditions:**
- PRE-1. Teams are created.
- PRE-2. Instructors have set up their accounts.
- PRE-3. The course admin is logged into the system.
- PRE-4. Instructors have been assigned to teams.

**Postconditions:**
- POST-1. The instructor is removed from a team.

**Main Success Scenario:**
1. The course admin indicates to remove an instructor from a team.
2. The course admin views the details of the team through UC-TEA-view-team: View a team.
3. The course admin removes an instructor from this team.
4. The system displays the new team assignments and asks the course admin to confirm the removal. The course admin confirms the removal. The system notifies relevant actors about the assignment according to the "Notification" defined in the Associated Information of this use case.
5. Use case ends.

**Extensions:**
- **5a. The course admin finds a wrong team member removal:**
  - 5a1. The course admin corrects the wrong removal and returns to step 4 of the normal flow.

**Priority:** Low
**Frequency of Use:** Rare. 1 user, 1 usage per year.
**Business Rules:** BR-team-admin-only, BR-team-single-instructor

**Associated Information:**
- Notification: The system notifies the instructor about her team removal. The course admin shall be able to cancel the process at any time prior to submitting it.

**Related Use Cases:** The course admin may immediately assign the instructor to a new team.
**Assumptions:**
**Open Issues:**

### **UC-INS-remove-from-section: The course admin removes an instructor from a course section**

**UC ID and Name:** UC-INS-remove-from-section: Remove an instructor from a course section
**Created By:**
**Date Created:**
**Primary Actor:** course admin
**Secondary Actors:**
**Trigger:** The course admin indicates to remove an instructor from a course section.
**Description:** The course admin wants to remove an instructor from a course section, so that this instructor no longer teaches the course section or supervises any of its teams.

**Preconditions:**
- PRE-1. The course admin is logged into the system.
- PRE-2. The instructor is an instructor of the course section.

**Postconditions:**
- POST-1. The instructor is no longer an instructor of the course section.
- POST-2. The instructor no longer supervises any team in the course section; each such team has no instructor until one is assigned (UC-INS-assign-instructors).
- POST-3. If the course section was the instructor's default course section, she has no default course section.

**Main Success Scenario:**
1. The course admin indicates to manage the instructors of a course section.
2. The system displays the instructors of the course section.
3. The course admin selects an instructor to remove.
4. The system asks the course admin to confirm the removal.
5. The course admin confirms the removal.
6. The system removes the instructor from the course section, removes her from every team she supervises in the course section, and clears the course section as her default course section if it was.
7. The system displays the remaining instructors of the course section.
8. Use case ends.

**Extensions:**
- **3a. The instructor is the course section's only instructor:**
  - 3a1. The system does not let the course admin remove her: the removal is not offered for a course section's only instructor, and a request to remove her anyway is refused with the reason that a course section keeps at least one instructor.
  - 3a2. Use case ends.
- **5a. The course admin cancels the removal:**
  - 5a1. The system changes nothing.
  - 5a2. Use case ends.

**Priority:** Medium
**Frequency of Use:** Rare. 1 user, a few usages per year.
**Business Rules:** BR-section-admin-only, BR-team-single-instructor, BR-section-scoped-access

**Associated Information:**
- The instructor's teams in other course sections, and her membership in the course, are unchanged.
- The system does not notify the removed instructor, unlike a removal from a single team (UC-INS-remove-instructor).

**Related Use Cases:** UC-INS-assign-instructors: Assign instructors to teams (to give the teams she supervised a new instructor). UC-INS-invite-instructors: Invite or add instructors to a course section.
**Assumptions:**
**Open Issues:**

### **UC-INS-find-instructors: The course admin finds instructors**

**UC ID and Name:** UC-INS-find-instructors: Find instructors
**Created By:**
**Date Created:**
**Primary Actor:** course admin
**Secondary Actors:**
**Trigger:** The course admin indicates to find instructors.
**Description:** The course admin wants to find instructors which match specific criteria, so that she can decide what to do next.

**Preconditions:**
- PRE-1. The course admin is logged into the system.

**Postconditions:**
- POST-1. A list of matching instructors is returned and displayed to the course admin. It is possible that the list is empty.

**Main Success Scenario:**
1. The course admin indicates to find instructors.
2. The system asks the course admin to enter search values according to the "Search criteria" defined in the Associated Information of this use case.
3. The course admin enters one or more search values and confirms that she has finished entering.
4. The system finds all instructors that match the provided search criteria values.
5. The system displays the matching instructors according to the "Search results display strategy" and the "Sort criteria" defined in the Associated Information of this use case.
6. Use case ends.

**Extensions:**
- **4a. No matching instructors are found:**
  - 4a1. The system alerts the course admin that no matching instructors are found.
  - 4a2. The course admin either chooses to UC-INS-invite-instructors: Invite or add instructors to a course section or chooses to terminate the use case or chooses to return to step 2 of the normal flow.

**Priority:** High
**Frequency of Use:** 1 user, 3 usages per year.
**Business Rules:**

**Associated Information:**

Search criteria (aka search fields, search attributes/properties, search details, searchable qualities):

| Search property name | Data type | Validation rule | Security/access concerns | Reference to glossary |
| ---- | ---- | ---- | ---- | ---- |
| First name | String | Optional |  |  |
| Last name | String | Optional |  |  |
| Team name | String | Optional |  |  |
| Status | Active or Deactivated | Optional |  |  |

Search results display strategy (specify which properties to display for each matching course section): First name, last name, team name, status

Sort criteria: First, academic year in reverse chronological order. Then, instructor last name in ascending order.

**Related Use Cases:**
**Assumptions:**
**Open Issues:**

### **UC-INS-view-instructor: The course admin views an instructor**

**UC ID and Name:** UC-INS-view-instructor: View an instructor
**Created By:**
**Date Created:**
**Primary Actor:** course admin
**Secondary Actors:**
**Trigger:** The course admin indicates to view the details of an instructor.
**Description:** The course admin wants to view the details of an instructor, so that she can get a better idea of the instructor.

**Preconditions:**
- PRE-1. The course admin is logged into the system.

**Postconditions:**
- POST-1. The details of the specified instructor are displayed to the course admin.

**Main Success Scenario:**
1. The course admin indicates to view the details of an instructor.
2. The course admin finds a list of instructors through UC-INS-find-instructors: Find instructors.
3. The course admin views the list and chooses to view the details of one specific instructor.
4. The system retrieves and displays the details of this instructor according to the "Details" defined in the Associated Information and the "Security/access concerns" defined in the Business Rules of this use case.
5. The course admin views the details of this instructor.
6. Use case ends.

**Extensions:**
**Priority:** Medium
**Frequency of Use:** 1 user, 5 usages per year.
**Business Rules:**

**Associated Information:**

Details:

| Property name | Data type | Editability | Security/access concerns | Reference to glossary |
| ---- | ---- | ---- | ---- | ---- |
| First name |  |  |  |  |
| Last name |  |  |  |  |
| Supervised Teams |  |  |  |  |
| Status | Active or Deactivated |  |  |  |

Supervised teams shall be organized by section names.

**Related Use Cases:**
**Assumptions:**
**Open Issues:**

### **UC-INS-deactivate-instructor: The course admin deactivates an instructor**

**UC ID and Name:** UC-INS-deactivate-instructor: Deactivate an instructor
**Created By:**
**Date Created:**
**Primary Actor:** course admin
**Secondary Actors:**
**Trigger:** The course admin indicates to deactivate an instructor.
**Description:** The course admin wants to deactivate an instructor, so that this instructor no longer has access to the system.

**Preconditions:**
- PRE-1. The course admin is logged into the system.
- PRE-2. There exists at least one instructor in the system.

**Postconditions:**
- POST-1. The instructor's account is deactivated.

**Main Success Scenario:**
1. The course admin indicates to deactivate an instructor.
2. The course admin views the details of this instructor through UC-INS-view-instructor: View an instructor.
3. The course admin chooses to deactivate this instructor and enters a reason.
4. The system alerts the course admin of the consequences of this deactivationdefined in the Associated Information of this use case, warns the course admin about the deactivation, and asks the course admin to confirm.
5. The course admin confirms the deactivation.
6. The system deactivates the instructor and alerts the course admin that this instructor has been deactivated.
7. Use case ends.

**Extensions:**
**Priority:** Low
**Frequency of Use:** Rare. 1 user, 1 usage per year.
**Business Rules:** BR-instructor-lifecycle

**Associated Information:**
- Consequence of the deactivation: The instructor will no longer have access to the system. But the instructor's information is kept in the system. Deactivation: Deactivation will NOT remove the instructor from the system and the instructor's account can be recovered in the future. The course admin shall be able to cancel the use case at any time prior to submitting it.

**Related Use Cases:**
**Assumptions:**
**Open Issues:**

### **UC-INS-reactivate-instructor: The course admin reactivates an instructor**

**UC ID and Name:** UC-INS-reactivate-instructor: Reactivate an instructor
**Created By:**
**Date Created:**
**Primary Actor:** course admin
**Secondary Actors:**
**Trigger:** The course admin indicates to reactivate a deactivated instructor.
**Description:** The course admin wants to reactivate a deactivated instructor, so that this instructor has access to the system.

**Preconditions:**
- PRE-1. The course admin is logged into the system.
- PRE-2. There exists at least one deactivated instructor in the system.

**Postconditions:**
- POST-1. The instructor's account is reactivated.

**Main Success Scenario:**
1. The course admin indicates to reactivate a deactivated instructor.
2. The course admin views the details of this instructor through UC-INS-view-instructor: View an instructor.
3. The course admin chooses to reactivate this instructor.
4. The system asks the course admin to confirm.
5. The course admin confirms the reactivation.
6. The system reactivates the instructor and notifies this instructor that her account has been reactivated.
7. Use case ends.

**Extensions:**
**Priority:** Low
**Frequency of Use:** Rare. 1 user, 1 usage per year.
**Business Rules:** BR-instructor-lifecycle

**Associated Information:**
- The course admin shall be able to cancel the use case at any time prior to submitting it.

**Related Use Cases:**
**Assumptions:**
**Open Issues:**

## **Account**

### **UC-ACC-setup-student-account: The student sets up a student account**

**UC ID and Name:** UC-ACC-setup-student-account: Set up a student account
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:**
**Trigger:** The student clicks the registration link in the invitation email.
**Description:** The student wants to set up an account, so that she can join a course section and submit WARs and peer evaluations.

**Preconditions:**
- PRE-1. An invitation email is sent to the student.

**Postconditions:**
- POST-1. The student account is set up.

**Main Success Scenario:**
1. The student clicks the registration link in the invitation email.
2. The system opens a new page and asks the student to enter the details of this new account according to the "Details" defined in the Associated Information of this use case.
3. The student enters the details of this new account and confirms that she has finished.
4. The system validates the student's inputs according to the "Details" defined in the Associated Information of this use case.
5. The system displays the details of the new account and asks the student to confirm the registration.
6. The student either confirms the registration (continues the normal flow) or chooses to modify the details (return to step 3).
7. The system saves the information about the new account and informs the student that this account has been created.
8. The system redirects the student to the login page.
9. Use case ends.

**Extensions:**
- **2a. The student has already set up the account:**
  - 2a1. The system alerts the student that she has already set up her account and shall log in.
  - 2a2. The system redirects the student to the login page.
  - 2a3. Use case ends.
- **4a. Input validation rule violation:**
  - 4a1. The system alerts the student that an input validation rule is violated and displays the nature and location of the error.
  - 4a2. The student corrects the mistake and returns to step 4 of the normal flow.

**Priority:** High
**Frequency of Use:** Approximately 35-40 users, 1 usage per year.
**Business Rules:** BR-account-self-setup

**Associated Information:**
- Details: First name Last name Email Password The student shall be able to cancel the use case at any time prior to submitting it.

**Assumptions:**
**Open Issues:**

### **UC-ACC-edit-account: The student edits an account**

**UC ID and Name:** UC-ACC-edit-account: Edit an account
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:**
**Trigger:** The student indicates to change the details of her account.
**Description:** The student wants to change the details of her account, so that she can correct mistakes made during registration or change the password.

**Preconditions:**
- PRE-1. The student is logged into the system.

**Postconditions:**
- POST-1. Changes made to the account are stored in the system.

**Main Success Scenario:**
1. The student indicates to change the details of her account.
2. The system displays the details of her account.
3. The student chooses to change the details of this account.
4. The system asks the student to make changes to this account where allowed according to the "Details" defined in the Associated Information and the "Security/access concerns" defined in the Business Rules of this use case.
5. The student makes changes to this account until she confirms that she has finished changing.
6. The system validates the student's changes and alerts warning messages according to the "Details" defined in the Associated Information of this use case.
7. The student acknowledges the warnings and chooses to continue.
8. The system displays the updated details of this account and alerts the student to confirm the change.
9. The student either confirms the change (continues the normal flow) or chooses to continue to change the details (return to step 5).
10. The system saves the changes, carries out the effect of change according to the "Details" defined in the Associated Information of this use case, and informs the student that this account has been changed.
11. Use case ends.

**Extensions:**
- **6a. Input validation rule violation:**
  - 6a1. The system alerts the student that an input validation rule is violated and displays the nature and location of the error.
  - 6a2. The student corrects the mistake and returns to step 6 of the normal flow.

**Priority:** High
**Frequency of Use:** Rare. Approximately 35-40 users, 1 usage per year.
**Business Rules:**

**Associated Information:**

Details:

| Property name | Data type | Editability | Validation rule | Effect of change | Warning | Reference to glossary |
| ---- | ---- | ---- | ---- | ---- | ---- | ---- |
| First name | String | Yes |  |  |  |  |
| Last name | String | Yes |  |  |  |  |
| Email | String | Yes |  |  |  |  |

The student shall be able to cancel the use case at any time prior to submitting it.

**Related Use Cases:**
**Assumptions:**
**Open Issues:**

### **UC-ACC-setup-instructor-account: The instructor sets up an instructor account**

**UC ID and Name:** UC-ACC-setup-instructor-account: Set up an instructor account
**Created By:**
**Date Created:**
**Primary Actor:** instructor
**Secondary Actors:**
**Trigger:** The instructor clicks the registration link in the invitation email.
**Description:** The instructor wants to set up an account, so that she can supervise senior design projects in a course section.

**Preconditions:**
- PRE-1. An invitation email is sent to the instructor.

**Postconditions:**
- POST-1. The instructor account is set up.

**Main Success Scenario:**
1. The instructor clicks the registration link in the invitation email.
2. The system opens a new page and asks the instructor to enter the details of this new account according to the "Details" defined in the Associated Information of this use case.
3. The instructor enters the details of this new account and confirms that she has finished.
4. The system validates the instructor's inputs according to the "Details" defined in the Associated Information of this use case.
5. The system displays the details of the new account and asks the instructor to confirm the registration.
6. The instructor either confirms the registration (continues the normal flow) or chooses to modify the details (return to step 3).
7. The system saves the information about the new account and informs the instructor that this account has been created.
8. The system redirects the instructor to the login page.
9. Use case ends.

**Extensions:**
- **2a. The instructor has already set up the account:**
  - 2a1. The system alerts the instructor that she has already set up her account and shall log in.
  - 2a2. The system redirects the instructor to the login page.
  - 2a3. Use case ends.
- **4a. Input validation rule violation:**
  - 4a1. The system alerts the instructor that an input validation rule is violated and displays the nature and location of the error.
  - 4a2. The instructor corrects the mistake and returns to step 4 of the normal flow.

**Priority:** High
**Frequency of Use:** Approximately 2 users, average of 1 usage per year.
**Business Rules:** BR-account-self-setup

**Associated Information:**
- Details: First name Middle initial Last name Password Reenter password: must be the same as password. The instructor shall be able to cancel the use case at any time prior to submitting it.

**Assumptions:**
**Open Issues:**

## **Weekly Activity Report**

### **UC-WAR-manage-activities: The student manages activities in a Weekly Activity Report (WAR)**

**UC ID and Name:** UC-WAR-manage-activities: Manage activities in a weekly activity report
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:**
**Trigger:** The student indicates to manage activities in a WAR.
**Description:** The student wants to manage activities in a WAR, so that she can add/edit/delete an activity in a WAR.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is assigned to a team (BR-team-assignment-required).

**Postconditions:**
- POST-1. A new activity is added to the WAR for that week. or
- POST-2. An existing activity is edited. or
- POST-3. An existing activity is deleted.

**Main Success Scenario:**
1. The student indicates to manage activities in a WAR.
2. The system asks the student to select an active week.
3. The student specifies the active week (cannot select a future active week).
4. The system displays the activities already added by this student in the WAR and asks the student to select operations: Add a new activity (steps 6-11) Edit an existing activity (steps 12-17) Delete an existing activity (steps 18-21) The student selects one out of the three operations.
5. Based on the student's selection in step 4, the flow goes through either steps 6-11, or steps 12-17, or steps 18-21.
6. The student selects to add a new activity to this WAR.
7. See the "Details" defined in the Associated Information of this use case.
8. The student enters the details of the activity and confirms that she has finished.
9. The system validates the student's inputs according to the "Details" defined in the Associated Information of this use case.
10. The student either confirms the creation of the activity (continues the normal flow) or chooses to modify the details (return to step 7).
11. The system adds this activity to this WAR and informs the student that this WAR has been updated.
12. The student selects to edit an existing activity in this WAR.
13. The student edits the activity.
14. The system validates the change.
15. The system displays the details of the updated activity and asks the student to confirm the change.
16. The student either confirms the change (continues the normal flow) or chooses to modify the details (return to step 12).
17. The system saves the change and informs the student that this WAR has been updated.
18. The student selects to delete an existing event.
19. The system asks the student to confirm the deletion.
20. The student confirms the deletion.
21. The system deletes the activity and informs the student that this WAR has been updated.
22. Use case ends.

**Extensions:**
- **1a. The student is not assigned to a team:**
  - 1a1. The system does not accept the activity and informs the student that she must be assigned to a team before she can manage activities in a weekly activity report (BR-team-assignment-required).
  - 1a2. Use case ends.
- **8a. Input validation rule violation:**
  - 8a1. The system alerts the student that an input validation rule is violated and displays the nature and location of the error.
  - 8a2. The student corrects the mistake and returns to step 8 of the normal flow.
- **13a. Input validation rule violation:**
  - 13a1. The system alerts the student that an input validation rule is violated and displays the nature and location of the error.
  - 13a2. The student corrects the mistake and returns to step 13 of the normal flow.

**Priority:** High
**Frequency of Use:** Approximately 35-40 users, average of 3 usages per week.
**Business Rules:** BR-team-scoped-access, BR-role-based-access (a student manages activities only in her own weekly activity report, within a team she belongs to); BR-team-assignment-required (only a student assigned to a team submits one).

**Associated Information:**
- Details: The student can add activities to a WAR. For each activity, the student shall provide the following: Activity category: DEVELOPMENT, TESTING, BUGFIX, REVIEW, COMMUNICATION, DOCUMENTATION, REQUIREMENTS, DESIGN, PLANNING, LEARNING, DEPLOYMENT, SUPPORT, MISCELLANEOUS Activity Description Planned hours Actual hours Status: In progress, Under testing, Done. The above properties are editable. The student shall be able to cancel the use case at any time prior to submitting it.

**Assumptions:**
**Open Issues:**

### **UC-WAR-team-war-report: The instructor/student generates a WAR report of a team**

**UC ID and Name:** UC-WAR-team-war-report: Generate a WAR report of a team
**Created By:**
**Date Created:**
**Primary Actor:** instructor, student
**Secondary Actors:**
**Trigger:** The instructor/student indicates to generate a WAR report of a team.
**Description:** The user wants to run a WAR report, so that she can better understand how students contribute to the project in a week.

**Preconditions:**
- PRE-1. The user is logged into the system.

**Postconditions:**
- POST-1. The details of the report are returned and displayed to the user.

**Main Success Scenario:**
1. The user indicates to generate a WAR report.
2. The system asks the user to provide configurable report generating parameters according to the "Report generating parameters" defined in the Associated Information of this use case.
3. The user enters the required parameters and confirms that she has finished entering.
4. The system validates the input parameters according to the "Report generating parameters" defined in the Associated Information of this use case.
5. The system generates the WAR report according to the "Report generating algorithm" defined in the Associated Information of this use case and displays to the user according to the "Report generating parameters" defined in the Associated Information of this use case.
6. The system delivers the generated report according to the specified report disposition in the specified format in the "Report generating parameters" defined in the Associated Information of this use case.
7. Use case ends.

**Extensions:**
- **4a. Input validation rule violation:**
  - 4a1. The system alerts the user that an input validation rule is violated and displays the nature and location of the error.
  - 4a2. The user corrects the mistake and returns to step 4 of the normal flow.
- **5a. No data is returned:**
  - 5a1. The system alerts the user that no data is available in the generated report.
  - 5a2. The user either chooses to return to step 3 of the normal flow or chooses to terminate the use case.

**Priority:** High
**Frequency of Use:** Approximately 37 users, average of 1 usage per week.
**Business Rules:** BR-team-scoped-access (a student may generate the report only for a team she belongs to), BR-section-scoped-access (an instructor may generate it only for a team in a course section she is assigned to), BR-role-based-access, BR-submission-owed (who has not turned in the WAR).

**Associated Information:**

Report generating parameters:
- Team: The team the report covers. A student may generate the report only for a team she belongs to, so the system binds the parameter to her own team rather than accepting a caller-supplied one (BR-team-scoped-access). An instructor may select any team in a course section she is assigned to (BR-section-scoped-access).
- Active week: Each WAR report is associated with a week. The instructor shall first indicate for which active week she wants to generate a WAR. E.g., "02-12-2024 to 02-18-2024"; by default, it shall be the previous week.
- Columns to include: student name, Activity category, Planned activity, Description, Planned hours, Actual hours, Status. See the example below.
- Sorting criteria: by default, sort by last name in ascending order.
- Pagination: Not needed.
- Format of the generated report: HTML.

An example of the generated report:

| student | Activity category | Planned activity | Description | Planned hours | Actual hours | Status |
| ---- | ---- | ---- | ---- | ---- | ---- | ---- |
| John Doe | Bug fixing | Activity 1 | Fix the login bug…… | 4 | 5 | Done |
|  | Documentation | Activity 2 | Write three new use cases. They are …… | 5 |  | In Progress |

The report shall show who did not turn in the WAR for that week, meaning the students who owe it (BR-submission-owed).

Report generating algorithm: N/A

**Related Use Cases:**
**Assumptions:**
**Open Issues:**

### **UC-WAR-student-war-report: The instructor generates a WAR report of the student**

**UC ID and Name:** UC-WAR-student-war-report: Generate a WAR report of the student
**Created By:**
**Date Created:**
**Primary Actor:** instructor
**Secondary Actors:**
**Trigger:** The instructor indicates to generate a WAR report of a student.
**Description:** The instructor wants to run a WAR report of a student, so that she can better understand how this student contributes to the project during a period of time.

**Preconditions:**
- PRE-1. The instructor is logged into the system.

**Postconditions:**
- POST-1. The details of the report are returned and displayed to the instructor.

**Main Success Scenario:**
1. The instructor indicates to generate a WAR report of a student.
2. The instructor views the details of this student through UC-STU-view-student: View a student.
3. The instructor chooses to generate a WAR report of this student.
4. The system asks the instructor to provide configurable report generating parameters according to the "Report generating parameters" defined in the Associated Information of this use case.
5. The instructor enters the required parameters and confirms that she has finished entering.
6. The system validates the input parameters according to the "Report generating parameters" defined in the Associated Information of this use case.
7. The system generates the WAR report according to the "Report generating algorithm" defined in the Associated Information of this use case and displays to the user according to the "Report generating parameters" defined in the Associated Information of this use case.
8. The system delivers the generated report according to the specified report disposition in the specified format in the "Report generating parameters" defined in the Associated Information of this use case.
9. Use case ends.

**Extensions:**
- **6a. Input validation rule violation:**
  - 6a1. The system alerts the instructor that an input validation rule is violated and displays the nature and location of the error.
  - 6a2. The instructor corrects the mistake and returns to step 6 of the normal flow.
- **7a. No data is returned:**
  - 7a1. The system alerts the instructor that no data is available in the generated report.
  - 7a2. The instructor either chooses to return to step 5 of the normal flow or chooses to terminate the use case.

**Priority:** High
**Frequency of Use:** 2 users, average of 10 usage per week.
**Business Rules:** BR-section-scoped-access, BR-role-based-access (the instructor may generate the report only for a student in a course section she is assigned to).

**Associated Information:**

Report generating parameters:
- Period: Start active week and end active week.
- Columns to include: Activity category, Planned activity, Description, Planned hours, Actual hours, Status. See the example below.
- Sorting criteria: by default, sort by active weeks in chronological order.
- Pagination: Not needed.
- Format of the generated report: HTML.

An example of the generated report:

Active week: 02-12-2024 to 02-18-2024

| Activity category | Planned activity | Description | Planned hours | Actual hours | Status |
| ---- | ---- | ---- | ---- | ---- | ---- |
| Bug fixing | Activity 1 | Fix the login bug…… | 4 | 5 | Done |
| Documentation | Activity 2 | Write three new use cases. They are …… | 5 |  | In Progress |

Active week: 02-19-2024 to 02-25-2024

| Activity category | Planned activity | Description | Planned hours | Actual hours | Status |
| ---- | ---- | ---- | ---- | ---- | ---- |
| New feature dev | Activity 3 | Fix the login bug…… | 10 | 9 | Done |
| Documentation | Activity 2 | Write three new use cases. They are …… | 5 | 10 | Done |
| …… |  |  |  |  |  |

Report generating algorithm: N/A

**Related Use Cases:**
**Assumptions:**
**Open Issues:**

## **Peer Evaluation**

### **UC-EVA-submit-evaluation: The student submits a peer evaluation for the previous week**

**UC ID and Name:** UC-EVA-submit-evaluation: Submit a peer evaluation for the previous week
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:**
**Trigger:** The student indicates to submit a peer evaluation for the previous week.
**Description:** The student wants to submit a peer evaluation for the previous week, so that she can provide feedback and assessment for every team member.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is assigned to a team (BR-team-assignment-required).

**Postconditions:**
- POST-1. The peer evaluation is stored in the system.

**Main Success Scenario:**
1. The student indicates to submit a peer evaluation for the previous week.
2. The system asks the student to provide peer evaluations for every team member.
3. See the "Details" defined in the Associated Information of this use case.
4. The student evaluates each team member (self included) and confirms that she has finished.
5. The system validates the student's inputs according to the "Details" defined in the Associated Information of this use case.
6. The system displays the details of the peer evaluation and asks the student to confirm the evaluation and submission.
7. The system notes that a submitted peer evaluation remains editable while its submission window is open; the student may re-submit it to update it until the window closes (BR-evaluation-editable-until-close, BR-evaluation-submission-window).
8. The student either confirms the evaluation and submission (continues the normal flow) or chooses to modify the details (return to step 3).
9. The system saves the peer evaluation and informs the student that this peer evaluation has been submitted.
10. Use case ends.

**Extensions:**
- **1a. The previous week is not one of the course section's active weeks** (e.g., the current week is the section's first active week, whose preceding week is inactive):
  - 1a1. The system does not accept a peer evaluation for that week and informs the student that peer evaluations may be submitted only for the course section's active weeks (BR-active-weeks).
  - 1a2. Use case ends.
- **1b. The week to be evaluated is not the previous week, or its one-week submission window has closed:**
  - 1b1. The system does not accept the peer evaluation and informs the student that a peer evaluation may be submitted only for the previous week, within its one-week window, and that a missed evaluation cannot be made up (BR-evaluation-submission-window).
  - 1b2. Use case ends.
- **1c. The student is not assigned to a team:**
  - 1c1. The system does not accept a peer evaluation and informs the student that she must be assigned to a team before she can submit peer evaluations (BR-team-assignment-required).
  - 1c2. Use case ends.
- **4a. Input validation rule violation:**
  - 4a1. The system alerts the student that an input validation rule is violated and displays the nature and location of the error.
  - 4a2. The student corrects the mistake and returns to step 4 of the normal flow.

**Priority:** High
**Frequency of Use:** Approximately 35-40 users, 1 usage per week.
**Business Rules:** BR-team-scoped-access (the student evaluates the members of a team she belongs to, and no other team), BR-team-assignment-required (only a student assigned to a team submits one), BR-active-weeks, BR-evaluation-editable-until-close, BR-evaluation-submission-window, BR-evaluation-private-comment, BR-submission-owed (she has not submitted until every active member of her team is evaluated)

**Associated Information:**

Details:
- Every member of her team, herself included, is to be evaluated. The page gives her one evaluation for each team member, and until every active member is evaluated she has not submitted (BR-submission-owed).
- A score is a number from 0 to the criterion's maximum score, and need not be whole. A score outside that range is refused (4a).

Example (each team member, self included, is evaluated on every rubric criterion):

| student | Quality of work — How do you rate the quality of this teammate's work? (0-10) | … | Public comments | Private comments |
| ---- | ---- | ---- | ---- | ---- |
| John Doe | 8 | … | … | … |
| Lily Fisher | 10 | … | … | … |
| Tim Smith | 9 | … | … | … |

Private comments are for the instructor only. Public comments will be sent to the student under assessment. The student shall be able to cancel the use case at any time prior to submitting it.

**Assumptions:**
**Open Issues:**

### **UC-EVA-view-own-evaluation: The student views her own peer evaluation report**

**UC ID and Name:** UC-EVA-view-own-evaluation: View her own peer evaluation report
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:**
**Trigger:** The student indicates to view her own peer evaluation report (on demand).
**Description:** The student wants to run a peer evaluation report, so that she can better understand how she is assessed by her teammates.

**Preconditions:**
- PRE-1. The student is logged into the system.

**Postconditions:**
- POST-1. The details of the report are returned and displayed to the student.

**Main Success Scenario:**
1. The student indicates to generate a peer evaluation report.
2. The system asks the student to provide configurable report generating parameters according to the "Report generating parameters" defined in the Associated Information of this use case.
3. The student enters the required parameters and confirms that she has finished entering.
4. The system validates the input parameters according to the "Report generating parameters" defined in the Associated Information of this use case.
5. The system generates the peer evaluation report according to the "Report generating algorithm" defined in the Associated Information of this use case and displays to the student according to the "Report generating parameters" defined in the Associated Information of this use case.
6. The system delivers the generated report according to the specified report disposition in the specified format in the "Report generating parameters" defined in the Associated Information of this use case.
7. Use case ends.

**Extensions:**
- **4a. Input validation rule violation:**
  - 4a1. The system alerts the student that an input validation rule is violated and displays the nature and location of the error.
  - 4a2. The student corrects the mistake and returns to step 4 of the normal flow.
- **5a. No data is returned:**
  - 5a1. The system alerts the student that no data is available in the generated report.
  - 5a2. The student either chooses to return to step 3 of the normal flow or chooses to terminate the use case.

**Priority:** High
**Frequency of Use:** Approximately 35-40 users, average of 1 usage per week.
**Business Rules:** BR-team-scoped-access, BR-evaluation-visibility, BR-evaluation-private-comment (the student sees only her own results, and never another team's)

**Associated Information:**

Report generating parameters:
- Active week: Each peer evaluation report is associated with a week. The instructor shall first indicate for which active week she wants to generate a peer evaluation. E.g., "02-12-2024 to 02-18-2024"; by default, it shall be the previous week.
- Columns to include: student name, average rubric criterion scores, public comments, average total grade. See the example below.
- Pagination: Not needed.
- Format of the generated report: HTML.

An example of the generated report:

| student | Quality of work — How do you rate the quality of this teammate's work? (1-10) | … | Public comments | Grade |
| ---- | ---- | ---- | ---- | ---- |
| John Doe | 8.5 | … | Good work. Need to work harder. … | 54/60 |

Attention, a student shall never see the private comments and the evaluators.

Report generating algorithm: For each individual criterion score (e.g., Quality of work), the system shall consider the scores provided by all teammates and compute an average. For the overall grade, see the algorithm in UC-EVA-section-evaluation-report: Generate a peer evaluation report of the entire course section.

**Related Use Cases:** UC-EVA-section-evaluation-report:Generate a peer evaluation report of the entire course section
**Assumptions:**
**Open Issues:**

### **UC-EVA-section-evaluation-report: The instructor generates a peer evaluation report of the entire course section**

**UC ID and Name:** UC-EVA-section-evaluation-report: Generate a peer evaluation report of the entire course section
**Created By:**
**Date Created:**
**Primary Actor:** instructor
**Secondary Actors:**
**Trigger:** The instructor indicates to generate a peer evaluation report of the entire course section.
**Description:** The instructor wants to run a peer evaluation report, so that she can better understand students' performance within a team environment.

**Preconditions:**
- PRE-1. The instructor is logged into the system.

**Postconditions:**
- POST-1. The details of the report are returned and displayed to the instructor.

**Main Success Scenario:**
1. The instructor indicates to generate a peer evaluation report of the entire course section.
2. The system asks the instructor to provide configurable report generating parameters according to the "Report generating parameters" defined in the Associated Information of this use case.
3. The instructor enters the required parameters and confirms that she has finished entering.
4. The system validates the input parameters according to the "Report generating parameters" defined in the Associated Information of this use case.
5. The system generates the peer evaluation report according to the "Report generating algorithm" defined in the Associated Information of this use case and displays to the instructor according to the "Report generating parameters" defined in the Associated Information of this use case.
6. The system delivers the generated report according to the specified report disposition in the specified format in the "Report generating parameters" defined in the Associated Information of this use case.
7. Use case ends.

**Extensions:**
- **4a. Input validation rule violation:**
  - 4a1. The system alerts the instructor that an input validation rule is violated and displays the nature and location of the error.
  - 4a2. The instructor corrects the mistake and returns to step 4 of the normal flow.
- **5a. No data is returned:**
  - 5a1. The system alerts the instructor that no data is available in the generated report.
  - 5a2. The instructor either chooses to return to step 3 of the normal flow or chooses to terminate the use case.

**Priority:** High
**Frequency of Use:** Approximately 2 users, average of 1 usage per week.
**Business Rules:** BR-section-scoped-access (the instructor may generate the report only for a course section she is assigned to), BR-evaluation-private-comment, BR-submission-owed (who has not turned in the peer evaluation)

**Associated Information:**

Report generating parameters:
- Active week: Each peer evaluation report is associated with a week. The instructor shall first indicate for which active week she wants to generate a peer evaluation. E.g., "02-12-2024 to 02-18-2024"; by default, it shall be the previous week.
- Columns to include: student name, grade, comments. See the example below.
- Sorting criteria: by default, sort by last name in ascending order.
- Pagination: Not needed.
- Format of the generated report: HTML.

An example of the generated report:

| student | Grade | Commented by | Public comments | Private comments |
| ---- | ---- | ---- | ---- | ---- |
| John Doe | 54/60 | Tim Smith | Good work. | Nothing. |
|  |  | Lily Fisher | Need to work harder. | Dr. Wei, I need to talk more about John. |
| Lily Fisher | … | … | … | … |

The report shall show who did not turn in the peer evaluation for that week, meaning the students who owe it (BR-submission-owed).

Report generating algorithm: How to compute the peer evaluation grade for a student? Each student receives multiple peer evaluations from her teammates every week. First, obtain the peer evaluations received by a student for that week. For each peer evaluation, compute a total score by adding up the individual criterion scores. Then compute the average of the total scores across the peer evaluations. For example, John Doe receives two peer evaluations from Tim Smith and Lily Fisher, respectively. Tim Smith gives the following scores based on the rubric: 10, 9, 10, 9, 10, 10. So the total score given by Tim is 58. Lily Fisher gives the following scores based on the rubric: 5, 5, 10, 10, 10, 10. So the total score given by Tim is 50. The grade that John Doe receives that week is (58 + 50) / 2 = 54.

Details of a peer evaluation: The instructor may choose to see more details of one student's peer evaluation. For example, this table below shows the scores given by each evaluator in the same team to John Doe.

| Evaluator of John Doe | Quality of work — How do you rate the quality of this teammate's work? (1-10) | … | Public comments | Private comments |
| ---- | ---- | ---- | ---- | ---- |
| John Doe | 10 | … | … | … |
| Lily Fisher | 6 | … | … | … |
| Tim Smith | 9 | … | … | … |

**Related Use Cases:**
**Assumptions:**
**Open Issues:**

### **UC-EVA-student-evaluation-report: The instructor generates a peer evaluation report of a student**

**UC ID and Name:** UC-EVA-student-evaluation-report: Generate a peer evaluation report of a student
**Created By:**
**Date Created:**
**Primary Actor:** instructor
**Secondary Actors:**
**Trigger:** The instructor indicates to generate a peer evaluation report of a student.
**Description:** The instructor wants to run a peer evaluation report of a student, so that she can better understand this student's performance during a period of time.

**Preconditions:**
- PRE-1. The instructor is logged into the system.

**Postconditions:**
- POST-1. The details of the report are returned and displayed to the instructor.

**Main Success Scenario:**
1. The instructor indicates to generate a peer evaluation report of a student.
2. The instructor views the details of this student through UC-STU-view-student: View a student.
3. The instructor chooses to generate a peer evaluation report of this student.
4. The system asks the instructor to provide configurable report generating parameters according to the "Report generating parameters" defined in the Associated Information of this use case.
5. The instructor enters the required parameters and confirms that she has finished entering.
6. The system validates the input parameters according to the "Report generating parameters" defined in the Associated Information of this use case.
7. The system generates the peer evaluation report according to the "Report generating algorithm" defined in the Associated Information of this use case and displays to the instructor according to the "Report generating parameters" defined in the Associated Information of this use case.
8. The system delivers the generated report according to the specified report disposition in the specified format in the "Report generating parameters" defined in the Associated Information of this use case.
9. Use case ends.

**Extensions:**
- **6a. Input validation rule violation:**
  - 6a1. The system alerts the instructor that an input validation rule is violated and displays the nature and location of the error.
  - 6a2. The instructor corrects the mistake and returns to step 6 of the normal flow.
- **7a. No data is returned:**
  - 7a1. The system alerts the instructor that no data is available in the generated report.
  - 7a2. The instructor either chooses to return to step 5 of the normal flow or chooses to terminate the use case.

**Priority:** High
**Frequency of Use:** 2 users, average of 10 usage per week.
**Business Rules:** BR-section-scoped-access (the instructor may generate the report only for a student in a course section she is assigned to), BR-evaluation-private-comment

**Associated Information:**

Report generating parameters:
- Period: Start active week and end active week.
- Columns to include: Week, grade, comments. See the example below.
- Sorting criteria: by default, sort by week in chronological order.
- Pagination: Not needed.
- Format of the generated report: HTML.

An example of the generated report:

| Week | Grade | Commented by | Public comments | Private comments |
| ---- | ---- | ---- | ---- | ---- |
| 02-12-2024 - 02-18-2024 | 54/60 | Tim Smith | Good work. | Nothing. |
|  |  | Lily Fisher | Need to work harder. | Dr. Wei, I need to talk more about John. |
| 02-19-2024 - 02-25-2024 | 55/60 | … | … | … |

Report generating algorithm: Refer to the algorithm defined in UC-EVA-section-evaluation-report: Generate a peer evaluation report of the entire course section.

Details of a peer evaluation: The instructor may choose to see more details of one student's peer evaluation. Refer to the algorithm defined in UC-EVA-section-evaluation-report: Generate a peer evaluation report of the entire course section.

**Related Use Cases:**
**Assumptions:**
**Open Issues:**

## **Notifications**

### **UC-NOT-remind-non-submitters: The instructor reminds the students who have not submitted**

**UC ID and Name:** UC-NOT-remind-non-submitters: Remind the students who have not submitted
**Created By:** Bingyang Wei
**Date Created:** 2026-10-03
**Primary Actor:** instructor
**Secondary Actors:** the students who owe the item (they receive the reminder); the Gmail SMTP service (DE-gmail-smtp)
**Trigger:** The instructor indicates to remind the students of a course section who have not submitted a weekly activity report or a peer evaluation.
**Description:** The instructor wants to nudge only the students who still owe a weekly activity report or a peer evaluation, so that the students who have already submitted are not emailed again and the ones who have not are reminded before the item is due.

**Preconditions:**
- PRE-1. The instructor is logged into the system.
- PRE-2. The instructor has selected a course section she is assigned to, or one belonging to a course she owns as course admin (BR-section-scoped-access).

**Postconditions:**
- POST-1. Each student who owes the selected item for the week it is due has been sent one reminder naming the item, the week, and its due day and time, unless sending to her failed.
- POST-2. The instructor has been told how many reminders were sent and which students could not be reached.
- POST-3. Nothing about the reminder is stored; the use case may be repeated.

**Main Success Scenario:**
1. The instructor indicates to remind the students who have not submitted.
2. The system asks the instructor to choose the item: weekly activity report or peer evaluation.
3. The instructor chooses the item.
4. The system determines the week the item is currently due for, which is the previous week, and displays, grouped by team, the students who owe that item for that week (BR-submission-owed).
5. The instructor reviews the list and confirms that the reminders should be sent.
6. The system emails a reminder to each student who still owes the item when the instructor confirms (BR-submission-owed), naming the course section, the item, the week, and the item's due day and time.
7. The system informs the instructor how many reminders were sent.
8. Use case ends.

**Extensions:**
- **4a. The previous week is not one of the course section's active weeks:**
  - 4a1. The system informs the instructor that reminders are sent only for an active week, and sends no reminder.
  - 4a2. Use case ends.
- **4b. No student owes the item for that week:**
  - 4b1. The system informs the instructor that every student who can submit the item has submitted it, and sends no reminder.
  - 4b2. Use case ends.
- **5a. The instructor cancels:**
  - 5a1. The system sends no reminder.
  - 5a2. Use case ends.
- **6a. A reminder to one or more students cannot be sent:**
  - 6a1. The system continues with the remaining students.
  - 6a2. In step 7 the system also names the students it could not reach.

**Priority:** Medium
**Frequency of Use:** Approximately 2 users, 1 to 2 usages per week per course section.
**Business Rules:** BR-submission-owed (who is listed and reminded), BR-section-scoped-access, BR-role-based-access (an instructor assigned to the course section, or the course admin who owns its course, may send it), BR-active-weeks, BR-evaluation-submission-window (why the week is fixed), BR-team-assignment-required (students on no team are never listed).

**Associated Information:**
- Week: the item is always reminded for the week it is currently due for, the previous week. The instructor cannot choose an older week: a peer evaluation cannot be made up once its window has closed (BR-evaluation-submission-window), and one rule for both items keeps the reminder predictable. The week is shown as a date range, for example "09-28-2026 to 10-04-2026".
- Content: the reminder names only the student's own obligation. It says nothing about which other students have or have not submitted (CO-ferpa).
- Repetition: no record of a reminder is kept, so the instructor may send it again; the review in step 5 is the guard against sending twice by accident.
- Failure: each reminder is sent independently. A failure to reach one student does not stop the others, and reminders already sent are not recalled. The system reports a reminder as sent only when the mail server accepted it.
- The scheduled weekly reminder (FR-NOT-weekly-reminder) uses the same determination of who owes what, so a student who is reminded on demand and the student the scheduled job would remind are always the same.

**Related Use Cases:** UC-WAR-manage-activities and UC-EVA-submit-evaluation (what the reminder asks the student to do); UC-WAR-team-war-report and UC-EVA-section-evaluation-report (where the instructor sees the same list without sending anything).
**Assumptions:** The course section's weekly due days and due times are configured; an item with no configured due time is named without one.
**Open Issues:**

## **Templates and Provisioning**

### **UC-TPL-provision-documents: The course admin creates team documents from built-in templates**

**UC ID and Name:** UC-TPL-provision-documents: Create team documents from built-in templates
**Created By:**
**Date Created:**
**Primary Actor:** course admin
**Secondary Actors:**
**Trigger:** The course admin indicates to set up the requirement documents for a team.
**Description:** When a team is created, it has no requirement documents. The course admin instantiates the team's requirement documents from the built-in templates so that the documents and their document sections exist — empty and ready to author — and become visible to the team. This is normally done once per team, immediately after the team is created.

**Preconditions:**
- PRE-1. The course admin is logged into the system.
- PRE-2. The team exists.

**Postconditions:**
- POST-1. The team's requirement documents, each with the document sections defined by its built-in template, exist in the system.
- POST-2. The newly created documents are empty (no authored content) and visible to the team for authoring.

**Main Success Scenario:**
1. The course admin indicates to set up the requirement documents for a team.
2. The system displays the set of documents that will be created from the team's built-in templates.
3. The course admin confirms the creation.
4. The system creates each requirement document and instantiates its document sections from the corresponding built-in template, with no authored content.
5. The system makes the created documents available to the team.
6. The system informs the course admin that the team's documents have been created.
7. Use case ends.

**Extensions:**
- **3a. One or more documents already exist for the team**
  - 3a1. The system informs the course admin that the team already has requirement documents of those types; an existing document cannot be regenerated or overwritten, so only the missing document types can be created.
  - 3a2. The course admin either creates only the missing documents (the types not yet created) or terminates the use case.
- **4a. No built-in template is configured for a document type**
  - 4a1. The system alerts the course admin that no template is available for that document type, so no document of that type can be created.
  - 4a2. The course admin terminates the use case.

**Priority:** High
**Frequency of Use:** Once per team, at team setup; rarely repeated.
**Business Rules:** BR-document-creation — Only a course admin may create a team's requirement documents, and each document type is created at most once per team (an existing document cannot be regenerated or overwritten).
**Associated Information:**

Details:
- The set of documents created is determined by the built-in template configured for each document type (e.g., the Project Glossary, Use Cases, Business Rules, and section-based requirement documents such as Vision and Scope, SRS, and Architectural Design). The Project Glossary and Use Cases templates define no document sections: their glossary terms and use cases are authored in their own editors.
- The document sections of each document are instantiated from its template; documents and document sections are created empty, ready for authoring.
- MVP: built-in templates are fixed (hardcoded); template customization is out of scope.

**Related Use Cases:** UC-GLO-view-glossary: View the Project Glossary; UC-DOC-view-document: View a section-based requirement document; UC-DOC-view-use-cases-document: View the Use Cases document.
**Assumptions:**
**Open Issues:**

## **Glossary**

### **UC-GLO-view-glossary: The student views the Project Glossary**

**UC ID and Name:** UC-GLO-view-glossary: View the Project Glossary
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:**
**Trigger:** The student indicates to view the Project Glossary.
**Description:** The student wants to view the Project Glossary so that she can learn about all the glossary terms defined so far.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team that owns the Project Glossary.

**Postconditions:**
- POST-1. All glossary terms are returned and displayed to the student. It is possible that the list is empty.

**Main Success Scenario:**
1. The student indicates to view the Project Glossary.
2. The system finds all glossary terms and displays them according to the "Search results display strategy" and the "Sort criteria" defined in the Associated Information of this use case.
3. Use case ends.

**Extensions:**
- **2a. The student chooses to select a different set of properties to display the matching glossary terms**
  - 2a1. The system displays the current "Search results display strategy."
  - 2a2. The student enters a customized "Search results display strategy," confirms that she has finished entering, and returns to step 2 of the normal flow.
- **2b. The student chooses to re-sort the search results**
  - 2b1. The student re-sorts the search result according to the "Sort criteria" defined in the Associated Information of this use case and returns to step 2 of the normal flow.

**Priority:** High
**Frequency of Use:** Varies by team and project phase; most frequent during active authoring and near deadlines.
**Business Rules:** BR-team-scoped-access, BR-role-based-access (team-scoped access control).
**Associated Information:**
- Search results display strategy (specify which properties to display for each matching glossary term): Term, Definition
- Sort criteria: ASC by term

**Related Use Cases:**
**Assumptions:**
**Open Issues:**

### **UC-GLO-find-terms: The student finds glossary terms**

**UC ID and Name:** UC-GLO-find-terms: Find glossary terms
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:**
**Trigger:** The student indicates to find glossary terms.
**Description:** The student wants to find glossary terms that match specific criteria, so that she can decide what to do next about those found terms.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team that owns the Project Glossary.

**Postconditions:**
- POST-1. A list of matching glossary terms is returned and displayed to the student. It is possible that the list is empty.

**Main Success Scenario:**
1. The student indicates to find glossary terms.
2. The system asks the student to enter search values according to the "Search criteria" defined in the Associated Information of this use case.
3. The student enters one or more search values and confirms that she has finished entering.
4. The system finds all glossary terms that match the provided search criteria values.
5. The system displays the matching glossary terms according to the "Search results display strategy" and the "Sort criteria" defined in the Associated Information of this use case.
6. Use case ends.

**Extensions:**
- **4a. No matching glossary terms are found**
  - 4a1. The system alerts the student that no matching glossary terms are found.
  - 4a2. The student either chooses to UC-GLO-create-term: create a glossary term or chooses to terminate the use case or chooses to return to step 2 of the normal flow.
- **5a. The student chooses to select a different set of properties to display the matching glossary terms**
  - 5a1. The system displays the current "Search results display strategy."
  - 5a2. The student enters a customized "Search results display strategy," confirms that she has finished entering, and returns to step 5 of the normal flow.
- **5b. The student chooses to re-sort the search results**
  - 5b1. The student re-sorts the search result according to the "Sort criteria" defined in the Associated Information of this use case and returns to step 5 of the normal flow.

**Priority:** High
**Frequency of Use:** Varies by team and project phase; most frequent during active authoring and near deadlines.
**Business Rules:** BR-team-scoped-access, BR-role-based-access (team-scoped access control).
**Associated Information:**

Search criteria (aka search fields, search attributes/properties, search details, searchable qualities):

| Search property name | Data type | Options | Validation rule | Security/access concerns | Reference to glossary |
| ---- | ---- | ---- | ---- | ---- | ---- |
| Term | String |  |  |  |  |
| Definition | String |  |  |  |  |

The system shall support fuzzy search for both glossary terms and term definitions.

Search results display strategy (specify which properties to display for each matching glossary term): Term, Definition

Sort criteria: ASC by term

**Related Use Cases:** The student can perform other actions after this use case. After this use case succeeds, the student may select any of the displayed glossary terms and take any of the following actions on the selected item:
- UC-GLO-view-term: View a glossary term
- UC-GLO-create-term: Create a glossary term
- UC-GLO-edit-term-definition: Change a glossary term definition
- UC-GLO-rename-term: Rename a glossary term
- UC-GLO-delete-term: Delete a glossary term

**Assumptions:**
**Open Issues:**

### **UC-GLO-view-term: The student views a glossary term**

**UC ID and Name:** UC-GLO-view-term: View a glossary term
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:**
**Trigger:** The student indicates to view the details of a glossary term.
**Description:** The student wants to view the details of a glossary term so that she can learn more about the glossary term.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team that owns the Project Glossary.

**Postconditions:**
- POST-1. The details of the specified glossary term are displayed to the student.

**Main Success Scenario:**
1. The student indicates to view the details of a glossary term.
2. The student finds a list of glossary terms through UC-GLO-find-terms: Find glossary terms.
3. The student views the list and chooses to view the details of one specific glossary term.
4. The system retrieves and displays the details of this glossary term according to the "Details" defined in the Associated Information and the "Security/access concerns" defined in the business rules of this use case.
5. The student views the details of this glossary term.
6. Use case ends.

**Extensions:**

**Priority:** High
**Frequency of Use:** Varies by team and project phase; most frequent during active authoring and near deadlines.
**Business Rules:** BR-team-scoped-access, BR-role-based-access (team-scoped access control).
**Associated Information:**

Details:

| Property name | Data type | Editability | Security/access concerns | Reference to glossary |
| ---- | ---- | ---- | ---- | ---- |
| Term | String |  |  |  |
| Definition | String |  |  |  |
| Notes | String |  |  |  |
| Created by | String |  |  |  |
| Created date | String |  |  |  |
| Last modified by | String |  |  |  |
| Last modified date | String |  |  |  |

**Related Use Cases:** UC-GLO-find-terms: Find glossary terms
**Assumptions:**
**Open Issues:**

### **UC-GLO-create-term: The student creates a glossary term**

**UC ID and Name:** UC-GLO-create-term: Create a glossary term
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:** Other students on the same team
**Trigger:** The student indicates to create a new glossary term.
**Description:** The student wants to create a new glossary term so that the new term can be used in other requirement documents.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team that owns the Project Glossary.
- PRE-3. The document is not locked for review.

**Postconditions:**
- POST-1. The new glossary term is stored in the system.
- POST-2. The system records authorship metadata (e.g., last-modified timestamp and editor identity).
- POST-3. Occurrences of the term across the team's requirement documents are linked to the new glossary term's definition.

**Main Success Scenario:**
1. The student indicates to create a new glossary term.
2. The system asks the student to enter the details of this new glossary term according to the "Details" defined in the Associated Information of this use case.
3. The student enters the details of this new glossary term, including its artifact key, and confirms that she has finished.
4. The system validates the student's inputs according to the "Details" defined in the Associated Information of this use case.
5. The system validates that the creation of the new glossary term will not duplicate any existing glossary term according to the "Duplication detection rules" defined in the Associated Information of this use case.
6. The system displays the details of the new glossary term and asks the student to confirm the creation.
7. The student either confirms the creation (continues the normal flow) or chooses to modify the details (return to step 3).
8. The system saves the new glossary term with its artifact key and informs the student that this glossary term has been created.
9. Use case ends.

**Extensions:**
- **4a. Input validation rule violation:**
  - 4a1. The system alerts the student that an input validation rule is violated and displays the nature and location of the error.
  - 4a2. The student corrects the mistake and returns to step 4 of the normal flow.
- **4b. Another requirement artifact of the team already holds the artifact key**
  - 4b1. The system informs the student that the artifact key is in use and shows the artifact that holds it, by its artifact key and title.
  - 4b2. The student either opens the existing artifact instead of creating a new term, or chooses a different artifact key and returns to step 4 of the normal flow.
- **5a. The system finds possible duplicates from the existing glossary terms:**
  - 5a1. The system alerts the student that the glossary term she is trying to create already exists in the system.
  - 5a2. The student either chooses to correct the mistake and return to step 4 of the normal flow or chooses to terminate the use case.
- **8a. A teammate created an artifact with the same artifact key after the student's key was validated**
  - 8a1. The system refuses to save the glossary term, informs the student that the artifact key is now in use, and shows the artifact that holds it, by its artifact key and title.
  - 8a2. The student either opens the existing artifact instead of creating a new term, or chooses a different artifact key and returns to step 4 of the normal flow.

**Priority:** High
**Frequency of Use:** Varies by team and project phase; most frequent during active authoring and near deadlines.
**Business Rules:** BR-team-scoped-access, BR-role-based-access (team-scoped access control); BR-glossary-term-unique (a glossary term name is unique within the team's Glossary); BR-artifact-key-unique (unique, name-based artifact key; extensions 4b and 8a).
**Associated Information:**

Details:

| Property name | Data type | Editability | Validation rule | Effect of change | Reference to glossary |
| ---- | ---- | ---- | ---- | ---- | ---- |
| Term | String | Yes | Required. At most 1,000 characters (extension 4a) | Occurrences of this term across the team's requirement documents are linked to the new glossary term's definition. |  |
| Definition | String | Yes |  |  |  |
| Notes | String | Yes |  |  |  |
| Artifact key | String: `GLO-<slug>` | The slug is set at creation and later changed only by a deliberate rename (UC-GLO-rename-term); the prefix never changes | Required. As in UC-ART-create-artifact: the slug format (extension 4a) and uniqueness within the team (BR-artifact-key-unique; extensions 4b and 8a) | None | Artifact Key |

*Column "Effect of change" shows the consequences of modification other than saving.*

Artifact key: chosen according to the "Artifact key rules" of UC-ART-create-artifact: the student writes the slug or asks the system to suggest one, and keeps or changes it. The suggestion is based on the term and its definition (for example, the term "Peer Evaluation" might be suggested `GLO-peer-evaluation`).

Duplication detection rules: glossary term must be unique

Terminology linking: on creation, the system links occurrences of the new term across the team's requirement documents to its glossary definition, so the term is navigable from where it is used.

Notification: None — routine authoring changes are not notified (FR-NOT-suppress-routine); saved changes propagate to connected teammates in real time (UC-COL-collaborative-edit).

The student shall be able to cancel the use case at any time prior to submitting it.

**Related Use Cases:** The student may first choose to UC-GLO-find-terms: Find glossary terms, but cannot find any, then decide to create one.
**Assumptions:**
**Open Issues:**

### **UC-GLO-edit-term-definition: The student changes a glossary term definition**

**UC ID and Name:** UC-GLO-edit-term-definition: Change a glossary term definition
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:** Other students on the same team
**Trigger:** The student indicates to change the details of an existing glossary term.
**Description:** The student wants to change the definition of an existing glossary term, or its notes, so that the definition remains accurate and up-to-date.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team that owns the Project Glossary.
- PRE-3. The document is not locked for review.

**Postconditions:**
- POST-1. Changes made to the glossary term definition are stored in the system.
- POST-2. The system records authorship metadata (e.g., last-modified timestamp and editor identity).
- POST-3. Existing references to the term across the team's requirement documents remain linked and resolve to the updated definition.

**Main Success Scenario:**
1. The student indicates to change the definition of an existing glossary term.
2. The student views the definition of this glossary term through UC-GLO-view-term: View a glossary term.
3. The student chooses to change the definition of this glossary term.
4. The system asks the student to make changes to this glossary term where allowed according to the "Details" defined in the Associated Information and the "Security/access concerns" defined in the business rules of this use case.
5. The student makes changes to this glossary term definition until she confirms that she has finished changing.
6. The system validates the student's changes.
7. The system displays the updated definition of this glossary term and alerts the student to confirm the change.
8. The student either confirms the change (continues the normal flow) or chooses to continue to change the definition (return to step 5).
9. The system saves the changes, carries out the effect of change according to the "Details" defined in the Associated Information of this use case, and informs the student that this glossary term has been changed.
10. Use case ends.

**Extensions:**
- **6a. Input validation rule violation:**
  - 6a1. The system alerts the student that an input validation rule is violated and displays the nature and location of the error.
  - 6a2. The student corrects the mistake and returns to step 6 of the normal flow.
- **9a. Another team member saved a change to this glossary term after the student began changing it**
  - 9a1. The system refuses to save the student's changes, informs the student that the glossary term was changed by someone else, and displays its current definition.
  - 9a2. The student reapplies any changes still needed and returns to step 5 of the normal flow, or abandons the change.

**Priority:** High
**Frequency of Use:** Varies by team and project phase; most frequent during active authoring and near deadlines.
**Business Rules:** BR-team-scoped-access, BR-role-based-access (team-scoped access control); BR-edit-lock-required (a glossary term is protected by versioning, not by a lock; extension 9a).
**Associated Information:**

Details:

| Property name | Data type | Editability | Validation rule | Effect of change | Warning | Reference to glossary |
| ---- | ---- | ---- | ---- | ---- | ---- | ---- |
| Definition | String | Yes |  | The updated definition is resolved at every linked reference to the term across the team's requirement documents; the term name and its existing links are unchanged. |  |  |
| Notes | String | Yes |  | None |  |  |

*Column "Effect of change" shows consequences of modification other than saving.*

Notification: None — routine authoring changes are not notified (FR-NOT-suppress-routine); saved changes propagate to connected teammates in real time (UC-COL-collaborative-edit).

The student shall be able to cancel the use case at any time prior to submitting it.

**Related Use Cases:** The student may first choose to UC-GLO-view-term: View a glossary term, then decide to change one.
**Assumptions:**
**Open Issues:**

### **UC-GLO-rename-term: The student renames a glossary term**

**UC ID and Name:** UC-GLO-rename-term: Rename a glossary term
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:** Other students on the same team
**Trigger:** The student indicates to rename a glossary term.
**Description:** The student wants to rename a glossary term so that the best term is used in the requirement documents.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team that owns the Project Glossary.
- PRE-3. The document is not locked for review.

**Postconditions:**
- POST-1. Terminology references across documents remain consistent with the updated Glossary state.
- POST-2. The system records authorship metadata (e.g., last-modified timestamp and editor identity).

**Main Success Scenario:**
1. The student indicates to rename a glossary term.
2. The system asks the student to enter the new term name, and shows the term's artifact key, which she may also rename.
3. The student enters the new term name and, if she chooses, a new artifact key.
4. The system validates the new term name (not empty, at most 1,000 characters, and unique within the team's Glossary) and any new artifact key.
5. The system displays a preview list of all references that will be updated across the team's requirement documents.
6. The student confirms the rename operation.
7. The system updates the glossary term name and updates all references to the term.
8. The system saves all changes, records authorship metadata, and informs the student that the rename completed successfully.
9. Use case ends.

**Extensions:**
- **4a. Duplicate term name**
  - 4a1. The system alerts the student that the new term name already exists in the glossary document
  - 4a2. The student corrects the mistake and returns to step 4 of the normal flow.
- **4b. Invalid term name or artifact key**
  - 4b1. The system alerts the student that an input validation rule is violated and displays the nature and location of the error.
  - 4b2. The student corrects the mistake and returns to step 4 of the normal flow.
- **4c. The student renamed the artifact key to one another requirement artifact of the team already holds**
  - 4c1. The system informs the student that the artifact key is in use and shows the artifact that holds it, by its artifact key and title.
  - 4c2. The student chooses a different artifact key or keeps the current one, and returns to step 4 of the normal flow.
- **8a. A teammate gave another requirement artifact the new artifact key after the student's key was validated**
  - 8a1. The system refuses to save the rename, informs the student that the artifact key is now in use, and shows the artifact that holds it, by its artifact key and title.
  - 8a2. The student chooses a different artifact key or keeps the current one, and returns to step 4 of the normal flow.
- **8b. Another team member saved a change to this glossary term after the student began renaming it**
  - 8b1. The system refuses to save the rename, informs the student that the glossary term was changed by someone else, and displays its current name, artifact key, and definition.
  - 8b2. The student enters the new term name again if it is still needed and returns to step 3 of the normal flow, or abandons the rename.

**Priority:** High
**Frequency of Use:** Varies by team and project phase; most frequent during active authoring and near deadlines.
**Business Rules:** BR-team-scoped-access, BR-role-based-access (team-scoped access control); BR-glossary-term-unique (a glossary term name is unique within the team's Glossary); BR-artifact-key-unique (a renamed artifact key stays unique within the team; extensions 4c and 8a); BR-edit-lock-required (a glossary term is protected by versioning, not by a lock; extension 8b).
**Associated Information:**

Details:
- The system must support "preview before apply" for rename operations.
- Reference updates must be consistent and deterministic (no partial selection by default).
- If references are stored structurally, updates use the stored reference relationships; if references are text-based, updates must be bounded to valid term references only.
- Renaming the term does not rename its artifact key. The student renames the slug only by choosing to, as a deliberate rename (Project Glossary, Artifact Key); she may ask the system to suggest one, as in the "Artifact key rules" of UC-ART-create-artifact, based on the new term and its definition. A new slug follows the format and uniqueness rules of UC-ART-create-artifact (extensions 4b, 4c, and 8a), and the prefix never changes. Artifact links are unaffected; a mention of the old key written into free text is not updated, and the system reminds the student of that before she confirms (step 6).

Notification: None — routine authoring changes are not notified (FR-NOT-suppress-routine); saved changes propagate to connected teammates in real time (UC-COL-collaborative-edit).

The student shall be able to cancel the use case at any time prior to submitting it.

**Related Use Cases:** The student may first choose to UC-GLO-view-term: View a glossary term, then decide to rename one.
**Assumptions:**
**Open Issues:**

### **UC-GLO-delete-term: The student deletes a glossary term**

**UC ID and Name:** UC-GLO-delete-term: Delete a glossary term
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:**
**Trigger:** The student indicates to delete a glossary term.
**Description:** The student wants to delete a glossary term so that this glossary term is removed from active use in the project. The system enforces data integrity rules to prevent deletion of terms that are still referenced by requirement artifacts.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team that owns the Project Glossary.
- PRE-3. The document is not locked for review.

**Postconditions:**
- POST-1. The glossary term is deleted from the system according to the "Deletion strategy" defined in the Associated Information of this use case.

**Main Success Scenario:**
1. The student indicates to delete an existing glossary term.
2. The student views the details of this glossary term through UC-GLO-view-term: View a glossary term.
3. The student chooses to delete this glossary term.
4. The system validates that the deletion can be carried out according to the "Referring objects handling strategy" defined in the Associated Information of this use case.
5. The system alerts the student of the consequences of this deletion according to the "Referring objects handling strategy" defined in the Associated Information of this use case, warns the student about the deletion, and asks the student to confirm.
6. The student confirms the deletion.
7. The system deletes the glossary term according to the "Deletion strategy" and the "Referring objects handling strategy" defined in the Associated Information of this use case and alerts the student that this glossary term has been deleted.
8. Use case ends.

**Extensions:**
- **4a. Data integrity and deletion rule violation:**
  - 4a1. The system alerts the student that the deletion is blocked due to existing references.
  - 4a2. The system prompts the student to remove such references before retrying this use case.
  - 4a3. use case terminates.

**Priority:** High
**Frequency of Use:** Varies by team and project phase; most frequent during active authoring and near deadlines.
**Business Rules:** BR-team-scoped-access, BR-role-based-access (team-scoped access control); BR-deletion-integrity (a referenced term cannot be deleted; deletion is logical).
**Associated Information:**

Deletion strategy:
- Physical delete: the glossary term is permanently removed from the database and cannot be recovered.
- Its artifact key becomes free for a new glossary term to use (BR-deletion-integrity).

Referring objects handling strategy:
- Deletion is blocked if the glossary term is referenced by any requirement artifact.
- The student must remove or update references via other use cases before retrying deletion.

Notification: None — routine authoring changes are not notified (FR-NOT-suppress-routine); saved changes propagate to connected teammates in real time (UC-COL-collaborative-edit).

The student shall be able to cancel the use case at any time prior to submitting it.

**Related Use Cases:** The student may first choose to UC-GLO-view-term: View a glossary term, then decide to delete one.
**Assumptions:**
**Open Issues:**

## **Requirement Documents**

### **UC-DOC-view-document: The student views a section-based requirement document**

**UC ID and Name:** UC-DOC-view-document: View a section-based requirement document
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:**
**Trigger:** The student indicates to view a section-based requirement document.
**Description:** The student wants to view a section-based requirement document (e.g., Vision and Scope, SRS, business rules) so that she can read and review the document to better understand the project.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team that owns the requirement document.

**Postconditions:**
- POST-1. All the document sections of the document are displayed to the student.

**Main Success Scenario:**
1. The student indicates to view a section-based requirement document.
2. The system retrieves all the related document sections and displays them to the student in the correct order.
3. The system displays each document section's title, guidance/examples (if any), and current content.
4. The student navigates between document sections and reads the content.
5. Use case ends.

**Extensions:**

**Priority:** High
**Frequency of Use:** Varies by team and project phase; most frequent during active authoring and near deadlines.
**Business Rules:** BR-team-scoped-access, BR-role-based-access (team-scoped access control).
**Associated Information:**
**Related Use Cases:**
**Assumptions:**
**Open Issues:**

### **UC-DOC-edit-document: The student edits a section-based requirement document**

**UC ID and Name:** UC-DOC-edit-document: Edit a section-based requirement document
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:** Other students on the same team
**Trigger:** The student indicates to edit a section-based requirement document (e.g., Vision and Scope, SRS).
**Description:** The student wants to edit the content in a structured, section-based requirement document so that project requirements are recorded in the correct document sections and remain current.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team that owns the requirement document.
- PRE-3. The document is not locked for review.

**Postconditions:**
- POST-1. The updated document section content is stored in the system.
- POST-2. The system records authorship metadata (e.g., last-modified timestamp and editor identity).

**Main Success Scenario:**
1. The student indicates to edit a section-based requirement document (e.g., Vision and Scope, SRS).
2. The student views the document sections of the document through UC-DOC-view-document: View a section-based requirement document.
3. The student selects a document section to edit.
4. The system acquires an exclusive lock on the selected document section for the student.
5. The system displays the document section's guidance and examples, as well as the current content in an editor.
6. The student edits the document section content. In a list-type document section she may also add, change, remove, and reorder its requirement artifacts, each stored as soon as she makes it, according to the "List-type document sections" defined in the Associated Information of this use case.
7. The system performs basic validation on the edited content and displays any warnings or errors.
8. The student asks to save the document section content.
9. The system saves the updated document section content, updates authorship metadata, renews the student's lock on the document section (BR-lock-expiry), and confirms that the document has been updated.
10. The student either continues editing (returns to step 6) or finishes editing the document section, by saying so or by leaving it.
11. The system releases the lock on the document section.
12. Use case ends.

**Extensions:**
- **4a. document section already locked by another team member**
  - 4a1. The system alerts the student that another team member is currently editing this document section and does not grant the lock.
  - 4a2. The student either chooses to select a different document section (returns to step 3) or chooses to terminate the use case.
- **6a. The student finishes editing, or tries to navigate away from the document section, with unsaved changes**
  - 6a1. The system asks the student whether to save or abandon the changes, and does not let the student leave or release the lock until the student chooses. If the student no longer holds the lock (for example, it expired: extension 9a), a save would be refused, so the system offers only to abandon or to stay.
  - 6a2. The student either chooses to save (continues at step 9, and leaves after step 11), chooses to abandon (the system discards the unsaved document section content, releases the lock on the document section, and ends the use case; requirement artifacts she already added, changed, removed, or reordered stay as stored), or chooses to stay (returns to step 6).
- **6b. Another team member changed the order of the list-type document section's requirement artifacts after the student loaded it**
  - 6b1. The system refuses the student's reorder, informs her that the list was changed by someone else, and displays the list's current order.
  - 6b2. The student reorders the current list again or leaves it as it is, and returns to step 6 of the normal flow.
- **7a. Input validation rule violation**
  - 7a1. The system alerts the student that an input validation rule is violated and displays the nature and location of the error.
  - 7a2. The student corrects the mistake and returns to step 7 of the normal flow.
- **9a. The student's lock on the document section expired before the save (BR-lock-expiry)**
  - 9a1. The system refuses to save, tells the student that the lock expired and the document section content was not saved, and keeps the unsaved content on screen so the student can copy it. No document section content is saved when a lock expires; requirement artifact changes already stored in step 6 stay.
  - 9a2. The student reopens the document section and returns to step 3, which takes a new lock and loads the document section's current content.

**Priority:** High
**Frequency of Use:** Very frequent: multiple times per student per working session; peaks near deadlines.
**Business Rules:** BR-team-scoped-access (team-scoped access control); BR-edit-lock-required (editing a document section's content requires an exclusive lock; requirement artifacts are protected by versioning instead); BR-lock-expiry (an edit lock expires after a configurable interval and is released automatically); BR-artifact-home (a list-type document section holds only artifacts of the types it is the home of); BR-section-artifact-removal and BR-deletion-integrity (removing an item deletes its artifact, which a reference blocks).
**Associated Information:**

Details:
- The set of document sections, their order, and the rules for each section of a section-based document (Vision and Scope, SRS, Architectural Design) are defined by that document's built-in Template (see UC-TPL-provision-documents: Create team documents from built-in templates). This use case edits one document section at a time within that template-defined structure.

List-type document sections:
- A list-type document section is a view of the requirement artifacts whose home it is (BR-artifact-home), in the order the team gives them. The document section does not own them: the same artifacts can also be created, edited, and deleted outside any document (for example from the artifact catalog through UC-ART-find-artifacts: Find requirement artifacts).
- In step 6 the student adds items (UC-ART-create-artifact: Create a requirement artifact), changes items (UC-ART-edit-artifact: Edit a requirement artifact), removes items (UC-ART-delete-artifact: Delete a requirement artifact, BR-section-artifact-removal), and reorders them. Each of these changes is stored as soon as she makes it, not with the document section content in step 9, and each is protected against a teammate's concurrent change by versioning, not by the document section's lock (extension 6b here; the stale-version extensions of the UC-ART use cases).
- In the document section view, the list's add, change, remove, and reorder controls are available only while the student holds the document section's lock, so editing a document section feels like one activity. The lock is not required to store an artifact change; it only decides when the document section view offers the controls.
- The save in step 9 stores the document section's own content only. Abandoning in extension 6a, or a lock expiring (extension 9a), discards only unsaved document section content.
- Extension 6a covers leaving the document section inside the application. When the student closes the browser, or the browser or connection fails, no prompt can be shown and no unsaved document section content is saved; the lock stays held until it expires (BR-lock-expiry), and the unsaved content is lost.

Saving and the lock:
- The student may save as often as she likes while she edits (steps 6 to 10). Each save renews her lock, which then expires the configured interval after that save (BR-lock-expiry), so a student who saves at least that often keeps the document section while she writes. A lock she holds without saving expires as before (extension 9a).
- Storing a requirement artifact change in step 6 is not a save of the document section and does not renew the lock.
- Leaving the document section inside the application (selecting another document section, or going to another page) with no unsaved document section content finishes the edit in step 10, and the system releases the lock (step 11), so a student who moves on does not keep teammates waiting for the lock to expire. With unsaved content, extension 6a applies first.

Notification: None — routine authoring changes are not notified (FR-NOT-suppress-routine); saved changes propagate to connected teammates in real time (UC-COL-collaborative-edit).

The student shall be able to cancel the use case at any time prior to submitting it.

**Related Use Cases:** The student may first choose to UC-DOC-view-document: View a section-based requirement document, then decide to edit one.
**Assumptions:**
**Open Issues:**

### **UC-DOC-view-use-cases-document: The student views the Use Cases document**

**UC ID and Name:** UC-DOC-view-use-cases-document: View the Use Cases document
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:**
**Trigger:** The student indicates to view the Use Cases document.
**Description:** The student wants to view the Use Cases document so that she can read the catalog of use cases defined for the project so far.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team that owns the Use Cases document.

**Postconditions:**
- POST-1. All use cases are returned and displayed to the student. It is possible that the list is empty.

**Main Success Scenario:**
1. The student indicates to view the Use Cases document.
2. The system finds all use cases and displays them according to the "Search results display strategy" and the "Sort criteria" defined in the Associated Information of this use case.
3. The student may choose to view the details of one specific use case through UC-DOC-view-use-case: View a use case.
4. Use case ends.

**Extensions:**
- **2a. The student chooses to select a different set of properties to display the matching use cases**
  - 2a1. The system displays the current "Search results display strategy."
  - 2a2. The student enters a customized "Search results display strategy," confirms that she has finished entering, and returns to step 2 of the normal flow.
- **2b. The student chooses to re-sort the search results**
  - 2b1. The student re-sorts the search results according to the "Sort criteria" defined in the Associated Information of this use case and returns to step 2 of the normal flow.

**Priority:** High
**Frequency of Use:** Varies by team and project phase; most frequent during active authoring and near deadlines.
**Business Rules:** BR-team-scoped-access, BR-role-based-access (team-scoped access control).
**Associated Information:**
- Search results display strategy (specify which properties to display for each matching use case): UC ID and Name, Primary Actor, Priority
- Sort criteria: ASC by UC ID

**Related Use Cases:** UC-DOC-view-use-case: View a use case; UC-DOC-create-use-case: Create a use case.
**Assumptions:**
**Open Issues:**

### **UC-DOC-view-use-case: The student views a use case**

**UC ID and Name:** UC-DOC-view-use-case: View a use case
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:**
**Trigger:** The student indicates to view the details of a use case.
**Description:** The student wants to view the details of a use case so that she can better understand the user requirements.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team that owns the Use Cases document.

**Postconditions:**
- POST-1. The details of the specified use case are displayed to the student.

**Main Success Scenario:**
1. The student indicates to view the details of a use case.
2. The student finds a list of use cases through UC-DOC-view-use-cases-document: View the Use Cases document.
3. The student views the list and chooses to view the details of one specific use case.
4. The system retrieves and displays the details of this use case according to the "Details" defined in the Associated Information and the "Security/access concerns" defined in the business rules of this use case.
5. The student views the details of this use case.
6. Use case ends.

**Extensions:**

**Priority:** High
**Frequency of Use:** Varies by team and project phase; most frequent during active authoring and near deadlines.
**Business Rules:** BR-team-scoped-access, BR-role-based-access (team-scoped access control); BR-use-case-business-rules (the use case's business rules are its CONSTRAINS links).
**Associated Information:**

Details:
- use case ID and Name
- Author and Date Created
- Primary and Secondary Actors
- Trigger
- Description
- Preconditions
- Postconditions
- Main Success Scenario/Normal Flow
- Extensions
- Priority
- Frequency of Use
- Business Rules
- Associated Information
- Assumptions
- Open Issues

Business Rules: the system shows each business rule that has a CONSTRAINS artifact link to this use case, by its artifact key and wording, whether the link was added in the use case editor or through UC-LNK-create-link: Create a requirement artifact link. A field the student left empty is shown as empty.

**Related Use Cases:**
**Assumptions:**
**Open Issues:**

### **UC-DOC-create-use-case: The student creates a use case**

**UC ID and Name:** UC-DOC-create-use-case: Create a use case
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:**
**Trigger:** The student indicates to create a new use case in the Use Cases document.
**Description:** The student wants to create a new use case in the Use Cases document so that a new user requirement is added in the document.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team that owns the Use Cases document.
- PRE-3. The document is not locked for review.

**Postconditions:**
- POST-1. The new use case is stored in the system.
- POST-2. The system records authorship metadata (e.g., last-modified timestamp and editor identity).
- POST-3. Each new precondition or postcondition the student entered is stored as a requirement artifact that the team's other use cases can reuse.

**Main Success Scenario:**
1. The student indicates to create a new use case in the Use Cases document.
2. The system asks the student to enter the details of this new use case according to the "Details" defined in the Associated Information of this use case.
3. The student enters the details of this new use case and confirms that she has finished.
4. The system validates the student's inputs according to the "Details" defined in the Associated Information of this use case.
5. The system validates that the creation of the new use case will not duplicate any existing use case according to the "Duplication detection rules" defined in the Associated Information of this use case.
6. The system displays the details of the new use case and asks the student to confirm the creation.
7. The student either confirms the creation (continues the normal flow) or chooses to modify the details (returns to step 3).
8. The system saves the new use case and informs the student that this use case has been created.
9. Use case ends.

**Extensions:**
- **3a. An actor the student needs is not among her team's stakeholders and external systems**
  - 3a1. The student creates the actor through UC-ART-create-artifact: Create a requirement artifact, choosing stakeholder or external system as its type.
  - 3a2. The system selects the new artifact as the actor, primary or secondary as the student chose, and the student returns to step 3 of the normal flow.
- **3b. A business rule the student needs is not among her team's business rules**
  - 3b1. The student creates the business rule through UC-ART-create-artifact: Create a requirement artifact.
  - 3b2. The system adds the new business rule to this use case's business rules, and the student returns to step 3 of the normal flow.
- **4a. Input validation rule violation**
  - 4a1. The system alerts the student that an input validation rule is violated and displays the nature and location of the error.
  - 4a2. The student corrects the mistake and returns to step 4 of the normal flow.
- **4b. Another requirement artifact of the team already holds an artifact key the student entered (the use case's own, or a new precondition's or postcondition's)**
  - 4b1. The system informs the student that the artifact key is in use and shows the artifact that holds it, by its artifact key and title. When the key she gave a new condition is held by a condition of the same type, the system offers to use that condition in place of the new one.
  - 4b2. The student either uses the existing condition (when offered), or opens the existing artifact, or chooses a different artifact key, and returns to step 4 of the normal flow.
- **5a. The system finds possible duplicates from the existing use cases**
  - 5a1. The system alerts the student that the use case she is trying to create already exists in the system.
  - 5a2. The student either chooses to correct the mistake and return to step 4 of the normal flow or chooses to terminate the use case.
- **8a. A teammate created an artifact with one of the student's artifact keys after her keys were validated**
  - 8a1. The system refuses to save the use case, informs the student that the artifact key is now in use, and shows the artifact that holds it, by its artifact key and title; nothing of the use case is saved.
  - 8a2. The student continues as in 4b2.

**Priority:** High
**Frequency of Use:** Varies by team and project phase; most frequent during active authoring and near deadlines.
**Business Rules:** BR-team-scoped-access, BR-role-based-access (team-scoped access control); BR-use-case-name-unique (a use case name is unique within the team's Use Cases document); BR-artifact-key-unique (unique, name-based artifact keys for the use case and its new conditions; extensions 4b and 8a); BR-use-case-actor-types (an actor is a stakeholder or an external system; exactly one primary actor); BR-use-case-business-rules (a business rule of the use case is a business rule of the team); BR-link-constraints (each actor and business rule is recorded as an artifact link); BR-use-case-condition-shared (preconditions and postconditions are shared requirement artifacts); BR-shared-condition-wording (a condition is reworded only on the condition itself).
**Associated Information:**

Details:
- use case Name
- Artifact key
- Primary and Secondary Actors
- Trigger
- Description
- Preconditions
- Postconditions
- Main Success Scenario/Normal Flow
- Extensions
- Priority
- Frequency of Use
- Business Rules
- Associated Information
- Assumptions
- Open Issues

Created By and Date Created are not entered: the system shows the authorship metadata it records (FR-HIS-authorship-metadata).

Name: required, unique within the team's Use Cases document (BR-use-case-name-unique), and at most 1,000 characters; a longer one is an input validation rule violation (extension 4a).

Frequency of Use, Associated Information, Assumptions, and Open Issues: each is optional and belongs to this use case alone. Frequency of Use is one line of plain text, at most 255 characters; a longer one is an input validation rule violation (extension 4a). Associated Information, Assumptions, and Open Issues are each rich text, so that they can hold lists. Associated Information holds the detail the steps refer to, such as validation, duplication detection, and notification rules. Assumptions holds only what this use case takes to be true; an assumption the whole project relies on is an assumption or business assumption in its home document section, and this use case cites it by its artifact key.

Actors: the student chooses exactly one primary actor and zero or more secondary actors from her team's stakeholders and external systems (BR-use-case-actor-types). Choosing any other requirement artifact as an actor, leaving out the primary actor, or choosing one actor as both the primary actor and a secondary actor is an input validation rule violation (extension 4a). On save, the system records the primary actor as a PRIMARY_ACTOR artifact link and each secondary actor as a SECONDARY_ACTOR artifact link from the new use case to the actor (BR-link-constraints).

New actors: as the student types an actor's name, the system offers her team's matching stakeholders and external systems before it lets her create a new one, so that an actor such as "Email Service" is not entered twice. A new actor is created through UC-ART-create-artifact (extension 3a): the system stores it in its home list in the Vision and Scope document, with its artifact key, as soon as she confirms it. That creation is independent of this use case, so the actor stays in the team's requirements graph even if she cancels this use case. Saving the use case only links an actor; it never creates one.

Business rules: the student chooses zero or more of her team's business rules that this use case must conform to (BR-use-case-business-rules). As she types a rule's artifact key or wording, the system offers her team's matching business rules before it lets her create a new one, so that a rule is not entered twice. Choosing any other requirement artifact is an input validation rule violation (extension 4a). On save, the system records each chosen business rule as a CONSTRAINS artifact link from the business rule to the new use case (BR-link-constraints). A new business rule is created through UC-ART-create-artifact (extension 3b): the system stores it in its home list in the Business Rules document, with its artifact key, as soon as she confirms it, and it stays even if she cancels this use case. Saving the use case only links a business rule; it never creates one.

Preconditions and postconditions: for each one, the student either chooses an existing precondition or postcondition of her team or enters a new one (BR-use-case-condition-shared). When choosing, the system offers the team's existing conditions of the matching type before the student types a new one, so that a condition such as "The user is authenticated." is not entered twice. On save, the system stores each new one as a requirement artifact of type `PRECONDITION` or `POSTCONDITION`, set by the list it was entered in rather than by the student, with the artifact key the student gave it (see "Artifact keys" below). The use case keeps its preconditions and postconditions in the order the student gives them and displays them numbered by that order (PRE-1, PRE-2, …; POST-1, POST-2, …); the numbering belongs to this use case, while each condition keeps its own artifact key. A precondition's artifact key uses the prefix `PRE` and a postcondition's `POST`. A slug starts with a letter, so a key such as `PRE-student-logged-in` is never confused with the use case's own PRE-n and POST-n numbering. A chosen condition is linked with its wording as it is: the student cannot reword it through this use case (BR-shared-condition-wording), and the system ignores any wording a save sends with a chosen condition, so its stored wording stands.

Artifact keys: the use case and each new precondition or postcondition get an artifact key, chosen according to the "Artifact key rules" of UC-ART-create-artifact: the student writes the slug or asks the system to suggest one, and keeps or changes it. The use case's suggestion is based on its name and description (for example, a use case named "Submit a weekly activity report" might be suggested `UC-submit-report`). A new condition's key is entered on the row where the student enters the condition, and its suggestion is based on the condition's wording. A condition chosen from the team's existing ones keeps its artifact key, which is shown read-only. A missing key, a key that breaks the slug format, or the same key given to two new conditions is an input validation rule violation (extension 4a).

Duplication detection rules: use case name must be unique

Notification: None — routine authoring changes are not notified (FR-NOT-suppress-routine); saved changes propagate to connected teammates in real time (UC-COL-collaborative-edit).

The student shall be able to cancel the use case at any time prior to submitting it.

**Related Use Cases:** The student may first choose to UC-DOC-view-use-cases-document: View the Use Cases document but cannot find the use case, then decide to create one. UC-ART-create-artifact: Create a requirement artifact (creating an actor or a business rule that does not exist yet, extensions 3a and 3b).
**Assumptions:**
**Open Issues:**

### **UC-DOC-edit-use-case: The student edits a use case**

**UC ID and Name:** UC-DOC-edit-use-case: Edit a use case
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:**
**Trigger:** The student indicates to edit the details of an existing use case.
**Description:** The student wants to edit the details of an existing use case so that the use case remains accurate and up-to-date.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team that owns the Use Cases document.
- PRE-3. The document is not locked for review.

**Postconditions:**
- POST-1. Changes made to the use case are stored in the system.
- POST-2. The system records authorship metadata (e.g., last-modified timestamp and editor identity).

**Main Success Scenario:**
1. The student indicates to change the details of an existing use case.
2. The student views the details of this use case through UC-DOC-view-use-case: View a use case.
3. The student chooses to change the details of this use case.
4. The system acquires an exclusive lock on this use case for the student.
5. The system asks the student to make changes to this use case where allowed according to the "Details" defined in the Associated Information and the "Security/access concerns" defined in the business rules of this use case.
6. The student makes changes to this use case until she confirms that she has finished changing.
7. The system validates the student's changes and alerts warning messages according to the "Details" defined in the Associated Information of this use case.
8. The student acknowledges the warnings and chooses to continue.
9. The system displays the updated details of this use case and alerts the student to confirm the change.
10. The student either confirms the change (continues the normal flow) or chooses to continue to change the details (return to step 6).
11. The system saves the changes, carries out the effect of change according to the "Details" defined in the Associated Information of this use case, renews the student's lock on the use case (BR-lock-expiry), and informs the student that this use case has been changed.
12. The student either continues changing this use case (returns to step 6) or finishes editing it, by saying so or by leaving it.
13. The system releases the lock on the use case.
14. Use case ends.

**Extensions:**
- **4a. use case already locked by another team member**
  - 4a1. The system alerts the student that another team member is currently editing this use case and does not grant the lock.
  - 4a2. The student either waits and returns to step 3 of the normal flow or chooses to terminate the use case.
- **6a. The student finishes editing, or tries to navigate away from the use case, with unsaved changes**
  - 6a1. The system asks the student whether to save or abandon the changes, and does not let the student leave or release the lock until the student chooses. If the student no longer holds the lock (for example, it expired: extension 11a), a save would be refused, so the system offers only to abandon or to stay.
  - 6a2. The student either chooses to save (continues at step 7, and leaves after step 13), chooses to abandon (the system discards the unsaved changes, releases the lock on the use case, and ends the use case), or chooses to stay (returns to step 6).
- **6b. The student wants to reword a precondition or postcondition already saved in this use case**
  - 6b1. The system displays the condition read-only and lists the other use cases that reference it, if any (BR-shared-condition-wording).
  - 6b2. The student either rewords the condition for every use case that references it through UC-ART-edit-artifact: Edit a requirement artifact, or asks the system to replace it in this use case with a separate copy.
  - 6b3. If the student asked for a copy, the system replaces the condition in this use case, at the same position, with a new condition carrying the same wording, which the student may then reword and which only this use case references; the original condition is unchanged and stays in the team's requirements graph.
  - 6b4. The student returns to step 6 of the normal flow.
- **6c. An actor the student needs is not among her team's stakeholders and external systems**
  - 6c1. The student creates the actor through UC-ART-create-artifact: Create a requirement artifact, choosing stakeholder or external system as its type.
  - 6c2. The system selects the new artifact as the actor, primary or secondary as the student chose, and the student returns to step 6 of the normal flow.
- **6d. A business rule the student needs is not among her team's business rules**
  - 6d1. The student creates the business rule through UC-ART-create-artifact: Create a requirement artifact.
  - 6d2. The system adds the new business rule to this use case's business rules, and the student returns to step 6 of the normal flow.
- **7a. Input validation rule violation**
  - 7a1. The system alerts the student that an input validation rule is violated and displays the nature and location of the error.
  - 7a2. The student corrects the mistake and returns to step 7 of the normal flow.
- **7b. Another requirement artifact of the team already holds an artifact key the student entered (the use case's renamed key, or a new precondition's or postcondition's)**
  - 7b1. The system informs the student that the artifact key is in use and shows the artifact that holds it, by its artifact key and title. When the key she gave a new condition is held by a condition of the same type, the system offers to use that condition in place of the new one.
  - 7b2. The student either uses the existing condition (when offered), or chooses a different artifact key, or, for the use case's own key, keeps the current one, and returns to step 7 of the normal flow.
- **11a. The student's lock on the use case expired before the save (BR-lock-expiry)**
  - 11a1. The system refuses to save, tells the student that the lock expired and the changes were not saved, and keeps the unsaved changes on screen so the student can copy them. Nothing is saved when a lock expires.
  - 11a2. The student reopens the use case and returns to step 3, which takes a new lock and loads the use case's current content.
- **11b. A teammate gave another requirement artifact one of the student's new artifact keys after her keys were validated**
  - 11b1. The system refuses to save, informs the student that the artifact key is now in use, and shows the artifact that holds it, by its artifact key and title; nothing of the change is saved, and the student keeps her lock.
  - 11b2. The student continues as in 7b2.

**Priority:** High
**Frequency of Use:** Varies by team and project phase; most frequent during active authoring and near deadlines.
**Business Rules:** BR-team-scoped-access, BR-role-based-access (team-scoped access control); BR-edit-lock-required (editing a use case requires an exclusive lock); BR-lock-expiry (an edit lock expires after a configurable interval and is released automatically); BR-artifact-key-unique (a renamed or new artifact key stays unique within the team; extensions 7b and 11b); BR-use-case-actor-types (an actor is a stakeholder or an external system; exactly one primary actor); BR-use-case-business-rules (a business rule of the use case is a business rule of the team); BR-link-constraints (each actor and business rule is recorded as an artifact link); BR-use-case-condition-shared (preconditions and postconditions are shared requirement artifacts); BR-shared-condition-wording (a condition is reworded only on the condition itself).
**Associated Information:**

Details:
- use case Name
- Primary and Secondary Actors
- Trigger
- Description
- Preconditions
- Postconditions
- Main Success Scenario/Normal Flow
- Extensions
- Priority
- Frequency of Use
- Business Rules
- Associated Information
- Assumptions
- Open Issues

Actors: the same rules as UC-DOC-create-use-case apply. The use case keeps exactly one primary actor and zero or more secondary actors, each chosen from her team's stakeholders and external systems (BR-use-case-actor-types); choosing any other requirement artifact, leaving out the primary actor, or giving one actor both roles is an input validation rule violation (extension 7a). On save, the system adds a PRIMARY_ACTOR or SECONDARY_ACTOR artifact link for each actor the student added and deletes the link of each actor she removed. Removing an actor removes only the link; the stakeholder or external system stays in the team's requirements graph. A new actor is created as in UC-DOC-create-use-case (extension 6c): it is stored as soon as the student confirms it, independently of this use case, and stays even if she abandons her changes (6a) or her lock expires (11a).

Business rules: the same rules as UC-DOC-create-use-case apply. Choosing any requirement artifact other than a business rule of her team is an input validation rule violation (extension 7a). On save, the system adds a CONSTRAINS artifact link from each business rule the student added and deletes the link of each one she removed. Removing a business rule removes only the link; the business rule stays in its home in the Business Rules document. A new business rule is created as in UC-DOC-create-use-case (extension 6d): it is stored as soon as the student confirms it, independently of this use case, and stays even if she abandons her changes (6a) or her lock expires (11a).

Name: the same rules as UC-DOC-create-use-case apply; a name longer than 1,000 characters is an input validation rule violation (extension 7a).

Frequency of Use, Associated Information, Assumptions, and Open Issues: the same rules as UC-DOC-create-use-case apply, and the student may change or clear any of them. A Frequency of Use longer than 255 characters is an input validation rule violation (extension 7a).

Preconditions and postconditions: the student may add, remove, and reorder this use case's preconditions and postconditions. Adding one works as in UC-DOC-create-use-case: she chooses an existing condition of her team or enters a new one, and a new one is stored as a requirement artifact whose type the system sets (BR-use-case-condition-shared). Removing a condition from this use case only removes the reference; the condition stays in the team's requirements graph for other use cases to reuse, and is deleted only through UC-ART-delete-artifact: Delete a requirement artifact. The use case displays its conditions numbered by their order in this use case (PRE-1, PRE-2, …; POST-1, POST-2, …).

Rewording a condition: every precondition and postcondition already in this use case is read-only here, whether or not another use case references it (extension 6b; BR-shared-condition-wording). To change a condition's wording for this use case only, the student replaces it with a separate copy (6b3). A new condition the student has entered but not yet saved may be reworded freely until the save. The system ignores any wording a save sends with an existing condition and keeps the stored wording, so the rule holds even when the change does not come through the use case editor.

Artifact keys: a new condition gets its artifact key as in UC-DOC-create-use-case, and a missing key, a key that breaks the slug format, or the same key given to two new conditions is an input validation rule violation (extension 7a). The student may rename the use case's own artifact key here, as a deliberate rename: the slug follows the format and uniqueness rules of UC-ART-create-artifact (extensions 7a and 7b), she may ask the system to suggest one based on the use case's name and description, the prefix never changes, and before she confirms (step 9) the system reminds her that a mention of the old key written into free text is not updated. Artifact links are unaffected. A saved condition's artifact key is read-only here, like its wording, and is renamed on the condition itself through UC-ART-edit-artifact: Edit a requirement artifact.

Chaining use cases: a precondition and a postcondition are always separate artifacts, even when their wording matches. To record that another use case's postcondition is what makes one of this use case's preconditions true, the student links the postcondition to the precondition with an ENABLES artifact link through UC-LNK-create-link: Create a requirement artifact link (BR-link-constraints).

Notification: None — routine authoring changes are not notified (FR-NOT-suppress-routine); saved changes propagate to connected teammates in real time (UC-COL-collaborative-edit).

Saving and the lock: the student may save as often as she likes while she edits (steps 6 to 12). Each save renews her lock, which then expires the configured interval after that save (BR-lock-expiry), so a student who saves at least that often keeps the use case while she edits. A lock she holds without saving expires as before (extension 11a). Leaving the use case inside the application (selecting another use case, or going to another page) with no unsaved changes finishes the edit in step 12, and the system releases the lock (step 13), so a student who moves on does not keep teammates waiting for the lock to expire. With unsaved changes, extension 6a applies first.

Leaving and lock expiry: extension 6a covers leaving the use case inside the application. When the student closes the browser, or the browser or connection fails, no prompt can be shown and nothing is saved; the lock stays held until it expires (BR-lock-expiry), and the unsaved changes are lost. Nothing is saved when a lock expires (extension 11a).

The student shall be able to cancel the use case at any time prior to submitting it.

**Related Use Cases:** UC-ART-edit-artifact: Edit a requirement artifact (rewording a condition for every use case that references it); UC-ART-delete-artifact: Delete a requirement artifact (deleting a condition no use case needs); UC-LNK-create-link: Create a requirement artifact link (chaining a postcondition to a precondition with ENABLES); UC-ART-create-artifact: Create a requirement artifact (creating an actor or a business rule that does not exist yet, extensions 6c and 6d).
**Assumptions:**
**Open Issues:**

## **Requirement Artifacts**

### **UC-ART-find-artifacts: The student finds requirement artifacts**

**UC ID and Name:** UC-ART-find-artifacts: Find requirement artifacts
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:**
**Trigger:** The student indicates to find requirement artifacts.
**Description:** The student wants to find requirement artifacts by keyword, artifact type, and artifact key so that she can quickly locate relevant content.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team that owns the requirement artifacts.

**Postconditions:**
- POST-1. A list of matching requirement artifacts is returned and displayed to the student. It is possible that the list is empty.

**Main Success Scenario:**
1. The student indicates to find requirement artifacts.
2. The system asks the student to enter search values according to the "Search criteria" defined in the Associated Information of this use case.
3. The student enters one or more search values and confirms that she has finished entering.
4. The system finds all requirement artifacts that match the provided search criteria values.
5. The system displays the matching requirement artifacts according to the "Search results display strategy" and the "Sort criteria" defined in the Associated Information of this use case.
6. Use case ends.

**Extensions:**
- **4a. No matching requirement artifacts are found**
  - 4a1. The system alerts the student that no matching requirement artifacts are found.
  - 4a2. The student either chooses to UC-ART-create-artifact: create a requirement artifact or chooses to terminate the use case or chooses to return to step 2 of the normal flow.
- **5a. The student chooses to select a different set of properties to display the matching requirement artifacts**
  - 5a1. The system displays the current "Search results display strategy."
  - 5a2. The student enters a customized "Search results display strategy," confirms that she has finished entering, and returns to step 5 of the normal flow.
- **5b. The student chooses to re-sort the search results**
  - 5b1. The student re-sorts the search result according to the "Sort criteria" defined in the Associated Information of this use case and returns to step 5 of the normal flow.

**Priority:** High
**Frequency of Use:** Varies by team and project phase; most frequent during active authoring and near deadlines.
**Business Rules:** BR-team-scoped-access, BR-role-based-access (team-scoped access control).
**Associated Information:**

Search criteria (aka search fields, search attributes/properties, search details, searchable qualities):

| Search property name | Data type | Options | Validation rule | Security/access concerns | Reference to glossary |
| ---- | ---- | ---- | ---- | ---- | ---- |
| Keyword | String (free text) | — | Optional; trimmed; matched case-insensitively as a fuzzy match across the artifact's content and Artifact Key | Team-scoped (BR-team-scoped-access, BR-role-based-access) | Requirement Artifact |
| Artifact key | String | — | Optional; matched case-insensitively (e.g., FR-send-reminder-email, UC-submit-report) | Team-scoped (BR-team-scoped-access, BR-role-based-access) | Artifact Key |
| Artifact content | String (free text) | — | Optional; fuzzy match against the artifact's body content | Team-scoped (BR-team-scoped-access, BR-role-based-access) | Requirement Artifact |
| Type | Enumeration | The artifact types defined by the Artifact Type glossary term | Optional; must be one of the defined artifact types | Team-scoped (BR-team-scoped-access, BR-role-based-access) | Artifact Type |

All search properties are optional; the student may supply any combination, and the system returns the artifacts that match every supplied property. The system shall support fuzzy search.

Search results display strategy (specify which properties to display for each matching requirement artifact): Artifact Key, Type, a content excerpt, and last modified by and date.

Sort criteria: default ascending by Artifact Key; the student may re-sort by Type or by last-modified date.

**Related Use Cases:**
**Assumptions:**
**Open Issues:**

### **UC-ART-view-artifact: The student views a requirement artifact**

**UC ID and Name:** UC-ART-view-artifact: View a requirement artifact
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:**
**Trigger:** The student indicates to view the details of a requirement artifact.
**Description:** The student wants to view the details of a requirement artifact so that she can better understand the project requirements.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team that owns the requirement artifact.

**Postconditions:**
- POST-1. The details of the specified requirement artifact are displayed to the student.

**Main Success Scenario:**
1. The student indicates to view the details of a requirement artifact.
2. The student finds a list of requirement artifacts through UC-ART-find-artifacts: Find requirement artifacts.
3. The student views the list and chooses to view the details of one specific requirement artifact.
4. The system retrieves and displays the details of this requirement artifact according to the "Details" defined in the Associated Information and the "Security/access concerns" defined in the business rules of this use case.
5. The student views the details of this requirement artifact.
6. Use case ends.

**Extensions:**

**Priority:** High
**Frequency of Use:** Varies by team and project phase; most frequent during active authoring and near deadlines.
**Business Rules:** BR-team-scoped-access, BR-role-based-access (team-scoped access control).
**Associated Information:**
- Artifact key.
- Artifact type.
- Artifact content.
- Metadata: priority.
- Notes.
- All requirement artifact links belonging to this artifact.
- For a glossary term:
  - Term
  - Definition
  - Created by and date
  - Last modified by and date
- For a use case:
  - use case ID and Name
  - Author and Date Created
  - Primary and Secondary Actors
  - Trigger
  - Description
  - Preconditions
  - Postconditions
  - Main Success Scenario/Normal Flow
  - Extensions
  - Priority
  - Frequency of Use
  - Business Rules
  - Associated Information
  - Assumptions
  - Open Issues

**Related Use Cases:**
**Assumptions:**
**Open Issues:**

### **UC-ART-create-artifact: The student creates a requirement artifact**

**UC ID and Name:** UC-ART-create-artifact: Create a requirement artifact
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:**
**Trigger:** The student indicates to create a requirement artifact while editing a list-type document section, from the artifact catalog, or, for a use case's actor or business rule, while creating or editing that use case.
**Description:** The student wants to create a new requirement artifact (for example, a business objective, risk, or feature) and add it to the requirements graph. A requirement artifact is a first-class entity of the requirements graph, not a part of a document: she can create it while editing the list-type document section that is its home (UC-DOC-edit-document: Edit a section-based requirement document), which limits its type to the types that document section admits, or from the artifact catalog (UC-ART-find-artifacts: Find requirement artifacts), where she chooses its type. She can also create a use case's actor while creating or editing that use case (UC-DOC-create-use-case extension 3a, UC-DOC-edit-use-case extension 6c), where she chooses between stakeholder and external system, and a use case's business rule (UC-DOC-create-use-case extension 3b, UC-DOC-edit-use-case extension 6d), whose type is business rule. In every case the artifact is placed in its home document section (BR-artifact-home) and stored as soon as she confirms it.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team that will own the requirement artifact.
- PRE-3. The artifact's home document is not locked for review.

**Postconditions:**
- POST-1. The new requirement artifact is stored in the system with its artifact key.
- POST-2. The artifact appears in the requirements graph.
- POST-3. The artifact appears at the end of its home document section's list.
- POST-4. The system records authorship metadata (e.g., last-modified timestamp and editor identity).

**Main Success Scenario:**
1. The student indicates to create a requirement artifact.
2. The system asks the student to enter the details of the new artifact according to the "Details" defined in the Associated Information of this use case, offering the artifact types according to the "Type and home" defined in the Associated Information of this use case, and offering to suggest an artifact key according to the "Artifact key rules" defined in the Associated Information of this use case.
3. The student enters the details of this new requirement artifact, including its artifact key, which she writes herself or asks the system to suggest and then keeps or changes, and confirms that she has finished.
4. The system validates the student's inputs according to the "Details" defined in the Associated Information of this use case.
5. The system checks whether an artifact of the same type with similar content already exists, according to the "Duplication detection rules" defined in the Associated Information of this use case.
6. The system displays the details of the new requirement artifact and asks the student to confirm the creation.
7. The student either confirms the creation (continues the normal flow) or chooses to modify the details (returns to step 3).
8. The system stores the new requirement artifact with its artifact key, adds it to the requirements graph, and appends it to the end of its home document section's list.
9. The system displays the new requirement artifact with its artifact key and informs the student that it has been created.
10. Use case ends.

**Extensions:**
- **4a. Input validation rule violation**
  - 4a1. The system alerts the student that an input validation rule is violated and displays the nature and location of the error.
  - 4a2. The student corrects the mistake and returns to step 4 of the normal flow.
- **4b. Another requirement artifact of the team already holds the artifact key**
  - 4b1. The system informs the student that the artifact key is in use and shows the artifact that holds it, by its artifact key and title, as a possible duplicate.
  - 4b2. The student either opens the existing artifact instead of creating a new one, or chooses a different artifact key and returns to step 4 of the normal flow.
- **5a. The system finds a possible duplicate (an existing artifact of the same type with similar content)**
  - 5a1. The system warns the student and shows the possible duplicate(s).
  - 5a2. The student may open the existing artifact instead of creating a new one, revise her input and return to step 4, or proceed with the creation if the new artifact is genuinely distinct (continue at step 6). The warning is advisory and does not block creation.
- **8a. The artifact's home document was locked for review after the student began**
  - 8a1. The system refuses to create the artifact and informs the student that its home document is locked for review.
  - 8a2. The use case terminates.
- **8b. The artifact's home document has not been created for the team yet**
  - 8b1. The system refuses to create the artifact, names the home document (for example, the Software Requirements Specification), and informs the student that the course admin creates the team's documents (UC-TPL-provision-documents).
  - 8b2. The use case terminates.
- **8c. A teammate created an artifact with the same artifact key after the student's key was validated**
  - 8c1. The system refuses to create the artifact, informs the student that the artifact key is now in use, and shows the artifact that holds it, by its artifact key and title.
  - 8c2. The student either opens the existing artifact instead of creating a new one, or chooses a different artifact key and returns to step 4 of the normal flow.

**Priority:** High
**Frequency of Use:** Varies by team and project phase; most frequent during active authoring and near deadlines.
**Business Rules:** BR-team-scoped-access, BR-role-based-access (team-scoped access control); BR-artifact-key-unique (unique, name-based artifact key; extensions 4b and 8c); BR-artifact-home (the artifact type determines its home document section; created from a document section, the type is one that document section admits); BR-review-lock (nothing is added to a document locked for review, extension 8a); BR-use-case-actor-types (created as a use case's actor, the type is stakeholder or external system); BR-use-case-business-rules (created as a use case's business rule, the type is business rule).
**Associated Information:**

Details:

| Property name | Data type | Editability | Validation rule | Effect of change | Reference to glossary |
| ---- | ---- | ---- | ---- | ---- | ---- |
| Requirement artifact type | `RequirementArtifactType` | Set once, at creation | A type with a document section home; created from a document section, one of the types that document section admits (BR-artifact-home) | None; the type cannot be changed later |  |
| Title | String | Yes | Required. At most 1,000 characters (extension 4a) | None |  |
| Artifact key | String: `<PREFIX>-<slug>` | The slug is set at creation and later changed only by a deliberate rename (UC-ART-edit-artifact); the prefix never changes | Required. The prefix is the one the type sets. The slug is lowercase letters, digits, and single hyphens, starts with a letter, and is at most 40 characters (extension 4a). No other requirement artifact of the team holds the key (BR-artifact-key-unique; extensions 4b and 8c) | None | Artifact Key |
| Home | document section | Set at creation from the type; never changes | The type's one home document section (BR-artifact-home) | The artifact is appended to the end of that document section's list |  |
| Content | String | Yes | Required (extension 4a) | None |  |
| Links |  |  |  |  |  |
| Metadata: priority |  |  |  |  |  |
| Notes |  |  |  |  |  |

*Column "Effect of change" shows consequences of modification other than saving.*

Type and home:
- Created from a list-type document section: the student chooses among only the types that document section admits, and no choice is offered when it admits one. That document section is the artifact's home.
- Created from the artifact catalog (and, in a future release, from the requirements graph view): the student chooses the type among the types that have a document section home. The type determines the home through the artifact type → authoring home table in the SRS's [Business Domain Model](software-requirements-specification.md#business-domain-model); every type has exactly one, so the student never chooses a home.
- Created as a use case's actor: the student chooses between stakeholder and external system, the only types an actor may have (BR-use-case-actor-types), and the type determines the home as it does from the artifact catalog. As from the artifact catalog, the creation takes no lock on the home document section. It is not part of the use case's save; the use case then links the new artifact as its actor.
- Created as a use case's business rule: the type is business rule, which the student does not choose (BR-use-case-business-rules), and its home is the Business Rules document. As for an actor, the creation takes no lock on the home document section and is not part of the use case's save; the use case then links the new artifact as one of its business rules.
- Artifacts with no document section home (glossary terms, use cases, preconditions, postconditions) are created through their own use cases, not this one.

Artifact key rules:
- Suggestion: once the student has entered a title or content, she may ask the system to suggest an artifact key. The system then asks the LLM service for a slug that names the artifact's concept, based on both (for example, a functional requirement whose content says the system lets the client export project data as a CSV file might be suggested `FR-export-csv`). The system suggests a key only when she asks; it does not suggest one on its own as she types, and it does not change the slug when she later edits the title or content. A suggestion replaces the slug she has entered so far. It is a starting point; the student may keep it or write her own. An artifact key is an identifier, not requirement content, so suggesting one is not the authoring that RAM's Socratic assistants leave to the student. The suggestion is always on: it is not an assistant, so FR-AI-enablement does not apply and an instructor cannot turn it off for a course section. While the LLM service is unavailable (FR-AI-degradation), the system suggests nothing and the student names the artifact herself; a key is required either way (extension 4a).
- Availability: when a suggestion appears and whenever the student changes the slug, the system tells her whether another requirement artifact of her team already holds the key, naming that artifact by its artifact key and title. This early answer is a convenience; the decisive checks are the validation in step 4 (extension 4b) and the storing in step 8 (extension 8c), since a teammate can take the key in between.
- No silent renaming: the system never makes a key unique by changing it on the student's behalf (for example by appending a number). When a key is taken, the student chooses another name, because the collision may mean the artifact already exists.
- Every artifact key is chosen this way: these rules also apply to a glossary term (UC-GLO-create-term), a use case, and a new precondition or postcondition (UC-DOC-create-use-case, UC-DOC-edit-use-case), each of which states what its suggestion is based on.

Duplication detection rules: Advisory only — the system warns when an artifact of the same type has similar content (fuzzy match) but does not block creation; the student decides whether to proceed, revise, or open the existing artifact. In the MVP, "similar content" means an artifact of the same type whose title contains the new title, ignoring letter case.

Notification: None — routine authoring changes are not notified (FR-NOT-suppress-routine); saved changes propagate to connected teammates in real time (UC-COL-collaborative-edit).

The student shall be able to cancel the use case at any time prior to submitting it.

**Related Use Cases:** The student may first choose to UC-ART-find-artifacts: Find requirement artifacts but cannot find any, then decide to create one. UC-DOC-edit-document: Edit a section-based requirement document (creating an item while editing its home document section). UC-DOC-create-use-case: Create a use case and UC-DOC-edit-use-case: Edit a use case (creating a use case's actor or business rule).
**Assumptions:**
**Open Issues:**

### **UC-ART-promote-selection: The student creates a requirement artifact from document content (promote selection)**

**UC ID and Name:** UC-ART-promote-selection: Create a requirement artifact from document content (promote selection)
**Status:** Tabled — future release

The student selects text within a requirement document and promotes it to a structured requirement artifact of a chosen type, enabling traceability, navigation, and consistent reuse across documents.

For the MVP, the "Promote Selection to requirement artifact" use case is tabled.

Reason:
Core requirement artifacts (e.g., business objectives, risks, features, functional requirements) are created explicitly through structured Create \<Artifact Type\> actions, not written as free text. Since students do not author these elements in unstructured prose, promotion provides limited value in the MVP.

Note:
This use case may be revisited in future versions if free-text authoring or refactoring workflows are introduced.

### **UC-ART-edit-artifact: The student edits a requirement artifact**

**UC ID and Name:** UC-ART-edit-artifact: Edit a requirement artifact
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:**
**Trigger:** The student indicates to edit the details of an existing requirement artifact.
**Description:** The student wants to edit the details of an existing requirement artifact so that the requirements model remains accurate and up-to-date.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team that owns the requirement artifact.
- PRE-3. The requirement artifact is not locked for review.

**Postconditions:**
- POST-1. Changes made to the requirement artifact are stored in the system.
- POST-2. The system records authorship metadata (e.g., last-modified timestamp and editor identity).

**Main Success Scenario:**
1. The student indicates to change the details of an existing requirement artifact.
2. The student views the details of this requirement artifact through UC-ART-view-artifact: View a requirement artifact.
3. The student chooses to change the details of this requirement artifact.
4. The system asks the student to make changes to this requirement artifact where allowed according to the "Details" defined in the Associated Information and the "Security/access concerns" defined in the business rules of this use case.
5. The student makes changes to this requirement artifact until she confirms that she has finished changing.
6. The system validates the student's changes and alerts warning messages according to the "Details" defined in the Associated Information of this use case.
7. The student acknowledges the warnings and chooses to continue.
8. The system displays the updated details of this requirement artifact and alerts the student to confirm the change.
9. The student either confirms the change (continues the normal flow) or chooses to continue to change the details (return to step 5).
10. The system saves the changes, carries out the effect of change according to the "Details" defined in the Associated Information of this use case, and informs the student that this requirement artifact has been changed.
11. Use case ends.

**Extensions:**
- **6a. Input validation rule violation**
  - 6a1. The system alerts the student that an input validation rule is violated and displays the nature and location of the error.
  - 6a2. The student corrects the mistake and returns to step 6 of the normal flow.
- **6b. The student renamed the artifact key to one another requirement artifact of the team already holds**
  - 6b1. The system informs the student that the artifact key is in use and shows the artifact that holds it, by its artifact key and title.
  - 6b2. The student chooses a different artifact key or keeps the current one, and returns to step 6 of the normal flow.
- **10a. Another team member saved a change to this requirement artifact after the student began changing it**
  - 10a1. The system refuses to save the student's changes, informs the student that the requirement artifact was changed by someone else, and displays its current details.
  - 10a2. The student reapplies any changes still needed and returns to step 5 of the normal flow, or abandons the edit.
- **10b. A teammate gave another requirement artifact the new artifact key after the student's key was validated**
  - 10b1. The system refuses to save the student's changes, informs the student that the artifact key is now in use, and shows the artifact that holds it, by its artifact key and title.
  - 10b2. The student chooses a different artifact key or keeps the current one, and returns to step 6 of the normal flow.

**Priority:** High
**Frequency of Use:** Varies by team and project phase; most frequent during active authoring and near deadlines.
**Business Rules:** BR-team-scoped-access, BR-role-based-access (team-scoped access control); BR-artifact-home (the artifact's type never changes, and each type has one home, so an artifact never moves); BR-artifact-key-unique (a renamed artifact key stays unique within the team; extensions 6b and 10b); BR-edit-lock-required (a requirement artifact is protected by versioning, not by a lock; extension 10a).
**Associated Information:**

Details:

| Property name | Data type | Editability | Validation rule | Effect of change | Warning | Reference to glossary |
| ---- | ---- | ---- | ---- | ---- | ---- | ---- |
| Requirement artifact type |  | No; set once, at creation (BR-artifact-home) |  |  |  |  |
| Artifact key | String: `<PREFIX>-<slug>` | The slug only, as a deliberate rename; the prefix never changes | As in UC-ART-create-artifact: the slug format (extension 6a) and uniqueness within the team (BR-artifact-key-unique; extensions 6b and 10b) | Artifact links are unaffected, because they connect artifacts, not keys. A mention of the old key written into free text (a document section, a use case's Associated Information) is not updated | A rename is meant for when the artifact's concept itself is renamed; the system reminds the student that mentions of the old key in free text keep the old key | Artifact Key |
| Title | String | Yes | As in UC-ART-create-artifact: required, at most 1,000 characters (extension 6a) | None |  |  |
| Content | String | Yes | Required (extension 6a) | None |  |  |
| Notes |  | Yes |  |  |  |  |
| Metadata: priority |  | Yes |  |  |  |  |

*Column "Effect of change" shows consequences of modification other than saving.*

Notification: None — routine authoring changes are not notified (FR-NOT-suppress-routine); saved changes propagate to connected teammates in real time (UC-COL-collaborative-edit).

The student shall be able to cancel the use case at any time prior to submitting it.

**Related Use Cases:**
**Assumptions:**
**Open Issues:**

### **UC-ART-delete-artifact: The student deletes a requirement artifact**

**UC ID and Name:** UC-ART-delete-artifact: Delete a requirement artifact
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:**
**Trigger:** The student indicates to delete an existing requirement artifact.
**Description:** The student wants to delete an existing requirement artifact so that this artifact is no longer needed.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team that owns the requirement artifact.
- PRE-3. The requirement artifact's home document is not locked for review.

**Postconditions:**
- POST-1. The requirement artifact is deleted from the system according to the "Deletion strategy" defined in the Associated Information of this use case.

**Main Success Scenario:**
1. The student indicates to delete an existing requirement artifact.
2. The student views the details of this requirement artifact through UC-ART-view-artifact: View a requirement artifact.
3. The student chooses to delete this requirement artifact.
4. The system validates that the deletion can be carried out according to the "Referring objects handling strategy" defined in the Associated Information of this use case.
5. The system alerts the student of the consequences of this deletion according to the "Referring objects handling strategy" defined in the Associated Information of this use case, warns the student about the deletion, and asks the student to confirm.
6. The student confirms the deletion.
7. The system deletes the requirement artifact according to the "Deletion strategy" and the "Referring objects handling strategy" defined in the Associated Information of this use case and alerts the student that this requirement artifact has been deleted.
8. Use case ends.

**Extensions:**
- **4a. Data integrity and deletion rule violation**
  - 4a1. The system alerts the student that a deletion rule is violated and displays the nature of the violation.
  - 4a2. The system prompts possible actions to resolve the violation.
  - 4a3. use case terminates.
- **7a. Another team member saved a change to this requirement artifact after the student viewed it**
  - 7a1. The system refuses the deletion, informs the student that the requirement artifact was changed by someone else, and displays its current details.
  - 7a2. The student either returns to step 3 of the normal flow to delete the current version or abandons the deletion.

**Priority:** High
**Frequency of Use:** Varies by team and project phase; most frequent during active authoring and near deadlines.
**Business Rules:** BR-team-scoped-access, BR-role-based-access (team-scoped access control); BR-deletion-integrity (a referenced artifact cannot be deleted; deletion is physical); BR-review-lock (PRE-3); BR-edit-lock-required (a requirement artifact is protected by versioning, not by a lock; extension 7a); BR-section-artifact-removal (removing an item from a list-type document section deletes it by this use case's strategies).
**Associated Information:**

Deletion strategy:
- Physical delete: the requirement artifact is permanently removed from the database and cannot be recovered. Its comment threads are removed with it.
- Its artifact key becomes free for a new requirement artifact to use (BR-deletion-integrity).

Referring objects handling strategy:
- Deletion is blocked if the requirement artifact is referenced by any requirement artifact, for example a stakeholder that a use case names as its actor.
- The student must remove or update references via other use cases before retrying deletion.

Notification: None — routine authoring changes are not notified (FR-NOT-suppress-routine); saved changes propagate to connected teammates in real time (UC-COL-collaborative-edit).

The student shall be able to cancel the use case at any time prior to submitting it.

**Related Use Cases:** The student may first choose to UC-ART-view-artifact: View a requirement artifact, then decide to delete one.
**Assumptions:**
**Open Issues:**

## **Artifact Links and Tracing**

### **UC-LNK-view-links: The student views requirement artifact links**

**UC ID and Name:** UC-LNK-view-links: View requirement artifact links
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:**
**Trigger:** The student indicates to view the artifact links of a requirement artifact.
**Description:** The student wants to view all the relationships of a requirement artifact so that she can better understand its upstream and downstream links.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team that owns the requirement artifact.

**Postconditions:**
- POST-1. The artifact's relationships are displayed to the student.

**Main Success Scenario:**
1. The student indicates to view the links of a requirement artifact.
2. The student finds a list of requirement artifacts through UC-ART-find-artifacts: Find requirement artifacts.
3. The student views the list and chooses to view the links of one specific requirement artifact.
4. The system retrieves and displays the links of this requirement artifact according to the "Details" defined in the Associated Information and the "Security/access concerns" defined in the business rules of this use case.
5. The student views the links.
6. Use case ends.

**Extensions:**
- **5a. The student expands a displayed artifact to see its further links**
  - 5a1. The student selects a related artifact shown in step 4 and chooses to expand it.
  - 5a2. The system retrieves and displays that artifact's links one additional hop out (lazy expansion), grouped by relationship type and with directionality indicated as in step 4, and returns to step 5.
  - 5a3. The system does not re-expand an artifact already shown in the current view, so traversal stays finite even when the graph contains cycles; the student may keep expanding to any depth. For an ordered, end-to-end path along abstraction levels (rather than free exploration), the student uses UC-LNK-trace-requirement: Trace a requirement across levels.

**Priority:** High
**Frequency of Use:** Varies by team and project phase; most frequent during active authoring and near deadlines.
**Business Rules:** BR-team-scoped-access, BR-role-based-access (team-scoped access control).
**Associated Information:**
- Each link shall include the relationship type and the related requirement artifact.
- The system shall group upstream and downstream artifacts by relationship type.
- Relationships may be shown in list or simple graph form in the MVP.
- Directionality (upstream vs downstream) must be clearly indicated.
- The default view shows one hop (the artifact's immediate links). The student may expand any displayed artifact one hop at a time and may keep expanding to any depth — it is a graph, so multi-hop traversal is not artificially capped. The system loads each hop on demand (lazy expansion) rather than eagerly loading the whole graph, keeping the view responsive as it grows.
- An artifact already shown is not expanded again within the same view, so cycles do not cause loops or duplicate nodes and the displayed set stays finite.

**Related Use Cases:** UC-LNK-trace-requirement: Trace a requirement across levels — for an ordered, end-to-end path along abstraction levels rather than free local exploration.
**Assumptions:**
**Open Issues:**

### **UC-LNK-view-link: The student views a requirement artifact link**

**UC ID and Name:** UC-LNK-view-link: View a requirement artifact link
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:**
**Trigger:** The student indicates to view the details of an artifact link.
**Description:** The student wants to view the details of a single artifact link so that she can understand the type and direction of the relationship between the two connected requirement artifacts and navigate from one to the other.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team that owns the requirement artifact.

**Postconditions:**
- POST-1. The details of the specified link are displayed to the student.

**Main Success Scenario:**
1. The student indicates to view the details of a requirement artifact link.
2. The student finds a list of links through UC-LNK-view-links: View requirement artifact links.
3. The student views the list and chooses to view the details of one specific link.
4. The system retrieves and displays the details of this link according to the "Details" defined in the Associated Information and the "Security/access concerns" defined in the business rules of this use case.
5. The student views the details of this link.
6. Use case ends.

**Extensions:**

**Priority:** High
**Frequency of Use:** Varies by team and project phase; most frequent during active authoring and near deadlines.
**Business Rules:** BR-team-scoped-access, BR-role-based-access (team-scoped access control).
**Associated Information:**

Details:
- relationship type
- the related requirement artifact
- notes
- created by and date
- last modified by and date

Relationships may be shown in list or simple graph form in the MVP.

Directionality (upstream vs downstream) must be clearly indicated.

**Related Use Cases:** UC-LNK-view-links: View requirement artifact links; UC-LNK-trace-requirement: Trace a requirement across levels.
**Assumptions:**
**Open Issues:**

### **UC-LNK-create-link: The student creates a requirement artifact link**

**UC ID and Name:** UC-LNK-create-link: Create a requirement artifact link
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:**
**Trigger:** The student indicates to create a requirement artifact link between two requirement artifacts.
**Description:** The student wants to create a requirement artifact link (e.g., DERIVES_FROM / REALIZES / REFERENCES) between two requirement artifacts so that the relationship between requirement artifacts can be recorded and managed.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team that owns both requirement artifacts.
- PRE-3. The requirement artifacts are not locked for review.

**Postconditions:**
- POST-1. The new artifact link is stored in the system.
- POST-2. The system records authorship metadata (e.g., last-modified timestamp and editor identity).

**Main Success Scenario:**
1. The student indicates to create a requirement artifact link between two requirement artifacts.
2. The student views the details of one requirement artifact through UC-ART-view-artifact: View a requirement artifact.
3. The student chooses to create a requirement artifact link for this artifact.
4. The system prompts the student to select:
   - a target artifact
   - a relationship type (e.g., DERIVES_FROM, REALIZES, REFERENCES)
5. The student enters the optional link notes and confirms.
6. The system validates the relationship (e.g., allowed link type, no self-linking).
7. The system saves the new link and informs the student that this link has been created.
8. Use case ends.

**Extensions:**
- **6a. Input validation rule violation**
  - 6a1. The system alerts the student that the selected relationship is not allowed between the chosen artifact types.
  - 6a2. The student corrects the mistake and returns to step 4 of the normal flow.
- **6b. The system finds possible duplicates from the existing links**
  - 6b1. The system alerts the student that the link she is trying to create already exists in the system.
  - 6b2. The student either chooses to correct the mistake and return to step 4 of the normal flow or chooses to terminate the use case.

**Priority:** High
**Frequency of Use:** Varies by team and project phase; most frequent during active authoring and near deadlines.
**Business Rules:** BR-team-scoped-access, BR-role-based-access (team-scoped access control); BR-link-constraints (link uniqueness, no self-linking, allowed link types only).
**Associated Information:**

Link Types:
- DERIVES_FROM
- REALIZES
- REFERENCES
- IMPACTS
- CONSTRAINS
- MITIGATES
- MOTIVATES
- ENABLES
- PRIMARY_ACTOR
- SECONDARY_ACTOR

The system validates the selected (source type, link type, target type) combination against the link-type compatibility matrix defined under BR-link-constraints in [business-rules.md](business-rules.md) (step 6; extension 6a handles a violation).

Optionally, the student can enter a note for this link.

Duplication detection rules: Source, target artifact, and link type must be unique

Notification: None — routine authoring changes are not notified (FR-NOT-suppress-routine); saved changes propagate to connected teammates in real time (UC-COL-collaborative-edit).

The student shall be able to cancel the use case at any time prior to submitting it.

**Related Use Cases:**
**Assumptions:**
**Open Issues:**

### **UC-LNK-edit-link: The student edits a requirement artifact link**

**UC ID and Name:** UC-LNK-edit-link: Edit a requirement artifact link
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:**
**Trigger:** The student indicates to edit a requirement artifact link between two requirement artifacts.
**Description:** The student wants to edit an existing requirement artifact link between two requirement artifacts so that the relationship between requirement artifacts can be updated.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team that owns both requirement artifacts.
- PRE-3. The requirement artifacts are not locked for review.

**Postconditions:**
- POST-1. The updated artifact link is stored in the system.
- POST-2. The system records authorship metadata (e.g., last-modified timestamp and editor identity).

**Main Success Scenario:**
1. The student indicates to change the details of an existing link.
2. The student views the details of this link through UC-LNK-view-link: View a requirement artifact link.
3. The student chooses to change the details of this link.
4. The system asks the student to make changes to this link where allowed according to the "Details" defined in the Associated Information and the "Security/access concerns" defined in the business rules of this use case.
5. The student makes changes to this link until she confirms that she has finished changing.
6. The system validates the student's changes and alerts warning messages according to the "Details" defined in the Associated Information of this use case.
7. The student acknowledges the warnings and chooses to continue.
8. The system displays the updated details of this link and alerts the student to confirm the change.
9. The student either confirms the change (continues the normal flow) or chooses to continue to change the details (return to step 5).
10. The system saves the changes, carries out the effect of change according to the "Details" defined in the Associated Information of this use case, and informs the student that this link has been changed.
11. Use case ends.

**Extensions:**
- **6a. Input validation rule violation**
  - 6a1. The system alerts the student that the selected relationship is not allowed between the chosen artifact types.
  - 6a2. The student corrects the mistake and returns to step 4 of the normal flow.
- **6b. The system finds possible duplicates from the existing links**
  - 6b1. The system alerts the student that the updated link would duplicate an existing link.
  - 6b2. The student either chooses to correct the mistake and return to step 4 of the normal flow or chooses to terminate the use case.

**Priority:** High
**Frequency of Use:** Varies by team and project phase; most frequent during active authoring and near deadlines.
**Business Rules:** BR-team-scoped-access, BR-role-based-access (team-scoped access control); BR-link-constraints (link uniqueness, no self-linking, allowed link types only).
**Associated Information:**

The student may update the target artifact, link note, and link types:
- DERIVES_FROM
- REALIZES
- REFERENCES
- IMPACTS
- CONSTRAINS
- MITIGATES
- MOTIVATES
- ENABLES
- PRIMARY_ACTOR
- SECONDARY_ACTOR

A changed target artifact or link type is validated against the link-type compatibility matrix defined under BR-link-constraints in [business-rules.md](business-rules.md) (step 6; extension 6a handles a violation).

Duplication detection rules: Source, target artifact, and link type must be unique

Notification: None — routine authoring changes are not notified (FR-NOT-suppress-routine); saved changes propagate to connected teammates in real time (UC-COL-collaborative-edit).

The student shall be able to cancel the use case at any time prior to submitting it.

**Related Use Cases:**
**Assumptions:**
**Open Issues:**

### **UC-LNK-delete-link: The student deletes a requirement artifact link**

**UC ID and Name:** UC-LNK-delete-link: Delete a requirement artifact link
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:**
**Trigger:** The student indicates to delete an existing link.
**Description:** The student wants to delete an existing link so that a relationship that no longer holds is removed from the requirements graph.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team that owns both requirement artifacts.
- PRE-3. The requirement artifacts are not locked for review.

**Postconditions:**
- POST-1. The link is permanently deleted from the system; both endpoint artifacts remain unchanged.

**Main Success Scenario:**
1. The student indicates to delete an existing link.
2. The student views the details of this link through UC-LNK-view-link: View a requirement artifact link.
3. The student chooses to delete this link.
4. The system warns the student that the link will be permanently removed and asks her to confirm.
5. The student confirms the deletion.
6. The system deletes the link, leaving both endpoint artifacts unchanged, and informs the student that the link has been deleted.
7. Use case ends.

**Extensions:**

**Priority:** High
**Frequency of Use:** Varies by team and project phase; most frequent during active authoring and near deadlines.
**Business Rules:** BR-team-scoped-access, BR-role-based-access (team-scoped access control).
**Associated Information:**

Deletion strategy:
- Hard delete: the link (a graph edge) is permanently removed. The two endpoint requirement artifacts are unaffected, and no other artifact references a link, so there are no referring objects to reconcile.

Notification: None — routine authoring changes are not notified (FR-NOT-suppress-routine); saved changes propagate to connected teammates in real time (UC-COL-collaborative-edit).

The student shall be able to cancel the use case at any time prior to submitting it.

**Related Use Cases:**
**Assumptions:**
**Open Issues:**

### **UC-LNK-trace-requirement: The student traces a requirement across levels**

**UC ID and Name:** UC-LNK-trace-requirement: Trace a requirement across levels
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:**
**Trigger:** The student indicates to trace a requirement across multiple abstraction levels.
**Description:** The student wants to trace a requirement from a high-level objective through intermediate artifacts (such as features and use cases) down to functional requirements so that she can understand requirement coverage, rationale, and completeness.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team that owns the requirement artifact.

**Postconditions:**
- POST-1. The traced requirement path is displayed to the student.

**Main Success Scenario:**
1. The student indicates to trace a requirement across multiple abstraction levels.
2. The student finds a list of high-level requirement artifacts through UC-ART-find-artifacts: Find requirement artifacts, e.g., business objectives.
3. The student views the list and chooses to trace one specific requirement artifact.
4. The system retrieves downstream artifacts linked to the selected artifact (e.g., Features).
5. The system displays the next-level artifacts in the trace path.
6. The student selects one of the displayed artifacts to continue tracing.
7. The system retrieves and displays the next-level artifacts (e.g., use cases).
8. The student continues navigation until reaching functional requirements.
9. The system displays the completed trace path (Objective → Feature → use case → functional requirement).
10. Use case ends.

**Extensions:**
- **2a. Start trace from a lower-level requirement artifact**
  - 2a1. The system retrieves and displays upstream artifacts.
  - 2a2. The trace proceeds in reverse order.

**Priority:** High
**Frequency of Use:** Varies by team and project phase; most frequent during active authoring and near deadlines.
**Business Rules:** BR-team-scoped-access, BR-role-based-access (team-scoped access control).
**Associated Information:**
- The system shall display all available trace paths if multiple trace paths exist.
- Trace paths may be displayed as an ordered list or simple graph.
- Tracing is lazy and incremental: the system loads each next level on demand as the student advances (steps 4–8) rather than precomputing the full graph, and it does not re-expand an artifact already on the current path, so cycles terminate. The trace spans as many levels as the path requires (e.g., Objective → Feature → use case → functional requirement).

**Related Use Cases:** UC-LNK-view-links: View requirement artifact links — free, any-direction, any-depth exploration of an artifact's links. This use case instead follows an ordered, goal-driven path along abstraction levels (e.g., Objective → Feature → use case → functional requirement). Difference: UC-LNK-view-links is free exploration; UC-LNK-trace-requirement is an ordered end-to-end path.
**Assumptions:**
**Open Issues:**

## **Validation**

### **UC-VAL-run-validation: The student runs validation (ReqLint) on the current document**

**UC ID and Name:** UC-VAL-run-validation: Run validation on a requirement document
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:**
**Trigger:** The student indicates to run ReqLint validation on the currently selected requirement document.
**Description:** The student wants to run ReqLint on a single requirement document to detect structural issues, missing required content, naming violations, and other deterministic rule violations. The system reports validation results as errors and warnings tied to specific document sections or items.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team that owns the requirement document.

**Postconditions:**
- POST-1. Validation results for the selected document are generated and displayed.

**Main Success Scenario:**
1. The student indicates to run ReqLint validation on the currently selected requirement document.
2. The system runs document-level ReqLint checks (e.g., required document sections completed, formatting rules).
3. The system generates a list of validation issues with severity (ERROR/WARNING/INFO).
4. The system displays validation issues grouped by document section and rule category.
5. The student selects an issue to view details.
6. The system navigates the student to the relevant document section/item and highlights the location.
7. Use case ends.

**Extensions:**
- **2a. ReqLint validation cannot be completed**
  - 2a1. The system is unable to finish the validation run (for example, a processing error in the ReqLint engine).
  - 2a2. The system informs the student that validation did not complete and that no results are available, and invites the student to run it again; the student returns to step 1.
- **3a. The document has no validation issues**
  - 3a1. The document-level ReqLint checks produce no errors, warnings, or info findings.
  - 3a2. The system reports that the document passed validation and displays an empty issue list — a clean result is a successful outcome, distinct from validation never having been run. Use case ends.
- **6a. The student corrects an issue and re-runs validation**
  - 6a1. From the highlighted location, the student edits the affected document section or use case to resolve the finding (UC-DOC-edit-document: Edit a document section, or UC-DOC-edit-use-case: Edit a use case).
  - 6a2. The student re-runs ReqLint and returns to step 1; the system regenerates the issue list, which reflects the correction.

**Priority:** High
**Frequency of Use:** Varies by team and project phase; most frequent during active authoring and near deadlines.
**Business Rules:**
**Associated Information:**

The ReqLint engine applies the applicable deterministic validation rules to the document and returns a structured list of issues, each classified by severity (ERROR, WARNING, INFO) and tied to the document section or item it concerns. The same checks are re-run automatically during authoring by the background re-evaluation (FR-VAL-background-recheck).

Details (Examples of Document-Level Checks):
- Required document section missing or empty
- Required fields missing for a document section/item
- Ambiguous, unverifiable, or subjective wording, per instructor-defined rules and defaults
- Naming convention violations (e.g., missing artifact keys where required)
- Required "shall" structure for functional requirements (if applicable)
- use case step format rules (if applicable)

**Related Use Cases:**
**Assumptions:**
**Open Issues:**

## **Collaboration**

### **UC-COL-collaborative-edit: The student collaboratively edits a requirement document**

*Post-MVP — this real-time collaborative-editing session is deferred beyond the initial release. In the MVP, teammates author the same document through per-section locking (UC-DOC-edit-document, UC-DOC-edit-use-case) and coordinate via comment threads (UC-COL-add-comment, UC-COL-resolve-comment).*

**UC ID and Name:** UC-COL-collaborative-edit: Collaboratively edit a requirement document
**Status:** Deferred — post-MVP
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:** Other students on the same team
**Trigger:** The student opens a requirement document that one or more teammates are also connected to.
**Description:** The student wants to author a requirement document at the same time as her teammates so that the team can work together in real time — seeing who else is present, watching each other's changes appear live, and being kept from overwriting one another's work. This use case covers the shared editing *session*; the act of editing an individual document section or use case is performed through UC-DOC-edit-document and UC-DOC-edit-use-case, which acquire and release the locks.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team that owns the requirement document.
- PRE-3. The document is not locked for review.

**Postconditions:**
- POST-1. All connected team members see a consistent, up-to-date view of the document.
- POST-2. No collaborator's saved changes are overwritten or corrupted by another collaborator.

**Main Success Scenario:**
1. The student opens a requirement document through UC-DOC-view-document: View a section-based requirement document (or UC-DOC-view-use-cases-document: View the Use Cases document).
2. The system displays which teammates are currently connected to the document and which document sections or use cases are currently locked, and by whom.
3. The system notifies all connected team members that the student has joined the document.
4. The student edits a document section through UC-DOC-edit-document: Edit a section-based requirement document, or a use case through UC-DOC-edit-use-case: Edit a use case.
5. As the student acquires a lock and saves changes (within UC-DOC-edit-document / UC-DOC-edit-use-case), the system broadcasts the updated lock state and the saved content to all connected team members in real time.
6. The system reflects teammates' presence, lock changes, and saved changes in the student's view as they occur.
7. The student leaves the document.
8. The system notifies all connected team members that the student has disconnected.
9. Use case ends.

**Extensions:**
- **4a. The student attempts to edit a document section or use case that is locked by a teammate**
  - 4a1. UC-DOC-edit-document / UC-DOC-edit-use-case handle this: the system does not grant the lock, and the student chooses a different target or waits.
- **6a. A teammate joins or disconnects during the session**
  - 6a1. The system updates the displayed presence and lock state for the student and returns to step 4 of the normal flow.

**Priority:** High
**Frequency of Use:** Very frequent: multiple times per student per working session; peaks near deadlines.
**Business Rules:** BR-edit-lock-required, BR-collab-no-overwrite — Editing and locking of individual document sections and use cases are governed by UC-DOC-edit-document and UC-DOC-edit-use-case. The system shall ensure that real-time updates do not overwrite or corrupt content saved by other collaborators.
**Associated Information:**

Presence and synchronization:
- The system shall notify connected users when a collaborator joins or disconnects.
- The system shall broadcast lock acquisition and release to all team members viewing the document.
- The system shall ensure that real-time updates do not overwrite or corrupt content saved by other collaborators.

**Related Use Cases:** UC-DOC-edit-document: Edit a section-based requirement document; UC-DOC-edit-use-case: Edit a use case; UC-DOC-view-document: View a section-based requirement document; UC-DOC-view-use-cases-document: View the Use Cases document.
**Assumptions:**
**Open Issues:**

### **UC-COL-add-comment: The student comments on a requirement document**

**UC ID and Name:** UC-COL-add-comment: Comment on a requirement document
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:**
**Trigger:** The student indicates to add a comment while viewing a requirement document.
**Description:** The student wants to add a new comment to a requirement document, or a specific document section, or requirement artifact so that she can review content, ask questions, suggest improvements, or discuss issues with teammates without directly modifying the requirement content.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team that owns the document or artifact (or, for review feedback, the instructor assigned to the course section — see UC-REV-review-documents).

**Postconditions:**
- POST-1. The new comment is stored in the system with status OPEN (unresolved).

**Main Success Scenario:**
1. The student indicates to add a comment while viewing a requirement document.
2. The student selects a document, or a document section, or artifact.
3. The system asks the student to enter the details of this new comment according to the "Details" defined in the Associated Information of this use case.
4. The student enters the details of this new comment and confirms that she has finished.
5. The system validates the student's inputs according to the "Details" defined in the Associated Information of this use case.
6. The system displays the details of the new comment and asks the student to confirm the creation.
7. The student either confirms the creation (continues the normal flow) or chooses to modify the details (returns to step 3).
8. The system saves the new comment and informs the student that this comment has been created.
9. Use case ends.

**Extensions:**
- **5a. Input validation rule violation**
  - 5a1. The system alerts the student that an input validation rule is violated and displays the nature and location of the error.
  - 5a2. The student corrects the mistake and returns to step 4 of the normal flow.

**Priority:** High
**Frequency of Use:** Varies by team and project phase; most frequent during active authoring and near deadlines.
**Business Rules:** BR-team-scoped-access, BR-role-based-access (team-scoped access control); BR-comment-access (comments may be added by team students and the course section's instructor, regardless of the document's review-lock state).
**Associated Information:**

Details: Comments may be attached to document, document sections, and artifacts.

Notification: None — per the project's notification policy (FR-NOT-suppress-routine), creating a comment does not raise a notification; the comment is visible in the document, document section, or artifact view where it is attached, and appears to connected teammates in real time (UC-COL-collaborative-edit).

The student shall be able to cancel the use case at any time prior to submitting it.

**Related Use Cases:**
**Assumptions:**
**Open Issues:**

### **UC-COL-resolve-comment: The student resolves a comment**

**UC ID and Name:** UC-COL-resolve-comment: Resolve a comment
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:**
**Trigger:** The student indicates to resolve a comment.
**Description:** The student wants to resolve a comment so that she can indicate that the issue has been addressed or the discussion is concluded.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team that owns the comment (or, for review feedback, the instructor assigned to the course section — see UC-REV-review-documents).

**Postconditions:**
- POST-1. The comment is marked as resolved in the system.

**Main Success Scenario:**
1. The student indicates to resolve a comment.
2. The student finds a list of comments through UC-DOC-view-document: View a section-based requirement document or UC-ART-view-artifact: View a requirement artifact.
3. The student views the list and chooses to resolve one specific comment.
4. The system prompts the student to enter a resolution note.
5. The student confirms resolution.
6. The system marks the comment as resolved.
7. The system updates the comment display to show it is resolved.
8. Use case ends.

**Extensions:**

**Priority:** High
**Frequency of Use:** Varies by team and project phase; most frequent during active authoring and near deadlines.
**Business Rules:** BR-team-scoped-access, BR-role-based-access (team-scoped access control); BR-comment-access (comments may be resolved by team students and the course section's instructor, regardless of the document's review-lock state).
**Associated Information:**
**Related Use Cases:**
**Assumptions:**
**Open Issues:**

## **Review and Submission**

### **UC-REV-submit-for-review: The student submits requirements for review**

**UC ID and Name:** UC-REV-submit-for-review: Submit requirements for review
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:** instructor
**Trigger:** The student indicates to submit a requirement document for instructor review.
**Description:** The student wants to submit a requirement document for review so that the instructor can evaluate the team's work and the document is frozen against further student edits while it is under review.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team that owns the requirement document.
- PRE-3. The document is not already locked for review.

**Postconditions:**
- POST-1. The document is locked for review and becomes read-only for students.
- POST-2. The instructor of the course section is notified that the document has been submitted.

**Main Success Scenario:**
1. The student indicates to submit a requirement document for review.
2. The system displays the document to be submitted and asks the student to confirm the submission.
3. The student confirms the submission.
4. The system locks the document for review, making it read-only for all students on the team.
5. The system records submission metadata (e.g., submission timestamp and submitting student identity).
6. The system notifies the instructor of the course section that the document has been submitted for review.
7. The system informs the student that the document has been submitted.
8. Use case ends.

**Extensions:**
- **3a. The student cancels the submission**
  - 3a1. The student chooses not to confirm the submission and terminates the use case; the document remains editable.
- **4a. A teammate is currently editing the document**
  - 4a1. The system alerts the student that one or more teammates are still editing the document.
  - 4a2. The student either waits and returns to step 3 of the normal flow or chooses to terminate the use case.

**Priority:** High
**Frequency of Use:** Around each project review milestone.
**Business Rules:** BR-review-lock — Once a document is locked for review, students may no longer edit it until the instructor returns it for revision (see UC-REV-review-documents).
**Associated Information:**

Notification: Notify the course section's instructor on submission, delivered as email per CI-email-notifications.

**Related Use Cases:** UC-REV-review-documents: The instructor reviews a team's requirement documents.
**Assumptions:**
**Open Issues:**

### **UC-REV-review-documents: The instructor reviews a team's requirement documents**

**UC ID and Name:** UC-REV-review-documents: Review a team's requirement documents
**Created By:**
**Date Created:**
**Primary Actor:** instructor
**Secondary Actors:** student
**Trigger:** The instructor indicates to review a team's submitted requirement documents.
**Description:** The instructor wants to review a team's submitted requirement documents so that she can provide feedback and either accept the work or return it to the team for revision.

**Preconditions:**
- PRE-1. The instructor is logged into the system.
- PRE-2. The instructor is assigned to the course section that contains the team.
- PRE-3. The document has been submitted and is locked for review.

**Postconditions:**
- POST-1. The instructor's feedback is stored in the system.
- POST-2. The document is either accepted (status ACCEPTED, kept read-only) or returned for revision (status RETURNED, unlocked and made editable for students again).
- POST-3. The team is notified of the review outcome.

**Main Success Scenario:**
1. The instructor indicates to review a team's requirement documents.
2. The system displays the team's submitted documents.
3. The instructor reads the documents and adds feedback through UC-COL-add-comment: Comment on a requirement document.
4. The instructor chooses to return the document for revision.
5. The system unlocks the document, making it editable for students again.
6. The system notifies the team that the document has been returned for revision.
7. Use case ends.

**Extensions:**
- **4a. The instructor accepts the document**
  - 4a1. The instructor marks the document as accepted instead of returning it.
  - 4a2. The system sets the document status to ACCEPTED, keeps it read-only (it is not returned for editing), records the acceptance, notifies the team, and the use case ends.

**Priority:** High
**Frequency of Use:** Around each project review milestone.
**Business Rules:** BR-review-authority — Only an instructor assigned to the course section may review, accept, or return a submitted document. Returning a document for revision unlocks it for student editing.
**Associated Information:**

Notification: Notify the team's students of the review outcome — returned for revision or accepted, delivered as email per CI-email-notifications.

**Related Use Cases:** UC-COL-add-comment: Comment on a requirement document; UC-REV-submit-for-review: The student submits requirements for review.
**Assumptions:**
**Open Issues:**

## **Export**

### **UC-EXP-export-document: The student exports a requirement document**

**UC ID and Name:** UC-EXP-export-document: Export a requirement document
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:**
**Trigger:** The student indicates to export a requirement document.
**Description:** The student wants to export a requirement document to a selected output format (e.g., Word, PDF, Markdown) so that the document can be shared, submitted, or reviewed outside the system while preserving structure and content.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team that owns the requirement document.

**Postconditions:**
- POST-1. An exported file representing the requirement document is generated successfully.
- POST-2. The generated file is made available for the student to download.

**Main Success Scenario:**
1. The student indicates to export a requirement document.
2. The system displays available export formats (e.g., Word, PDF, Markdown).
3. The student selects an export format and confirms.
4. The system generates the exported document using the selected format and template.
5. The system preserves document structure, document section ordering, and content.
6. The system embeds requirement identifiers (artifact keys) where applicable.
7. The system provides the generated file for download.
8. Use case ends.

**Extensions:**

**Priority:** High
**Frequency of Use:** Varies by team and project phase; most frequent during active authoring and near deadlines.
**Business Rules:**
**Associated Information:**

Details:

Supported formats may include:
- Word (.docx)
- PDF
- Markdown (.md)

Formatting is deterministic and derived from the built-in document template.

Markdown export prioritizes structure and traceability over visual styling.

Exported documents must preserve template-defined structure and document section ordering.

**Related Use Cases:**
**Assumptions:**
**Open Issues:**

### **UC-EXP-export-bundle: The student exports all the requirement documents as a bundle**

**UC ID and Name:** UC-EXP-export-bundle: Export all requirement documents as a bundle
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:**
**Trigger:** The student indicates to export all requirement documents for the team as a single bundle.
**Description:** The student wants to export all requirement documents associated with a team as a bundled package in a selected output format (or formats) so that the complete requirements specification can be delivered, archived, or submitted as a single unit.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team that owns the requirement documents.

**Postconditions:**
- POST-1. A bundled export containing all requirement documents is generated successfully.
- POST-2. The bundled file is made available for the student to download.

**Main Success Scenario:**
1. The student indicates to export all requirement documents for the team as a single bundle.
2. The system displays available export formats (e.g., Word, PDF, Markdown).
3. The student selects a bundle format and confirms.
4. The system generates each requirement document using its corresponding export template.
5. The system packages the generated documents into a single bundled archive (e.g., ZIP or combined PDF).
6. The system preserves document ordering and naming according to the template definition.
7. The system provides the bundled file for download.
8. Use case ends.

**Extensions:**

**Priority:** High
**Frequency of Use:** Varies by team and project phase; most frequent during active authoring and near deadlines.
**Business Rules:**
**Associated Information:**

Details:

Bundle formats may include:
- ZIP archive containing multiple files
- Single combined PDF

Default document order follows the template-defined ordering (e.g., Vision and Scope → Glossary → Use Cases → Business Rules → SRS).

File names include document type and team identifier.

**Related Use Cases:**
**Assumptions:**
**Open Issues:**

## **AI Configuration**

### **UC-CFG-configure-teaching-context: The instructor configures the teaching context for a course section**

**UC ID and Name:** UC-CFG-configure-teaching-context: Configure the teaching context for a course section
**Created By:**
**Date Created:**
**Primary Actor:** instructor
**Secondary Actors:**
**Trigger:** The instructor indicates to view or edit the teaching context for a course section she teaches.
**Description:** The instructor wants to author and maintain the teaching context for a course section — the instructor-authored context that encodes the standards students are graded against (e.g., INVEST, testability, Wiegers categories), common student mistakes, and the thinking order to follow — so that the course section's AI assistants draw on a deliberately designed curriculum. The teaching context is a first-class, instructor-controlled teaching artifact.

**Preconditions:**
- PRE-1. The instructor is logged into the system.
- PRE-2. The instructor is assigned to the course section.

**Postconditions:**
- POST-1. The course section's teaching context is updated and stored.
- POST-2. The course section's assistants use the updated teaching context on subsequent requests.

**Main Success Scenario:**
1. The instructor indicates to view the teaching context for a course section she teaches.
2. The system displays the current teaching context for the course section.
3. The instructor edits the teaching context content (e.g., standards, common-mistake guidance, and thinking order). Per-assistant behavior is configured separately through UC-CFG-configure-assistant-instructions.
4. The system saves the updated teaching context and confirms.
5. Use case ends.

**Extensions:**

**Priority:** High
**Frequency of Use:** Occasional; at course setup and periodic refinement.
**Business Rules:** BR-section-config-access — Only an instructor assigned to the course section may view or edit its teaching context. The teaching context is the context the course section's assistants draw on.
**Associated Information:**

- The teaching context is the curriculum: it encodes how requirements are taught and graded.
- Used by all of the course section's assistants.
- Realized by FR-AI-teaching-context.

**Related Use Cases:** UC-AI-elicit-requirements: Elicit requirements with the elicitation assistant; UC-AI-critique: Request a critique from the critique assistant; UC-AI-tutor: Ask an assistant to explain a concept (Tutor Mode); UC-AI-practice-interview: Practice a client interview with a role-playing client assistant; UC-CFG-toggle-assistants: Enable or disable AI assistants for a course section; UC-CFG-configure-assistant-instructions: Configure the assistant instructions for a course section.
**Assumptions:**
**Open Issues:**

### **UC-CFG-toggle-assistants: The instructor enables or disables AI assistants for a course section**

**UC ID and Name:** UC-CFG-toggle-assistants: Enable or disable AI assistants for a course section
**Created By:**
**Date Created:**
**Primary Actor:** instructor
**Secondary Actors:**
**Trigger:** The instructor indicates to change which AI assistants are available for a course section she teaches.
**Description:** The instructor wants to enable or disable AI assistants — individually, per assistant — for the students in a course section she teaches, so that she controls whether and when each kind of AI help is permitted (for example, disabling the drafting assistant during a graded elicitation exercise while leaving the tutor assistant on). This setting governs the availability of the student-facing AI use cases (UC-AI-elicit-requirements, UC-AI-practice-interview, UC-AI-structure-notes, UC-AI-critique, UC-AI-tutor, UC-AI-draft-skeleton, UC-AI-consult-project-assistant, UC-AI-whole-project-review) for that course section's teams.

**Preconditions:**
- PRE-1. The instructor is logged into the system.
- PRE-2. The instructor is assigned to the course section.

**Postconditions:**
- POST-1. The per-assistant enable/disable settings for the course section are updated and stored.
- POST-2. The change takes effect for students in the course section on subsequent requests.

**Main Success Scenario:**
1. The instructor indicates to change the AI assistant settings for a course section she teaches.
2. The system displays each AI assistant and its current enabled/disabled state for the course section.
3. The instructor enables or disables one or more assistants.
4. The system saves the updated settings and applies them.
5. The system informs the instructor that the settings have been updated.
6. Use case ends.

**Extensions:**

- **4a. A student is mid-session with an assistant that is being disabled**
  - 4a1. The system applies the change on the student's next assistant request and goes to step 5 of the normal flow.

**Priority:** High
**Frequency of Use:** Occasional; at course setup and around graded exercises.
**Business Rules:** BR-section-config-access, BR-assistant-enablement — Only an instructor assigned to the course section may change its AI assistant settings. Assistants may be enabled or disabled individually. When an assistant is disabled, its corresponding student-facing use case is unavailable for that course section's students. The drafting assistant (UC-AI-draft-skeleton) shall be disabled by default.
**Associated Information:**
- Default state: the drafting assistant is off; other assistants' defaults are set at course setup.
- Realized by FR-AI-enablement.

**Related Use Cases:** UC-AI-elicit-requirements: Elicit requirements with the elicitation assistant; UC-AI-critique: Request a critique from the critique assistant; UC-AI-draft-skeleton: Generate a draft requirement skeleton with an assistant; UC-AI-tutor: Ask an assistant to explain a concept (Tutor Mode); UC-AI-practice-interview: Practice a client interview with a role-playing client assistant; UC-AI-structure-notes: Turn meeting notes into structured requirements; UC-CFG-configure-teaching-context: Configure the teaching context for a course section.
**Assumptions:**
**Open Issues:**

### **UC-CFG-configure-assistant-instructions: The instructor configures the assistant instructions for a course section**

**UC ID and Name:** UC-CFG-configure-assistant-instructions: Configure the assistant instructions for a course section
**Created By:**
**Date Created:**
**Primary Actor:** instructor
**Secondary Actors:**
**Trigger:** The instructor indicates to view or edit the instructions for an AI assistant in a course section she teaches.
**Description:** The instructor wants to author and maintain the assistant instructions for each AI assistant in a course section she teaches — the per-assistant directives that govern how an assistant behaves: its role (what the assistant does), its persona and tone (for example, Socratic, patient, warm, like an experienced requirements engineer), and what it must avoid (for example, handing students finished requirements rather than eliciting their next draft). Whereas the teaching context (UC-CFG-configure-teaching-context) supplies the course-section-wide standards every assistant is held to, assistant instructions are configured per assistant so the instructor can shape each assistant's behavior independently. Assistant instructions are a first-class, instructor-controlled teaching artifact.

**Preconditions:**
- PRE-1. The instructor is logged into the system.
- PRE-2. The instructor is assigned to the course section.

**Postconditions:**
- POST-1. The selected assistant's assistant instructions for the course section are updated and stored.
- POST-2. The assistant uses the updated assistant instructions on subsequent requests.

**Main Success Scenario:**
1. The instructor indicates to view the assistant instructions for a course section she teaches.
2. The system displays the available AI assistants and the current assistant instructions for each.
3. The instructor selects an assistant and edits its assistant instructions (its role, its persona and tone, and the behavior it must avoid).
4. The system saves the updated assistant instructions and confirms.
5. Use case ends.

**Extensions:**

**Priority:** High
**Frequency of Use:** Occasional; at course setup and periodic refinement.
**Business Rules:** BR-section-config-access — Only an instructor assigned to the course section may view or edit its assistant instructions. Assistant instructions are authored per assistant and govern assistant behavior, while the teaching context governs the standards the assistant enforces.
**Associated Information:**
- Assistant instructions are the per-assistant behavioral layer; the teaching context (UC-CFG-configure-teaching-context) is the shared standards layer the instructions reference.
- Applies to every assistant in the course section.
- Realized by FR-AI-assistant-instructions.

**Related Use Cases:** UC-CFG-configure-teaching-context: Configure the teaching context for a course section; UC-CFG-toggle-assistants: Enable or disable AI assistants for a course section.
**Assumptions:**
**Open Issues:**

### **UC-CFG-configure-review-criteria: The instructor configures the cross-document review criteria for a course section**

**UC ID and Name:** UC-CFG-configure-review-criteria: Configure the cross-document review criteria for a course section
**Created By:**
**Date Created:**
**Primary Actor:** instructor
**Secondary Actors:**
**Trigger:** The instructor indicates to view or edit the cross-document review criteria used by the critique assistant for a course section she teaches.
**Description:** The instructor wants to author and maintain the cross-document review criteria for a course section she teaches — the criteria the critique assistant applies when a student requests a whole-project review (UC-AI-whole-project-review) of the team's entire set of requirement documents. The criteria define the dimensions and standards the whole-project review checks across documents (for example: every feature has a downstream use case and functional requirement; every cited glossary term, business rule, and FR resolves; scope statements agree across documents; no conflicts between documents). Whereas the teaching context (UC-CFG-configure-teaching-context) supplies the course-section-wide, per-requirement quality standards and assistant instructions (UC-CFG-configure-assistant-instructions) supply per-assistant behavior, the cross-document review criteria define what the whole-project review evaluates across the document set. They must be defined before the whole-project review is available to the course section's students. A course admin, who is also an instructor of her course, may perform this use case.

**Preconditions:**
- PRE-1. The instructor is logged into the system.
- PRE-2. The instructor is assigned to the course section.

**Postconditions:**
- POST-1. The course section's cross-document review criteria are updated and stored.
- POST-2. The critique assistant uses the updated criteria on subsequent whole-project reviews (UC-AI-whole-project-review).

**Main Success Scenario:**
1. The instructor indicates to view the cross-document review criteria for a course section she teaches.
2. The system displays the current cross-document review criteria for the course section (or an indication that none are defined yet, optionally seeded from a system-provided default).
3. The instructor edits the criteria (the dimensions and standards the whole-project review checks across documents).
4. The system validates and saves the updated criteria and confirms.
5. Use case ends.

**Extensions:**
- **4a. The criteria are empty or invalid**
  - 4a1. The system alerts the instructor that the criteria cannot be saved as entered and does not store them; the instructor corrects the input and returns to step 3.

**Priority:** High
**Frequency of Use:** Occasional; at course setup and periodic refinement.
**Business Rules:** BR-section-config-access — Only an instructor assigned to the course section (including a course admin of its course) may view or edit its cross-document review criteria.
**Associated Information:**
- The cross-document review criteria are a course-section-level teaching artifact, distinct from the teaching context (UC-CFG-configure-teaching-context) and per-assistant assistant instructions (UC-CFG-configure-assistant-instructions); they govern the critique assistant's whole-project review mode (UC-AI-whole-project-review) specifically.
- While the criteria are undefined for a course section, the whole-project review is unavailable to that course section's students (UC-AI-whole-project-review, PRE-4 and extension 1a).
- The system-provided default the criteria are seeded from (main flow step 2) is maintained in `docs/product/cross-document-review-criteria.md` (the default criteria set + the critique assistant's whole-project-review system prompt).
- The configured criteria are consumed by the critique assistant's whole-project review (UC-AI-whole-project-review), which includes them in its context and is unavailable until they are defined.

**Related Use Cases:** UC-AI-whole-project-review: Request a whole-project review from the critique assistant; UC-CFG-configure-teaching-context: Configure the teaching context for a course section; UC-CFG-configure-assistant-instructions: Configure the assistant instructions for a course section.
**Assumptions:**
**Open Issues:**

## **AI Assistants**

### **UC-AI-import-source-material: The student imports client pitch materials as project source**

**UC ID and Name:** UC-AI-import-source-material: Import client pitch materials as project source
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:**
**Trigger:** The student indicates to import the client's pitch materials into the project.
**Description:** At project kickoff the client pitches the project with materials such as a slide deck and a short PDF covering background, stakeholders, problem statement, users, objectives, desired functionality, possible solutions, prototypes, and a candidate tech stack. The student imports these into RAM as project source material so that the team and the AI assistants can reference them while eliciting and authoring requirements. The materials are inputs the team works from — not authored requirement content.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team that owns the project.

**Postconditions:**
- POST-1. The imported materials are stored as project source material for the team.
- POST-2. The materials' content is available to the team and, where AI assistants are enabled, as context for those assistants.

**Main Success Scenario:**
1. The student indicates to import client pitch materials.
2. The system asks the student to provide the files (e.g., a slide deck and a PDF).
3. The student selects the files and confirms.
4. The system validates the files against the supported formats and size limits.
5. The system stores the files as project source material and extracts their text content so it can be referenced and supplied as context to the AI assistants.
6. The system confirms that the materials are available to the team.
7. Use case ends.

**Extensions:**
- **4a. A file is in an unsupported format or exceeds the size limit**
  - 4a1. The system informs the student which file was rejected and why, and the student provides a different file or terminates the use case.
- **5a. Text extraction is incomplete (e.g., an image-only or scanned PDF)**
  - 5a1. The system stores the materials, informs the student that automatic text extraction was incomplete, and notes that assistant context from those materials may be limited.

**Priority:** High
**Frequency of Use:** Once per project at kickoff; occasionally updated when the client provides revised materials.
**Business Rules:** BR-source-material-import — Only a member of the team that owns the project may import its project source material. Imported materials are project inputs, not authored requirement content, and are not themselves graded as requirements.
**Associated Information:**
- The elicitation assistant uses the imported materials for gap analysis and interview-question preparation (UC-AI-elicit-requirements); the critique and drafting assistants may use them as context.
- Supported formats are PDF (`.pdf`) and PowerPoint (`.pptx`, `.ppt`); the per-file size limit is system-configurable (default 25 MB).
- Honors FR-AI-source-material-context; the upload allowlist and text extraction are specified by SI-import-allowlist and SI-import-extraction.

**Related Use Cases:** UC-AI-elicit-requirements: Elicit requirements with the elicitation assistant; UC-AI-structure-notes: Turn meeting notes into structured requirements.
**Assumptions:**
**Open Issues:**

### **UC-AI-elicit-requirements: The student elicits requirements with the elicitation assistant**

**UC ID and Name:** UC-AI-elicit-requirements: Elicit requirements with the elicitation assistant
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:** Elicitation assistant (realized via the LLM Service)
**Trigger:** The student indicates to start an elicitation session ("Help me elicit") with the elicitation assistant to prepare for or work through a discussion with the client.
**Description:** The student usually does not yet have the requirements — the knowledge lives with a client who is typically non-technical and is not present in the system. The student wants the elicitation assistant to coach her through eliciting requirements from that client: helping her formulate the right questions to ask, plan follow-up questions, and verify the client's answers (spotting vagueness, contradictions, and gaps that warrant another round). The assistant is deliberately Socratic — it coaches the student's own questioning and does not invent requirements or author content. Once the client's input is clarified and verified, the student returns to the system and drafts the content herself. This use case serves two scopes: a **broad, project-wide** session — typically the first one, run right after importing the client's pitch materials (UC-AI-import-source-material) with no authoring destination selected, to prepare for the first elicitation workshop — and a **focused, per-authoring-destination** session, run while eliciting for a particular authoring destination (a document section or a use case) so that the assistant has context for what she is trying to elicit. The two scopes differ only in what the assistant is grounded in; the coaching loop is the same.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team.
- PRE-3. The elicitation assistant is enabled for the student's course section (see UC-CFG-toggle-assistants).

**Postconditions:**
- POST-1. An elicitation dialog (the assistant's coaching, and the questions and client answers the student worked through) is recorded for the session.
- POST-2. No requirement content is authored by the assistant; any requirements the student captures are drafted by her through the relevant authoring use cases.

**Main Success Scenario:**
1. The student starts an elicitation session for a particular authoring destination — a document section or a use case.
2. The system gathers the authoring destination's content and template context, the imported project source material, and the course section's teaching context.
3. The system asks the elicitation assistant, via the LLM Service, to analyze the gaps between the authoring destination and its template and to propose client-interview questions for them, phrased in plain, non-technical language.
4. The system presents the assistant's suggested questions and follow-up strategies to the student.
5. The student conducts the discussion with the client outside the system and brings the client's answers back into the session.
6. The student shares the client's answers with the assistant; the assistant helps her verify them — flagging vague, ambiguous, or contradictory answers and proposing follow-up questions for the next round.
7. The student repeats the discuss-and-verify loop (returns to step 4) until the client's input is clear and complete enough to author.
8. Once the client's input is verified, the student returns to the system and drafts the content herself through UC-DOC-edit-document: Edit a section-based requirement document (or UC-DOC-edit-use-case: Edit a use case), optionally translating her verified notes into candidate requirements through UC-AI-structure-notes: Turn meeting notes into structured requirements.
9. Use case ends.

**Extensions:**
- **1a. The student runs a broad, project-wide session (e.g., first-workshop prep after the pitch import)**
  - 1a1. The student starts the session without selecting an authoring destination.
  - 1a2. The system gathers the project's current requirements coverage across its documents and sections in place of a single authoring destination's context.
  - 1a3. The system asks the elicitation assistant, via the LLM Service, to perform a gap analysis comparing that coverage against what a complete set requires.
  - 1a4. The scenario continues from step 4.
- **1b. The imported pitch materials have gone stale and the student excludes them for the session**
  - 1b1. The system grounds the session only on the team's current drafted requirements, omitting the project source material from the assistant's context, and the scenario continues.
- **3a. The elicitation assistant is disabled for the course section**
  - 3a1. The system informs the student that the elicitation assistant is unavailable and terminates the use case.
- **3b. The LLM Service is unavailable or times out**
  - 3b1. The system informs the student that AI assistance is temporarily unavailable and that the rest of RAM continues to operate, and terminates the use case.
- **4a. The student has already drafted a list of questions and wants them reviewed**
  - 4a1. The student submits her drafted questions; the assistant reviews them, flags technical jargon, and suggests plain-language phrasings suited to a non-technical client, each with a rationale. The student revises her questions herself, optionally accepting a suggested phrasing through UC-AI-review-proposal: Review and accept or reject an assistant proposal, then returns to step 4.
- **4b. The student wants to rehearse the interview before meeting the client**
  - 4b1. The student practices through UC-AI-practice-interview: Practice a client interview with a role-playing client assistant, then returns to step 5.
- **5a. The student can resolve the assistant's questions without a new client conversation**
  - 5a1. Using her existing knowledge and the imported project source material, the student answers the assistant's questions directly and proceeds to draft the content (step 8) — the common case for a focused, per-document-section "help me elicit" while authoring.
- **6a. The student asks the assistant to draft the requirements from the answers**
  - 6a1. Per the assistant's configured Socratic behavior, the system declines to author finished requirements and instead helps the student structure her own draft (optionally via UC-AI-structure-notes), returning to step 8.

**Priority:** High
**Frequency of Use:** A broad, project-wide session typically once at the start, right after the pitch import, to prepare the first elicitation workshop; thereafter frequent, focused per-authoring-destination sessions throughout the elicitation-heavy phase, before and between client meetings.
**Business Rules:** BR-assistant-enablement, BR-assistant-socratic, BR-authored-prevails — The elicitation assistant shall be Socratic — it shall coach the student's questioning, follow-up, and verification rather than author requirements for her. The assistant must be enabled for the course section (UC-CFG-toggle-assistants). The system shall not author or modify student content with assistant-generated text without explicit confirmation. Real clients are not participants in the system. The project source material is a kickoff input that may become stale; where it conflicts with later authored-and-verified requirements, the authored content prevails, and the assistant shall not treat the imported pitch materials as authoritative over the team's current, verified requirements. The student may exclude the project source material from the assistant's grounding for a session, directing the assistant to rely only on the current drafted requirements.
**Associated Information:**
- Educational intent: the assistant trains the student to elicit from and communicate with a non-technical client and to verify client input — core skills this version teaches; productivity is deliberately subordinated to learning.
- Real clients are deliberately kept out of the system; the client discussion happens off-platform. The student can rehearse it against a simulated client through UC-AI-practice-interview.
- The assistant grounds its gap analysis in the imported project source material (UC-AI-import-source-material) when available and not excluded for the session, and draws on the teaching context configured for the course section (UC-CFG-configure-teaching-context).
- The imported pitch materials are a starting snapshot that rots as the project evolves; in the broad, project-wide mode the assistant grounds its gap analysis increasingly in the project's current requirements coverage, and flags when a gap or assumption rests only on the (possibly stale) pitch so the student knows to re-verify with the client. Later in the project the student can exclude the pitch entirely for a session and elicit against the drafted requirements alone.
- Reviewing the student's own draft questions — flagging technical jargon and suggesting plain-language phrasings with rationale — is part of this coaching, so the student learns to communicate with a non-technical client.
- All calls to the LLM Service are routed through the server-side AI proxy.
- Honors FR-AI-no-auto-edit, FR-AI-degradation, FR-AI-source-material-context.

**Related Use Cases:** UC-AI-practice-interview: Practice a client interview with a role-playing client assistant; UC-AI-structure-notes: Turn meeting notes into structured requirements; UC-AI-consult-project-assistant: Consult the project assistant; UC-DOC-edit-document: Edit a section-based requirement document; UC-DOC-edit-use-case: Edit a use case; UC-CFG-configure-teaching-context: Configure the teaching context for a course section; UC-CFG-toggle-assistants: Enable or disable AI assistants for a course section.
**Assumptions:**
**Open Issues:**

### **UC-AI-practice-interview: The student practices a client interview with a role-playing client assistant**

**UC ID and Name:** UC-AI-practice-interview: Practice a client interview with a role-playing client assistant
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:** Client Role-Play assistant (realized via the LLM Service)
**Trigger:** The student indicates to start a practice client-interview session.
**Description:** The student wants to practice interviewing a non-technical client by conversing with an assistant that role-plays a client who gives vague, non-technical, and sometimes contradictory answers — so that the student practices extracting requirements from realistic, imperfect client input. This supports the educational goal of teaching client communication without putting a real client in the system.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team.
- PRE-3. The client role-play assistant is enabled for the student's course section (see UC-CFG-toggle-assistants).

**Postconditions:**
- POST-1. A practice interview transcript is recorded for the session.
- POST-2. The session is a practice exercise on a fictional scenario; it produces no requirement content and contributes nothing to the team's real requirements.

**Main Success Scenario:**
1. The student indicates to start a practice client-interview session, optionally selecting a scenario.
2. The system asks the client role-play assistant, via the LLM Service, to adopt the persona of a non-technical client for the selected scenario, using the teaching context for the scenario and grading standards.
3. The student asks the simulated client a question.
4. The client role-play assistant responds in character — in plain, non-technical language that may be vague or contradictory.
5. The student continues the interview (returns to step 3), probing and clarifying, and optionally records notes.
6. The student ends the session and reviews the recorded transcript and her notes to reflect on her interviewing technique.
7. Use case ends.

**Extensions:**
- **2a. The client role-play assistant is disabled for the course section**
  - 2a1. The system informs the student that the assistant is unavailable and terminates the use case.
- **2b. The LLM Service is unavailable or times out**
  - 2b1. The system informs the student that AI assistance is temporarily unavailable and terminates the use case.

**Priority:** Low
**Frequency of Use:** Periodic; tied to client-communication exercises.
**Business Rules:** BR-assistant-enablement, BR-assistant-socratic — The client role-play assistant shall stay in the non-technical client persona and shall not author requirements for the student. The assistant must be enabled for the course section (UC-CFG-toggle-assistants).
**Associated Information:**
- Educational goal: train client communication without putting real clients in the system.
- The assistant draws on the teaching context for the scenario and the standards being taught.
- The practice runs on a fictional scenario: nothing the simulated client says is real project input, and the session yields no requirement content for the team's project. Its value is the interviewing skill the student builds before the real elicitation (UC-AI-elicit-requirements) — it is deliberately not wired to the structuring use case (UC-AI-structure-notes), which is for real client-meeting notes.
- Honors FR-AI-degradation.

**Related Use Cases:** UC-AI-elicit-requirements: Elicit requirements with the elicitation assistant; UC-CFG-toggle-assistants: Enable or disable AI assistants for a course section.
**Assumptions:**
**Open Issues:**

### **UC-AI-structure-notes: The student turns meeting notes into structured requirements**

**UC ID and Name:** UC-AI-structure-notes: Turn meeting notes into structured requirements
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:** Structuring assistant (realized via the LLM Service)
**Trigger:** The student indicates to turn plain-language meeting notes into structured requirements.
**Description:** The student wants an assistant to help translate her plain-language client-meeting notes into structured requirements (e.g., candidate use cases, business rules, or functional requirements) so that she learns the translation from informal client language to structured requirements. The assistant proposes candidates; the student inspects and accepts or rejects each, and remains the author. Because a single set of notes usually yields several kinds of requirement, the candidates target different authoring destinations — a document section of a section-based requirement document (either narrative text such as Background or Introduction, or a requirement-artifact list such as Risks, Objectives, or functional requirements), or a use case in the Use Cases document, which is an artifact in its own right and not a document section — and each accepted candidate is applied to its authoring destination.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team that owns the content.
- PRE-3. The structuring assistant is enabled for the student's course section (see UC-CFG-toggle-assistants).
- PRE-4. The student has plain-language notes to translate.

**Postconditions:**
- POST-1. Candidate structured requirements are proposed; only those the student explicitly accepts become artifacts she authors.

**Main Success Scenario:**
1. The student provides her plain-language meeting notes and indicates to translate them.
2. The system gathers relevant context (the authoring destination templates, related glossary terms, and the teaching context).
3. The system asks the structuring assistant, via the LLM Service, to propose candidate structured requirements from the notes — each identifying its authoring destination (a document section, or a use case in the Use Cases document) and the note it derives from.
4. The structuring assistant returns the candidate requirements, organized by their authoring destinations — document sections and use cases alike (a single set of notes typically spans several).
5. The student reviews and accepts or rejects each candidate through UC-AI-review-proposal: Review and accept or reject an assistant proposal.
6. For each accepted candidate, the system applies it to its authoring destination as a draft the student authors — which requires her to hold that authoring destination's lock (a document section via UC-DOC-edit-document, or a use case via UC-DOC-edit-use-case) — and she refines and completes it through UC-DOC-create-use-case: Create a use case or UC-ART-create-artifact: Create a requirement artifact.
7. Use case ends.

**Extensions:**
- **2a. The structuring assistant is disabled for the course section**
  - 2a1. The system informs the student that the assistant is unavailable and terminates the use case.
- **3a. The LLM Service is unavailable or times out**
  - 3a1. The system informs the student that AI assistance is temporarily unavailable and terminates the use case.
- **4a. The notes contain nothing the assistant can structure (e.g., too sparse or off-topic)**
  - 4a1. The system tells the student that no candidates were produced and suggests adding detail or eliciting more from the client (UC-AI-elicit-requirements); the use case ends.
- **6a. A candidate's authoring destination is locked by another team member**
  - 6a1. A candidate whose authoring destination — a document section or a use case — is held locked by another member cannot be applied until the lock is released; it remains pending while the student applies the candidates whose authoring destinations she can lock.

**Priority:** High
**Frequency of Use:** Periodic; after a real client meeting.
**Business Rules:** BR-assistant-socratic, BR-explicit-acceptance — Candidate requirements shall be applied only through the explicit acceptance loop of UC-AI-review-proposal (no "accept all"). The assistant must be enabled for the course section (UC-CFG-toggle-assistants). Each candidate shall show the note it derives from as rationale. An accepted candidate shall be applied to its authoring destination — a document section (UC-DOC-edit-document) or a use case (UC-DOC-edit-use-case) — and is subject to that authoring destination's lock; a candidate whose authoring destination is locked by another team member shall not be applied until the lock is released.
**Associated Information:**
- Teaches the translation from informal client language to structured requirements.
- The meeting notes are the student's own notes from a real client interaction (typically the off-platform interview she prepared for via UC-AI-elicit-requirements) — transient input provided for this session, not project source material (UC-AI-import-source-material) and not stored or graded as requirement content. Practice-interview notes (UC-AI-practice-interview) are fictional and are deliberately not used here.
- This use case **structures** verified notes into candidate requirements; it is distinct from the **verification** the elicitation assistant performs in UC-AI-elicit-requirements (step 6), which checks the client's raw answers for clarity, consistency, and completeness. The normal order is verify first (UC-AI-elicit-requirements), then structure the verified notes here.
- Each accepted candidate is applied through UC-AI-review-proposal as the student's own authored edit (recorded as hers, with provenance), then refined by her — the assistant never silently writes content.
- Honors FR-AI-rationale, FR-AI-no-auto-edit, FR-AI-degradation; per-item acceptance via UC-AI-review-proposal (BR-explicit-acceptance).

**Related Use Cases:** UC-AI-elicit-requirements: Elicit requirements with the elicitation assistant; UC-AI-review-proposal: Review and accept or reject an assistant proposal; UC-DOC-edit-document: Edit a section-based requirement document; UC-DOC-create-use-case: Create a use case; UC-DOC-edit-use-case: Edit a use case; UC-ART-create-artifact: Create a requirement artifact; UC-CFG-toggle-assistants: Enable or disable AI assistants for a course section.
**Assumptions:**
**Open Issues:**

### **UC-AI-critique: The student requests a critique from the critique assistant**

**UC ID and Name:** UC-AI-critique: Request a critique from the critique assistant
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:** Critique assistant (realized via the LLM Service)
**Trigger:** The student indicates to request an assistant critique of the currently selected document section or use case.
**Description:** The student wants the critique assistant to evaluate an authored document section or use case for clarity, ambiguity, consistency, completeness, and testability, and to explain why each issue weakens the requirements — so that the student can improve it herself. The critique is qualitative, rationale-rich feedback that complements, and is distinct from, the deterministic ReqLint validation in UC-VAL-run-validation. The assistant's rationale is itself the lesson.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team that owns the requirement document.
- PRE-3. The critique assistant is enabled for the student's course section (see UC-CFG-toggle-assistants).
- PRE-4. A document section or a use case is selected and has authored content.

**Postconditions:**
- POST-1. A critique (findings with rationale) is generated and displayed, visually distinguished from student-authored content.
- POST-2. No content is modified by the assistant.

**Main Success Scenario:**
1. The student indicates to request a critique of the selected item (a document section or a use case).
2. The system gathers the selected item's content and relevant context (its type, template guidance, related glossary terms, and the teaching context).
3. The system asks the critique assistant, via the LLM Service, to evaluate the selected item.
4. The critique assistant returns findings, each with a category (e.g., clarity, ambiguity, consistency, completeness, testability) and an instructive rationale explaining why it weakens the requirement.
5. The system presents the findings to the student, visually distinguished from authored content, each linked to the relevant location in the document section or use case.
6. The student reviews a finding, navigates to the location, and revises the document section or use case herself through UC-DOC-edit-document: Edit a section-based requirement document (or UC-DOC-edit-use-case: Edit a use case).
7. Use case ends.

**Extensions:**
- **3a. The critique assistant is disabled for the course section**
  - 3a1. The system informs the student that the critique assistant is unavailable and terminates the use case.
- **3b. The LLM Service is unavailable or times out**
  - 3b1. The system informs the student that AI assistance is temporarily unavailable and terminates the use case.
- **4a. The critique assistant proposes a concrete rewrite for a finding**
  - 4a1. The student reviews and accepts or rejects the proposed rewrite through UC-AI-review-proposal: Review and accept or reject an assistant proposal.

**Priority:** High
**Frequency of Use:** Frequent; typically after drafting and before submission.
**Business Rules:** BR-assistant-socratic, BR-explicit-acceptance — Every critique finding shall include an instructive rationale. The critique assistant must be enabled for the course section (UC-CFG-toggle-assistants). The assistant shall not modify student-authored content without explicit confirmation (UC-AI-review-proposal). Critique is advisory and distinct from ReqLint validation (UC-VAL-run-validation).
**Associated Information:**
- Critique evaluates against the standards encoded in the teaching context (e.g., INVEST, testability, Wiegers categories).
- Distinct from UC-VAL-run-validation (ReqLint): ReqLint is deterministic rule-checking; critique is qualitative assistant feedback that complements it.
- Requesting a critique is read-only — it neither locks nor modifies the selected item. Acting on a finding changes content only through the normal path: a manual revision (UC-DOC-edit-document / UC-DOC-edit-use-case) or an accepted rewrite (extension 4a) via UC-AI-review-proposal, each subject to the selected item's lock.
- Honors FR-AI-rationale, FR-AI-no-auto-edit, FR-AI-distinguish-suggestions, FR-AI-degradation.

**Related Use Cases:** UC-VAL-run-validation: Run validation (ReqLint) on the current document; UC-AI-review-proposal: Review and accept or reject an assistant proposal; UC-DOC-edit-document: Edit a section-based requirement document; UC-DOC-edit-use-case: Edit a use case; UC-CFG-configure-teaching-context: Configure the teaching context for a course section; UC-CFG-toggle-assistants: Enable or disable AI assistants for a course section.
**Assumptions:**
**Open Issues:**

### **UC-AI-tutor: The student asks an assistant to explain a concept (Tutor Mode)**

**UC ID and Name:** UC-AI-tutor: Ask an assistant to explain a concept (Tutor Mode)
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:** Tutor assistant (realized via the LLM Service)
**Trigger:** The student indicates to ask the tutor assistant to explain a concept, a glossary term, or a flagged issue.
**Description:** The student wants the tutor assistant to explain a requirements-engineering concept, a glossary term, or a flagged issue (a ReqLint validation finding or a critique finding) — including, for a flagged issue, the rule that was violated and a suggested fix — so that she learns while authoring. Tutor Mode is purely educational; it does not modify content.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team.
- PRE-3. The tutor assistant is enabled for the student's course section (see UC-CFG-toggle-assistants).

**Postconditions:**
- POST-1. An explanation is generated and displayed; no content is modified.

**Main Success Scenario:**
1. The student selects what to explain — a concept, a glossary term, or a flagged ReqLint/critique issue — and asks the tutor assistant for an explanation.
2. The system gathers the relevant context (the selected item, related glossary terms, and the teaching context; for a flagged issue, the rule involved).
3. The system asks the tutor assistant, via the LLM Service, for an explanation.
4. The tutor assistant returns an instructive explanation; for a flagged issue, it describes the rule that was violated and a suggested fix.
5. The system displays the explanation in the AI panel.
6. The student optionally asks a follow-up question (returns to step 3).
7. Use case ends.

**Extensions:**
- **3a. The tutor assistant is disabled for the course section**
  - 3a1. The system informs the student that the tutor assistant is unavailable and terminates the use case.
- **3b. The LLM Service is unavailable or times out**
  - 3b1. The system informs the student that AI assistance is temporarily unavailable and terminates the use case.

**Priority:** High
**Frequency of Use:** Frequent; on demand while authoring or reviewing validation results.
**Business Rules:** BR-assistant-socratic — Tutor Mode shall not modify student-authored content. The tutor assistant must be enabled for the course section (UC-CFG-toggle-assistants). For a flagged validation issue, the explanation shall identify the rule violated and a suggested fix.
**Associated Information:**
- The tutor draws on the teaching context so explanations match the standards the student is graded against.
- Honors FR-AI-degradation.

**Related Use Cases:** UC-VAL-run-validation: Run validation (ReqLint) on the current document; UC-GLO-view-term: View a glossary term; UC-AI-critique: Request a critique from the critique assistant; UC-CFG-configure-teaching-context: Configure the teaching context for a course section; UC-CFG-toggle-assistants: Enable or disable AI assistants for a course section.
**Assumptions:**
**Open Issues:**

### **UC-AI-draft-skeleton: The student generates a draft requirement skeleton with an assistant**

**UC ID and Name:** UC-AI-draft-skeleton: Generate a draft requirement skeleton with an assistant
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:** Drafting assistant (realized via the LLM Service)
**Trigger:** The student indicates to generate a draft skeleton for a use case or a set of requirements from a short prompt.
**Description:** The student wants the drafting assistant to produce a draft structural skeleton — for example, an empty use-case template with candidate step placeholders, or a set of candidate functional-requirement stubs — that gives her a starting structure to refine. Because handing students polished requirements undercuts the educational goal, this assistant is disabled by default for a course section and produces scaffolding and clearly-marked candidates rather than finished content; it is intended primarily for the secondary, future real-developer audience, for whom it can be enabled.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team that owns the content.
- PRE-3. The drafting assistant is enabled for the student's course section (see UC-CFG-toggle-assistants). It is disabled by default in course use.

**Postconditions:**
- POST-1. A draft skeleton is proposed; nothing is added to the student's content except through explicit acceptance.

**Main Success Scenario:**
1. The student indicates to generate a draft skeleton and provides a short prompt or selects the authoring destination (e.g., a new use case, or requirements for a feature).
2. The system gathers relevant context (the authoring destination template, related glossary terms, and the teaching context).
3. The system asks the drafting assistant, via the LLM Service, to produce a structural skeleton with candidate placeholders.
4. The drafting assistant returns the proposed skeleton.
5. The student reviews and accepts or rejects the proposal through UC-AI-review-proposal: Review and accept or reject an assistant proposal.
6. The accepted skeleton is applied as a draft on acceptance in step 5; the student then refines and completes it herself, authoring it out through UC-DOC-create-use-case: Create a use case (or UC-DOC-edit-use-case / UC-ART-create-artifact).
7. Use case ends.

**Extensions:**
- **3a. The drafting assistant is disabled for the course section**
  - 3a1. The system informs the student that the drafting assistant is unavailable and terminates the use case.
- **3b. The LLM Service is unavailable or times out**
  - 3b1. The system informs the student that AI assistance is temporarily unavailable and terminates the use case.

**Priority:** Low
**Frequency of Use:** Occasional; primarily in real-developer use rather than course use.
**Business Rules:** BR-assistant-enablement, BR-assistant-socratic, BR-explicit-acceptance — The drafting assistant shall be disabled by default for a course section and is enabled only through UC-CFG-toggle-assistants. Proposed content shall be applied only through the explicit acceptance loop of UC-AI-review-proposal (no "accept all"). The assistant shall produce scaffolding and clearly-marked candidates, not silently inserted finished content.
**Associated Information:**
- Educational tiebreaker: in course use this assistant is off by default so that students structure their own work; it exists chiefly for the secondary, future real-developer audience.
- Honors FR-AI-no-auto-edit, FR-AI-distinguish-suggestions, FR-AI-enablement, FR-AI-degradation; per-item acceptance via UC-AI-review-proposal (BR-explicit-acceptance); governed by UC-CFG-toggle-assistants.

**Related Use Cases:** UC-DOC-create-use-case: Create a use case; UC-ART-create-artifact: Create a requirement artifact; UC-AI-review-proposal: Review and accept or reject an assistant proposal; UC-CFG-toggle-assistants: Enable or disable AI assistants for a course section.
**Assumptions:**
**Open Issues:**

### **UC-AI-review-proposal: The student reviews and accepts or rejects an assistant proposal**

**UC ID and Name:** UC-AI-review-proposal: Review and accept or reject an assistant proposal
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:** The proposing assistant (realized via the LLM Service)
**Trigger:** An assistant has produced a concrete proposal (a draft, rewrite, or set of candidate artifacts) and the student indicates to review it.
**Description:** Whenever an assistant proposes concrete content — a skeleton (UC-AI-draft-skeleton), a rewrite (UC-AI-critique), or structured requirements from notes (UC-AI-structure-notes) — the student must inspect the proposal against its rationale and consciously accept or reject it before any change is made to her content. This propose → inspect → accept loop is a deliberate teaching instrument: it forces the student to read the diff, understand the rationale, and make a decision. There is intentionally no "accept all" shortcut. This use case captures that shared loop; the proposing use cases invoke it.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team that owns the content.
- PRE-3. An assistant has produced a proposal for review.

**Postconditions:**
- POST-1. Each proposed change is either accepted (and applied to its authoring destination as the student's authored content) or rejected (and discarded); no proposed change is applied without an explicit per-item acceptance.

**Main Success Scenario:**
1. The system presents the assistant's proposal as a set of discrete proposed changes — each targeting an authoring destination (a document section or a use case) — accompanied by the assistant's rationale and shown against that authoring destination's current content, visually distinguished from student-authored content.
2. The student inspects a proposed change and its rationale.
3. The student explicitly accepts or rejects that change.
4. On acceptance, the system applies the change to its authoring destination as authored content (recorded as the student's edit), which requires the student to hold that authoring destination's lock (a document section via UC-DOC-edit-document, or a use case via UC-DOC-edit-use-case). On rejection, the system discards the change.
5. The student repeats steps 2–4 for each proposed change.
6. Use case ends.

**Extensions:**
- **1a. The student dismisses the entire proposal**
  - 1a1. The system discards all proposed changes; no content is modified; the use case ends.
- **2a. The student requests an explanation of a proposed change**
  - 2a1. The student asks the tutor assistant to explain through UC-AI-tutor: Ask an assistant to explain a concept, then returns to step 2.
- **4a. A change's authoring destination is locked by another team member**
  - 4a1. The system cannot apply that change until the lock is released; it remains pending while the student accepts, rejects, and applies the changes whose authoring destinations she can lock.

**Priority:** High
**Frequency of Use:** Whenever a generative assistant produces a proposal.
**Business Rules:** BR-assistant-socratic, BR-explicit-acceptance — The system shall not apply assistant-generated content without an explicit, per-item acceptance by the student. The system shall not provide an "accept all" shortcut. Each proposed change shall be shown with its rationale and visually distinguished until accepted. A change shall be applied only to its authoring destination — a document section (UC-DOC-edit-document) or a use case (UC-DOC-edit-use-case) — and only while the student holds that authoring destination's lock.
**Associated Information:**
- The friction in this loop is pedagogically intentional and shall not be optimized away.
- Specifies the per-item acceptance rule of BR-explicit-acceptance (no "accept all"); honors FR-AI-no-auto-edit, FR-AI-distinguish-suggestions.

**Related Use Cases:** UC-AI-critique: Request a critique from the critique assistant; UC-AI-draft-skeleton: Generate a draft requirement skeleton with an assistant; UC-AI-structure-notes: Turn meeting notes into structured requirements; UC-AI-tutor: Ask an assistant to explain a concept (Tutor Mode); UC-DOC-edit-document: Edit a section-based requirement document; UC-DOC-edit-use-case: Edit a use case.
**Assumptions:**
**Open Issues:**

### **UC-AI-consult-project-assistant: The student consults the project assistant**

**UC ID and Name:** UC-AI-consult-project-assistant: Consult the project assistant
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:** Project assistant (realized via the LLM Service)
**Trigger:** The student opens the project assistant in the project workspace and asks for help (for example, "Where should I start?", "What's missing?", or "Help me elicit").
**Description:** In the project workspace the student wants a single conversational entry point that helps her orient herself, understand where the team's requirements stand, find the right document or artifact, and reach the right specialized assistant for the task at hand. The project assistant is a router: it answers questions about project status and coverage, points the student to the relevant document section or use case, and routes her into the specialized assistants — for example launching a broad, project-wide elicitation session through UC-AI-elicit-requirements, a per-destination critique through UC-AI-critique, or a whole-project review through UC-AI-whole-project-review. Like every assistant it is deliberately Socratic and educational: it orients, explains, and routes, but never authors requirement content for her; authoring stays with the student through the normal use cases.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team.
- PRE-3. The project assistant is enabled for the student's course section (see UC-CFG-toggle-assistants).

**Postconditions:**
- POST-1. The assistant conversation is recorded for the session.
- POST-2. No requirement content is authored by the assistant; any work the student does happens through the authoring or assistant use cases the assistant routes her to.

**Main Success Scenario:**
1. The student opens the project assistant in the project workspace and asks a question about her project.
2. The system gathers the project's current requirements coverage across its documents and sections, the imported project source material, and the course section's teaching context.
3. The system asks the project assistant, via the LLM Service, to interpret the request and respond — answering about status or coverage, pointing to the relevant document or artifact, or recommending the specialized assistant or action that fits.
4. The system presents the assistant's response and any recommended next actions to the student.
5. The student follows a recommended action, and the system routes her into the corresponding use case (for example, UC-AI-elicit-requirements for elicitation or UC-AI-critique for a critique).
6. The student continues the conversation (returns to step 1) or proceeds in the use case she was routed to.
7. Use case ends.

**Extensions:**
- **3a. The project assistant is disabled for the course section**
  - 3a1. The system informs the student that the assistant is unavailable and terminates the use case.
- **3b. The LLM Service is unavailable or times out**
  - 3b1. The system informs the student that AI assistance is temporarily unavailable and that the rest of RAM continues to operate, and terminates the use case.
- **4a. The student asks the assistant to author or change requirement content**
  - 4a1. Per its Socratic configuration, the system declines to author content and instead routes the student to the appropriate authoring use case (for example, UC-DOC-edit-document or UC-DOC-edit-use-case) or specialized assistant.
- **5a. The recommended assistant is disabled for the course section**
  - 5a1. The system tells the student the recommended assistant is unavailable and suggests an available alternative or action.

**Priority:** High
**Frequency of Use:** Frequent; a common entry point into the project workspace throughout the project.
**Business Rules:** BR-assistant-enablement, BR-assistant-socratic — The project assistant shall be Socratic — it shall orient, explain, and route rather than author requirement content. The assistant must be enabled for the course section (UC-CFG-toggle-assistants). The system shall not author or modify student content with assistant-generated text without explicit confirmation. When routing the student into a specialized assistant, the system shall honor that assistant's own enablement and rules for the course section.
**Associated Information:**
- The assistant is a router over the specialized assistants; it invokes their use cases rather than duplicating their behavior — for example, broad, project-wide elicitation runs through UC-AI-elicit-requirements.
- It draws on the project's current requirements coverage, the imported project source material, and the teaching context configured for the course section (UC-CFG-configure-teaching-context).
- Educational intent: it lowers the cost of finding the right next step without doing the student's thinking for her; productivity is deliberately subordinate to learning.
- All calls to the LLM Service are routed through the server-side AI proxy.
- Honors FR-AI-no-auto-edit, FR-AI-enablement, FR-AI-degradation.

**Related Use Cases:** UC-AI-elicit-requirements: Elicit requirements with the elicitation assistant; UC-AI-critique: Request a critique from the critique assistant; UC-AI-whole-project-review: Request a whole-project review from the critique assistant; UC-AI-tutor: Ask an assistant to explain a concept (Tutor Mode); UC-DOC-edit-document: Edit a section-based requirement document; UC-DOC-edit-use-case: Edit a use case; UC-CFG-configure-teaching-context: Configure the teaching context for a course section; UC-CFG-toggle-assistants: Enable or disable AI assistants for a course section.
**Assumptions:**
**Open Issues:**

### **UC-AI-whole-project-review: The student requests a whole-project review from the critique assistant**

**UC ID and Name:** UC-AI-whole-project-review: Request a whole-project review from the critique assistant
**Created By:**
**Date Created:**
**Primary Actor:** student
**Secondary Actors:** Critique assistant (realized via the LLM Service)
**Trigger:** The student indicates to request a whole-project review of the team's requirement documents (via a "Review whole project" action, or routed in from the project assistant in UC-AI-consult-project-assistant).
**Description:** The student wants the critique assistant to review the team's entire set of requirement documents together — not one selected document section or use case — so that she can find cross-document problems that are invisible when reviewing one item at a time: coverage gaps, inconsistencies, conflicts, and broken traceability across the documents. The review is qualitative, rationale-rich feedback that complements both the deterministic ReqLint validation (UC-VAL-run-validation) and the per-destination critique (UC-AI-critique). It is governed by the cross-document review criteria the instructor configures for the course section (UC-CFG-configure-review-criteria); the assistant's rationale is itself the lesson.

**Preconditions:**
- PRE-1. The student is logged into the system.
- PRE-2. The student is a member of the team that owns the documents.
- PRE-3. The critique assistant is enabled for the student's course section (see UC-CFG-toggle-assistants).
- PRE-4. The cross-document review criteria are defined for the student's course section (see UC-CFG-configure-review-criteria).

**Postconditions:**
- POST-1. A whole-project review (cross-document findings with rationale) is generated and displayed, visually distinguished from student-authored content.
- POST-2. No content is modified by the assistant.

**Main Success Scenario:**
1. The student indicates to request a whole-project review of the team's requirement documents.
2. The system gathers the content of all the team's requirement documents, the relevant requirements-graph context for traceability, the course section's cross-document review criteria (UC-CFG-configure-review-criteria), and the teaching context (UC-CFG-configure-teaching-context).
3. The system asks the critique assistant, via the LLM Service, to evaluate the documents together against the configured criteria.
4. The critique assistant returns cross-document findings, each with a category (e.g., completeness, coverage and traceability, consistency, conflict), a location or set of locations, and an instructive rationale explaining why it weakens the requirements.
5. The system presents the findings to the student, visually distinguished from authored content, each linked to the relevant document, document section, or use case.
6. The student reviews a finding, navigates to the location, and revises the document section or use case herself through UC-DOC-edit-document: Edit a section-based requirement document (or UC-DOC-edit-use-case: Edit a use case).
7. Use case ends.

**Extensions:**
- **1a. The cross-document review criteria are not defined for the course section**
  - 1a1. The system informs the student that the whole-project review is unavailable until her instructor defines the criteria (UC-CFG-configure-review-criteria) and terminates the use case.
- **3a. The critique assistant is disabled for the course section**
  - 3a1. The system informs the student that the critique assistant is unavailable and terminates the use case.
- **3b. The LLM Service is unavailable or times out**
  - 3b1. The system informs the student that AI assistance is temporarily unavailable and that the rest of RAM continues to operate, and terminates the use case.
- **4a. The critique assistant proposes a concrete rewrite for a finding**
  - 4a1. The student reviews and accepts or rejects the proposed rewrite through UC-AI-review-proposal: Review and accept or reject an assistant proposal.

**Priority:** High
**Frequency of Use:** Periodic; typically at milestones and before submission.
**Business Rules:** BR-assistant-socratic, BR-explicit-acceptance — Every finding shall include an instructive rationale. The critique assistant must be enabled for the course section (UC-CFG-toggle-assistants). The assistant shall not modify student-authored content without explicit confirmation (UC-AI-review-proposal). The review is advisory and distinct from ReqLint validation (UC-VAL-run-validation).
**Associated Information:**
- The whole-project review reads the team's entire set of requirement documents together (the document set may grow beyond the current five); it is the project-wide complement to the per-destination critique in UC-AI-critique and to the elicitation assistant's broad-mode gap analysis (UC-AI-elicit-requirements, extension 1a).
- The dimensions and standards applied are the cross-document review criteria configured by the instructor for the course section (UC-CFG-configure-review-criteria); the review methodology and the system-provided default criteria set are maintained in `docs/product/cross-document-review-criteria.md`.
- Requesting a whole-project review is read-only — it neither locks nor modifies any document. Acting on a finding changes content only through the normal path: a manual revision (UC-DOC-edit-document / UC-DOC-edit-use-case) or an accepted rewrite (extension 4a) via UC-AI-review-proposal, each subject to the affected item's lock.
- Reachable directly (a "Review whole project" action) and via the project assistant (UC-AI-consult-project-assistant), which routes the student into this use case.
- Honors FR-AI-rationale, FR-AI-no-auto-edit, FR-AI-degradation.

**Related Use Cases:** UC-AI-critique: Request a critique from the critique assistant; UC-AI-consult-project-assistant: Consult the project assistant; UC-CFG-configure-review-criteria: Configure the cross-document review criteria for a course section; UC-VAL-run-validation: Run validation (ReqLint) on the current document; UC-AI-review-proposal: Review and accept or reject an assistant proposal; UC-DOC-edit-document: Edit a section-based requirement document; UC-DOC-edit-use-case: Edit a use case.
**Assumptions:**
**Open Issues:**
