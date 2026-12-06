# Instructor (INS) Design

> Realizes: UC-INS-invite-instructors
> Depends on: BR-invitations-admin-only, CO-ferpa, DE-gmail-smtp
> See: [use cases](../requirements/use-cases.md#instructor), [architectural-design.md](architectural-design.md#shared-foundation-components) (shared-foundation component view, Crosscutting Concepts), [stu.md](stu.md) (the student invitation, which shares the form and the invitation service)
> Captured as built against `main` at `0dc3017` (2026-12-05).

## Overview

A course admin types addresses into the invite form, and each address is handled by what it belongs to: an instructor account is added to the course section and its course at once, and an address with no account gets an invitation email whose link leads to UC-ACC-setup-instructor-account. The work lives in the shared foundation: the `section` slice owns the route, `instructor` owns the decision per address (`InstructorService`, which depends on `SectionService`, never the reverse, since OI-104), the `Section` entity owns adding an instructor, and `user/userinvitation` owns the invitation, its token, and the email. Nothing here is RAM.

## Components & classes

```mermaid
classDiagram
    direction LR
    class InviteUsersForm {
        <<frontend, pages/sections>>
        role: student or instructor
        format check and count (shared with stu.md)
        Invitation Summary dialog
    }
    class SectionController {
        <<section>>
        inviteOrAddInstructors(courseId, sectionId, emails)
    }
    class InstructorService {
        <<instructor>>
        inviteOrAddInstructorsToSection(courseId, sectionId, emails)
    }
    class SectionService {
        <<section>>
        findSectionById(sectionId)
    }
    class Section {
        <<entity>>
        addInstructor(instructor)
    }
    class Course {
        <<entity>>
        addInstructor(instructor)
    }
    class UserService {
        <<user>>
        findUserByEmail(email)
    }
    class UserInvitationService {
        <<user/userinvitation>>
        sendEmailInvitations(courseId, sectionId, emails, role)
    }
    InviteUsersForm --> SectionController : apis/section inviteOrAddInstructors
    SectionController --> InstructorService
    InstructorService --> SectionService
    InstructorService --> UserService : one lookup per address
    InstructorService --> Section : add (step 10)
    InstructorService --> Course : add (step 10)
    InstructorService --> UserInvitationService : one call per address with no account
```

- Page: [`InviteUsersForm.vue`](../../frontend/src/pages/sections/InviteUsersForm.vue), opened from `Sections.vue`; client: `inviteOrAddInstructors` in [`apis/section`](../../frontend/src/apis/section/index.ts), with the same 180-second timeout as the student client.
- Route: `SectionController.inviteOrAddInstructors`; guard: `SectionOwnershipAuthorizationManager` in `SecurityConfiguration`.
- Service: [`InstructorService`](../../backend/src/main/java/team/projectpulse/instructor/InstructorService.java); entity rule: `Section.addInstructor` (idempotent, the one home for future adding rules); invitation: [`user/userinvitation`](../../backend/src/main/java/team/projectpulse/user/userinvitation/), as in [stu.md](stu.md).

## Sequence

### UC-INS-invite-instructors: invite or add instructors

```mermaid
sequenceDiagram
    actor CA as course admin
    participant F as InviteUsersForm.vue
    participant C as SectionController
    participant I as InstructorService
    participant U as UserService
    participant S as UserInvitationService
    participant E as EmailService
    CA->>F: addresses, Confirm (steps 2-4)
    F->>F: trim, format check, count, Send or Back to edit (steps 5, 6, 9 and 4a, as in stu.md)
    F->>C: POST /sections/{sectionId}/instructors/invite-or-add, courseId, addresses
    Note over C: SectionOwnershipAuthorizationManager, BR-invitations-admin-only
    C->>I: inviteOrAddInstructorsToSection(courseId, sectionId, addresses)
    loop each address, in the order sent (step 10)
        I->>I: strip, lowercase
        I->>U: findUserByEmail
        alt an instructor of the course section (10b)
            I->>I: alreadyExists
        else an instructor not in it
            I->>I: Section.addInstructor, Course.addInstructor, added
        else an account that is not an instructor's (10c)
            I-->>C: IllegalArgumentException, the whole transaction rolls back
            C-->>F: 400 INVALID_ARGUMENT
        else no account
            I->>S: sendEmailInvitations(courseId, sectionId, [address], instructor)
            S->>E: sendInvitationEmail
            S-->>I: invited, or failed (10a)
        end
    end
    I-->>C: added, invited, alreadyExists, failed
    C-->>F: Result
    F-->>CA: Invitation Summary, one list per outcome (step 11)
```

## API contract

| Endpoint or job | Caller (who may) | Request | Success | Errors, by extension |
|---|---|---|---|---|
| `POST /sections/{sectionId}/instructors/invite-or-add` | the course admin who owns the course section (BR-invitations-admin-only) | `courseId` (query), the addresses (body) | 200, `added`, `invited`, `alreadyExists` (10b), `failed` (10a) | 10c: 400 `INVALID_ARGUMENT`, "User with email ... exists but is not an instructor", and everything before it in the batch is rolled back. Not the owner: 403. A `null` entry: 500 |

## Key decisions

- **Decide per address by what the address belongs to.** One form serves both cases, so the course admin need not know who already has an account. Rejected (recorded in #206): a separate "add an existing instructor" use case beside the invitation.
- **Adding goes through the entities.** `Section.addInstructor` keeps both ends of the association in step and is idempotent; `Course.addInstructor` makes the instructor one of the course's too. No explicit save: the course section is loaded in the same transaction and owns the join table.
- **One invitation call per new address, reusing the student path.** `sendEmailInvitations` brings the token reuse, the per-address send isolation (10a), and the CO-ferpa logging with it. Rejected: a separate instructor invitation path.

## Data model

`section_instructor` (owned by `Section.instructors`), `course_instructor`, and `user_invitation` (see [stu.md](stu.md#data-model)). Cited from the SRS's Business Domain Model; no change.

## Reuse & cross-cutting

Authorization by the foundation's `SectionOwnershipAuthorizationManager`; mail by `EmailService` (DE-gmail-smtp); the form, its format check and its count are shared with UC-STU-invite-students ([stu.md](stu.md)).

## Tests

| Use case, flow | Level (unit / integration) | Asserts |
|---|---|---|
| UC-INS-invite-instructors, main flow, added | unit | `InstructorServiceTest.testInviteOrAddInstructorsToSectionAddsAnExistingInstructorToTheCourseSectionAndCourse` |
| main flow, invited | unit | `testInviteOrAddInstructorsToSectionReportsAnInvitedAddressAsInvited` |
| 10b | unit | `testInviteOrAddInstructorsToSectionReportsAnInstructorAlreadyInTheCourseSection` |
| 10c (as built: refused) | unit | `testInviteOrAddInstructorsToSectionRefusesAStudentAddress` |
| 4a, 10a, not the owner | none | no test; the route has no integration test |

## Open questions / risks

Where the code departs from the use case:

- **10c is not built** (OI-54). A non-instructor's address throws mid-batch; invitations emailed earlier in the batch are rolled back and their links are dead.
- **Step 5 and 4a are checked on the page only** (OI-94). The server never checks the format for instructors; a `null` entry returns a 500 and a blank one is reported under "failed".
- **Steps 7 to 9 and 6a are not built** (OI-94): no message preview, no personalization.
- **The 10b heading in the summary reads "Already has an account (not invited again)"**, which is the student meaning; for an instructor, 10b means already an instructor of the course section.
- **An invitation records the `courseId` the caller sent**, not the course section's course (OI-95).
- **A route with no handler.** `SecurityConfiguration` has a rule for `POST /courses/{courseId}/instructors/email-invitations` and `apis/course` has `sendEmailInvitationsToInstructors`, but no controller serves the route and no page calls the client.
