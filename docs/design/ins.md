# Instructor (INS) Design

> Realizes: UC-INS-invite-instructors
> Depends on: BR-invitations-admin-only, CO-ferpa, DE-gmail-smtp
> See: [use cases](../requirements/use-cases.md#instructor), [architectural-design.md](architectural-design.md#shared-foundation-components) (shared-foundation component view, Crosscutting Concepts), [stu.md](stu.md) (the student invitation, which shares the form and the invitation service)
> Captured as built against `main` at `0dc3017` (2026-12-05), then redesigned for extension 10c and the server's format check (OI-54, OI-94); see [Pending redesign](#pending-redesign).

## Overview

A course admin types addresses into the invite form, and each address is handled by what it belongs to: an instructor account is added to the course section and its course at once, an address with no account gets an invitation email whose link leads to UC-ACC-setup-instructor-account, and an account that is not an instructor's is reported and left alone. The work lives in the shared foundation: the `section` slice owns the route, `instructor` owns the decision per address (`InstructorService`, which depends on `SectionService`, never the reverse, since OI-104), the `Section` entity owns adding an instructor, and `user/userinvitation` owns the format check, the invitation, its token, and the email. Nothing here is RAM.

Every address is checked before any is handled, so a batch is either refused whole (4a) or handled whole, and no address can stop the loop partway through.

## Components & classes

```mermaid
classDiagram
    direction LR
    class InviteUsersForm {
        <<frontend, pages/sections, changed>>
        role: student or instructor
        format check and count (shared with stu.md)
        Invitation Summary dialog, notAnInstructor block, 10b heading by role
    }
    class SectionController {
        <<section>>
        inviteOrAddInstructors(courseId, sectionId, emails)
    }
    class InstructorService {
        <<instructor, changed>>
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
        <<user/userinvitation, changed>>
        requireWellFormed(entries) now public
        sendEmailInvitations(courseId, sectionId, emails, role)
    }
    class InvalidEmailAddressesException {
        <<system/exception>>
        addresses
    }
    InviteUsersForm --> SectionController : apis/section inviteOrAddInstructors
    SectionController --> InstructorService
    InstructorService --> SectionService
    InstructorService --> UserInvitationService : requireWellFormed (step 5), then one call per address with no account
    UserInvitationService ..> InvalidEmailAddressesException : throws (4a)
    InstructorService --> UserService : one lookup per address
    InstructorService --> Section : add (step 10)
    InstructorService --> Course : add (step 10)
```

- Page: [`InviteUsersForm.vue`](../../frontend/src/pages/sections/InviteUsersForm.vue), opened from `Sections.vue`; client: `inviteOrAddInstructors` in [`apis/section`](../../frontend/src/apis/section/index.ts), with the same 180-second timeout as the student client; its response type `InviteOrAddInstructorsResponse` gains `notAnInstructor`.
- Route: `SectionController.inviteOrAddInstructors` (unchanged); guard: `SectionOwnershipAuthorizationManager` in `SecurityConfiguration`.
- Service: [`InstructorService`](../../backend/src/main/java/team/projectpulse/instructor/InstructorService.java); entity rule: `Section.addInstructor` (idempotent, the one home for future adding rules); format check, invitation and refusal: [`user/userinvitation`](../../backend/src/main/java/team/projectpulse/user/userinvitation/) and `InvalidEmailAddressesException`, as in [stu.md](stu.md).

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
    I->>I: drop null and blank entries, strip
    I->>S: requireWellFormed(entries) (step 5)
    alt an entry is malformed (4a, the server's check)
        S-->>C: InvalidEmailAddressesException
        C-->>F: 400 INVALID_ARGUMENT, data lists the entries
        F-->>CA: the entries are listed and marked, input kept
    else every entry is well formed
        I->>I: lowercase, drop repeats
        loop each address, in the order sent (step 10)
            I->>U: findUserByEmail
            alt an instructor of the course section (10b)
                I->>I: alreadyExists
            else an instructor not in it
                I->>I: Section.addInstructor, Course.addInstructor, added
            else an account that is not an instructor's (10c)
                I->>I: notAnInstructor, nothing changed, nothing sent
            else no account
                I->>S: sendEmailInvitations(courseId, sectionId, [address], instructor)
                S->>E: sendInvitationEmail
                S-->>I: invited, or failed (10a)
            end
        end
        I-->>C: added, invited, alreadyExists, notAnInstructor, failed
        C-->>F: Result
        F-->>CA: Invitation Summary, one list per outcome (step 11)
    end
```

With `f.smith@tcu.edu; j.smith@abc.edu; b.gates@abc.edu`, where f.smith@tcu.edu has no account, John Smith (`j.smith@abc.edu`) is a student and Bill an instructor not yet in the course section: f.smith@tcu.edu is invited, John is reported under `notAnInstructor`, Bill is added, and the batch commits, so the link sent to f.smith@tcu.edu works.

## API contract

| Endpoint or job | Caller (who may) | Request | Success | Errors, by extension |
|---|---|---|---|---|
| `POST /sections/{sectionId}/instructors/invite-or-add` (changed) | the course admin who owns the course section (BR-invitations-admin-only) | `courseId` (query), the addresses (body) | 200, `added`, `invited`, `alreadyExists` (10b), `notAnInstructor` (10c, new), `failed` (10a): each a list of addresses, lowercased, in the order first sent; a batch left empty by cleaning gets five empty lists | 4a: 400 `INVALID_ARGUMENT`, message "These addresses are not valid email addresses", data lists every malformed entry (trimmed, as typed); nothing is added, saved or sent. 10c is no longer an error. Not the owner: 403 |

## Key decisions

- **Decide per address by what the address belongs to.** One form serves both cases, so the course admin need not know who already has an account. Rejected (recorded in #206): a separate "add an existing instructor" use case beside the invitation.
- **Report and continue for 10c.** An account that is not an instructor's goes under `notAnInstructor` and the loop goes on, as 10c1 says, so the batch commits and every email sent has a live token behind it. Rejected: refusing the batch up front, which would make one wrong address cost the other instructors their place (decided in #206).
- **Check the whole batch before handling any address.** The format check runs once, before the loop, so a malformed entry refuses the batch before anyone is added or emailed. Rejected: relying on `sendEmailInvitations`, which would check each new address in the middle of the loop, after earlier addresses were emailed, and so bring back the dead links 10c removes. `sendEmailInvitations` keeps checking for students only; its comment says the instructor caller has already checked the batch.
- **One copy of the pattern.** `UserInvitationService.requireWellFormed` becomes public and both routes call it, so the student and instructor routes refuse exactly the same entries. Rejected: a second copy in `InstructorService`, and moving the pattern into a new utility class, more movement than one caller justifies.
- **Clean the batch as the student route does.** The use case's format line now matches the student one (empty entries and repeats ignored). Null and blank entries are dropped and the rest trimmed before the check, lowercased and de-duplicated after it, matching [stu.md](stu.md#key-decisions) ("validate trimmed, report as typed"). This removes the 500 on a `null` entry and the blank entry reported under "failed".
- **An instructor account is an `Instructor`.** The account's type decides, as today, whatever its roles (Bingyang's `admin instructor` included) and whether it is deactivated; anything else (a `Student`) goes under `notAnInstructor`. Rejected: reading the roles string, a second definition of the same fact. Whether a deactivated instructor should be added is not something the use case asks; a wrong guess here breaks no requirement.
- **10b is about the course section only.** An instructor already in the course but not in the course section is added, and `Course.addInstructor` changes nothing for him (both ends are sets). The course is always the course section's own (`section.getCourse()`), never the `courseId` the caller sent, which only the invitation records (OI-95).
- **`failed` is anything the invitation call does not report as invited** (10a), as today: an address that gained an account between the lookup and the call lands there too, which tells the course admin to look again rather than claiming an email went out.
- **Adding goes through the entities.** `Section.addInstructor` keeps both ends of the association in step and is idempotent; `Course.addInstructor` makes the instructor one of the course's too. No explicit save: the course section is loaded in the same transaction and owns the join table.
- **One invitation call per new address, reusing the student path.** `sendEmailInvitations` brings the token reuse, the per-address send isolation (10a), and the CO-ferpa logging with it. Rejected: a separate instructor invitation path, and one batch call for all new addresses, which would reorder the loop for no requirement.
- **The summary's 10b heading follows the role.** For an instructor it reads "Already an instructor of this course section (not added again)"; for a student it keeps "Already has an account (not invited again)". The new block reads "Not an instructor's account (not added or invited)" and sits after that one. The confirmation in step 6 keeps its wording ("Send invitations to N addresses?"), since step 6 asks only for the number. Nothing new is logged: the groups go back to the course admin, and a log line would have to name addresses (CO-ferpa).

## Data model

`section_instructor` (owned by `Section.instructors`), `course_instructor` (owned by `Course.instructors`), and `user_invitation` (see [stu.md](stu.md#data-model)). Cited from the SRS's Business Domain Model; no change.

## Reuse & cross-cutting

Authorization by the foundation's `SectionOwnershipAuthorizationManager`; mail by `EmailService` (DE-gmail-smtp); the format check and its refusal from the student invitation ([stu.md](stu.md)); the form's existing 400 handler already lists and marks the entries the server refuses, for either role.

## Tests

| Use case, flow | Level (unit / integration) | Asserts |
|---|---|---|
| UC-INS-invite-instructors, main flow, added | unit | `InstructorServiceTest.testInviteOrAddInstructorsToSectionAddsAnExistingInstructorToTheCourseSectionAndCourse` |
| main flow, invited | unit | `testInviteOrAddInstructorsToSectionReportsAnInvitedAddressAsInvited` |
| main flow, null, blank and repeated entries | unit, `testInviteOrAddInstructorsToSectionDropsNullBlankAndRepeatedEntries` | a `null`, a blank entry and `B.Gates@abc.edu` beside `b.gates@abc.edu` are dropped or merged: no exception, nothing reported for them, Bill handled once |
| 4a, the server's check | unit, `testInviteOrAddInstructorsToSectionRefusesAMalformedEntry` | a batch holding `f.smith@tcu.edu` and `john.doe.tcu.edu` (the use case's bad example) throws `InvalidEmailAddressesException` naming `john.doe.tcu.edu`; no account lookup, nobody added, no invitation sent |
| 4a, the server's check | integration, `SectionIntegrationTest.adminBingyangInviteOrAddInstructorsWithAMalformedEntry` | the same body on course section 2: 400, `INVALID_ARGUMENT`, data lists the entry; `GET /sections/2/instructors` is unchanged and `UserInvitationRepository` holds no row for `f.smith@tcu.edu` |
| 10a | unit, `testInviteOrAddInstructorsToSectionReportsAnAddressThatCouldNotBeEmailed` | an address `sendEmailInvitations` does not report as invited comes back under `failed` |
| 10b | unit | `testInviteOrAddInstructorsToSectionReportsAnInstructorAlreadyInTheCourseSection` |
| 10c | unit, `testInviteOrAddInstructorsToSectionReportsANonInstructorAndContinues` | the batch `f.smith@tcu.edu` (no account), `j.smith@abc.edu` (a student), `b.gates@abc.edu` (an instructor not in the course section): f.smith@tcu.edu invited, j.smith@abc.edu under `notAnInstructor`, Bill added, no exception. Replaces `testInviteOrAddInstructorsToSectionRefusesAStudentAddress` |
| 10c | integration, `adminBingyangInviteOrAddInstructorsWithAStudentAddress` | course section 2, body `j.smith@abc.edu; f.smith@tcu.edu`: 200, `j.smith@abc.edu` under `notAnInstructor`, `f.smith@tcu.edu` under `invited` (or `failed` if Mailpit refuses), and `UserInvitationRepository` holds its row. Bill is already in both seeded course sections, so `added` is covered by the unit test only |
| not the owner | integration, `adminTimInviteOrAddInstructors` | Tim, course admin of another course, on course section 2: 403 |
| the page: summary blocks and headings, 4a from the server | hand check (no frontend tests exist for this area) | each outcome shows its own block, the 10b heading follows the role, a refused entry is listed and marked |

## Open questions / risks

Where the code still departs from the use case after this redesign:

- **Steps 7 to 9 and 6a are not built** (OI-94): no message preview, no personalization. Deciding between amending the use case and building the preview stays with OI-94.
- **An invitation records the `courseId` the caller sent**, not the course section's course (OI-95), for both roles.
- **An address with a pending invitation of the other role is re-invited under this one** (OI-107). The invitation is keyed by address, so inviting as an instructor an address that holds a pending student invitation overwrites its role, course and course section, and keeps its token; the same happens the other way round. This redesign does not change it.
- **Each email goes out before its row commits**, so a link clicked mid-batch is refused until the batch ends (as for students, OI-53).
- **A route with no handler.** `SecurityConfiguration` has a rule for `POST /courses/{courseId}/instructors/email-invitations` and `apis/course` has `sendEmailInvitationsToInstructors`, but no controller serves the route and no page calls the client; removal is recorded in OI-106.

## Pending redesign

### UC-INS-invite-instructors

**Trigger:** extension 10c, added to the use case in #206 (OI-54), and the server-side format check and entry cleaning recorded in OI-94. Behavior changes: a non-instructor's address is reported, not refused; a malformed, `null` or blank entry is refused or dropped before anything happens.

**Changes:**
- `InstructorService.inviteOrAddInstructorsToSection`: drop null and blank entries and strip; call `UserInvitationService.requireWellFormed`; lowercase and drop repeats; in the loop, put a non-instructor's address under `notAnInstructor` instead of throwing; return the five groups.
- `UserInvitationService.requireWellFormed`: `private static` becomes `public static`; its Javadoc and the "The instructor invitation does not check yet (OI-94)" comment in `sendEmailInvitations` are updated.
- `InviteUsersForm.vue`: a `notAnInstructor` block; the 10b heading by role; the catch-block comment that names "inviting a student's address as an instructor" as a failure is updated.
- `apis/section/types.ts`: `notAnInstructor` in `InviteOrAddInstructorsResponse`.

**Replaced decision:** none was recorded; the baseline's throw had no decision behind it (OI-54).

**Tests asserting the old behavior:** `InstructorServiceTest.testInviteOrAddInstructorsToSectionRefusesAStudentAddress` (expects the `IllegalArgumentException`). New rows: see [Tests](#tests).

**Close-out:** OI-54 checked; OI-94 trimmed to the message preview decision; the row moves as the transition table's "A redesign delta is built" line says (Build and Verify from the code and tests, `(redesign pending)` removed), and this entry is deleted.
