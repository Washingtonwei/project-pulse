# Student (STU) Design

> Realizes: UC-STU-invite-students
> Depends on: BR-invitations-admin-only, AS-new-student-accounts, AS-one-section-per-student, CO-ferpa
> See: [use cases](../requirements/use-cases.md#student), [architectural-design.md](architectural-design.md#shared-foundation-components) (shared-foundation component view, Crosscutting Concepts)
> Captured as built against `main` at `51f5ce9` (2026-11-28), then redesigned for the format check and the count (OI-91); the delta is in [Pending redesign](#pending-redesign) until it is built.

## Overview

A course admin invites students to a course section by email; each invitee gets a registration link carrying a token unique to them, and registering (UC-ACC-setup-student-account) consumes it. The work lives in the shared foundation: the `section` slice owns the route, and `user/userinvitation` owns the invitation, its token, and the batch send through the foundation's `EmailService`. Nothing here is RAM.

The flow was built before the design workflow existed. This design keeps that build and adds the two steps it lacked: every address is checked for format, on the page and again on the server, before anything is sent (step 5, extension 4a), and the page shows how many addresses will be invited and asks once more before sending (steps 6 and 7).

## Components & classes

```mermaid
classDiagram
    direction LR
    class InviteUsersForm {
        <<frontend, pages/sections, changed>>
        Tagify input split on semicolons, marks malformed tags
        role: student or instructor
        confirmation step with the count
        Invitation Summary dialog
    }
    class emailAddress {
        <<frontend, utils, new>>
        EMAIL_ADDRESS_PATTERN
        normalizeEmailAddresses(entries)
    }
    class SectionController {
        <<section>>
        sendEmailInvitationsToStudents(courseId, sectionId, emails)
    }
    class UserInvitationService {
        <<user/userinvitation, changed>>
        sendEmailInvitations(courseId, sectionId, emails, role)
        requireWellFormed(entries) new
        createUserInvitation(email, courseId, sectionId, role)
        validateUserInvitation(...)
    }
    class InvalidEmailAddressesException {
        <<system/exception, new>>
        addresses
    }
    class UserInvitation {
        <<entity>>
        email PK
        courseId
        sectionId
        token
        role
    }
    class EmailService {
        <<system>>
        sendInvitationEmail(invitation)
    }
    class UserRepository {
        findByEmailIn(emails)
    }
    InviteUsersForm --> emailAddress
    InviteUsersForm --> SectionController : apis/section sendEmailInvitationsToStudents
    SectionController --> UserInvitationService
    UserInvitationService ..> InvalidEmailAddressesException : throws (4a)
    UserInvitationService --> UserInvitation : save, reuse token
    UserInvitationService --> UserRepository : who already has an account
    UserInvitationService --> EmailService
```

- Page: [`InviteUsersForm.vue`](../../frontend/src/pages/sections/InviteUsersForm.vue), opened from `Sections.vue`; client: `sendEmailInvitationsToStudents` in [`apis/section`](../../frontend/src/apis/section/index.ts), with its 180-second timeout override. The pattern and the normalization go in a new `frontend/src/utils/emailAddress.ts`.
- Route: `SectionController.sendEmailInvitationsToStudents` (unchanged); guard: `SectionOwnershipAuthorizationManager` in `SecurityConfiguration`.
- Service and entity: [`user/userinvitation`](../../backend/src/main/java/team/projectpulse/user/userinvitation/). The refusal is a new `InvalidEmailAddressesException` in `system/exception`, answered by a new handler in `ExceptionHandlerAdvice`.

The form also serves UC-INS-invite-instructors through its role choice, so the page-side check and count apply to both roles. The server-side check is on the student route only; the instructor route gets its own when that use case is designed (OI-94).

## Sequence

### UC-STU-invite-students: invite students

```mermaid
sequenceDiagram
    actor CA as course admin
    participant F as InviteUsersForm.vue
    participant C as SectionController
    participant S as UserInvitationService
    participant U as UserRepository
    participant E as EmailService
    CA->>F: types addresses, a semicolon ends each tag (steps 2-4)
    CA->>F: Confirm
    F->>F: normalizeEmailAddresses, then test each against the pattern (step 5)
    alt an entry is malformed (4a)
        F-->>CA: the bad tags are marked and listed, input kept (4a1, 4a2)
    else every entry is well formed
        F-->>CA: Send invitations to N addresses? (step 6)
        alt Back to edit (step 7)
            CA->>F: returns to step 4, input kept
        else Send
            F->>C: POST /sections/{sectionId}/students/email-invitations, courseId, addresses
            Note over C: SectionOwnershipAuthorizationManager, BR-invitations-admin-only
            C->>S: sendEmailInvitations(courseId, sectionId, addresses, student)
            S->>S: trim, drop blank, requireWellFormed (step 5)
            alt an entry is malformed (4a, the server's check)
                S-->>C: InvalidEmailAddressesException
                C-->>F: 400 INVALID_ARGUMENT, data lists the entries
                F-->>CA: the entries are listed, input kept
            else every entry is well formed
                S->>S: lowercase, drop repeats
                S->>U: findByEmailIn (one query for the batch)
                loop each address (step 8)
                    alt already has an account (8b)
                        S->>S: alreadyExists, no row, no email
                    else
                        S->>S: createUserInvitation, reusing any token the address holds
                        S->>E: sendInvitationEmail
                        alt the send throws (8a)
                            S->>S: failed, the row is kept
                        else
                            S->>S: invited
                        end
                    end
                end
                S-->>C: invited, failed, alreadyExists
                C-->>F: Result
                F-->>CA: Invitation Summary, one list per outcome
            end
        end
    end
```

N is the number of distinct addresses left after spaces, empty entries, and repeats are dropped, computed the way the server will compute it. It includes addresses that turn out to have an account already (8b), which the page cannot know before sending; the summary reports those.

## API contract

| Endpoint or job | Caller (who may) | Request | Success | Errors, by extension |
|---|---|---|---|---|
| `POST /sections/{sectionId}/students/email-invitations` (changed) | the course admin who owns the course section (BR-invitations-admin-only) | `courseId` (query), the addresses (body) | 200, `invited`, `failed` (8a), `alreadyExists` (8b) | 4a: 400 `INVALID_ARGUMENT`, message "These addresses are not valid email addresses", data lists every malformed entry (trimmed, as typed); nothing is saved or sent. Not the owner: 403 |

## Key decisions

- **Normalize at the edge.** Every address is trimmed and lowercased once, on the way in, because it is the invitation's primary key, the student's username, and the value the link carries. Rejected: comparing case-insensitively wherever an address is touched, which leans on the column collation and fails the first place someone forgets.
- **A re-invite reuses the token.** The row is keyed by address, so a fresh token would silently break the link already in the student's inbox, which is exactly what re-sending an apparently failed batch did (OI-53). Rejected: a new token per invitation.
- **One address's failure stays with that address (8a).** The send is caught per address and reported under `failed`. Rejected: letting the exception escape, which rolled back the rows of everyone already emailed and left them holding dead links.
- **One account lookup for the batch (8b).** `findByEmailIn` is called once, not per address. The skip is about a link that would dead-end; it is not what prevents duplicate accounts (the registration page's check-email call is).
- **The batch is synchronous.** One SMTP round trip per address inside one request, bounded by the client's 180-second override and the platform's 230-second limit. Rejected for now: a queue with progress, more machinery than a once-a-semester use case has justified (OI-53).
- **A malformed entry refuses the whole batch.** Nothing is saved or sent until every entry passes, which is what 4a2 describes: the course admin corrects the list and confirms again. Rejected: inviting the good addresses and reporting the bad ones beside `failed`, which turns one typo into a partly sent batch that the course admin then has to re-send around.
- **The check runs on the page and on the server; the server is the authority.** The page marks each bad tag where it sits, which is the "location" 4a1 asks for. The server repeats the check because the body is a plain list any client can send ("validate what comes from outside and refuse what fails"). Rejected: the page alone, which leaves the route unguarded, and the server alone, which can only answer after a round trip with a list. The cost is two copies of one pattern, in `utils/emailAddress.ts` and `UserInvitationService`; both sides test the same examples, taken from the use case.
- **An explicit check, not Bean Validation on the list.** Rejected: `@Valid` with `List<@Email String>`. It runs before normalization, so an address pasted with a leading space would be refused, contradicting the Associated Information; and it raises `HandlerMethodValidationException`, which `ExceptionHandlerAdvice` does not answer as a 400 today.
- **The pattern is the simplest that rejects the spec's bad examples.** One `@`, at least one character on each side, and no whitespace or `;` anywhere: `^[^\s@;]+@[^\s@;]+$`. That refuses `john.doe.tcu.edu` and `john.doe@tcu.edu f.smith@tcu.edu` and accepts every good example. Rejected: requiring a dot in the domain, or a full RFC 5322 check, since nothing in the spec or the seed data needs either. It would be insufficient if typos like `j.smith@tcu` became common; today such an address passes, bounces or not, and shows up under 8a or the pending invitations.
- **Validate trimmed, report as typed.** The check runs after trimming and dropping empty entries but before lowercasing, so the refusal lists each entry as the course admin typed it. The page sends what was typed (trimmed, not lowercased), so that list means something to the course admin. The data is a bare list of strings, in input order, each malformed entry once. Both sides trim and test whitespace the same way: the server trims with `^\s+|\s+$` and tests with the pattern, both compiled with `UNICODE_CHARACTER_CLASS`, which match JavaScript's `trim()` and `\s`, so a roster pasted with a no-break space gets the same answer on both sides. Rejected: `String.strip()` and `trim()`, which both keep a no-break space that JavaScript's `trim()` removes.
- **Every tag stays in the input until the course admin removes it.** On Confirm the form reads `tagify.value`, then marks the tags that fail. Rejected: Tagify's `pattern` option, which by default drops a failing tag and fires `invalid` instead of `add`. That would lose the input 4a2 says the course admin corrects, and the check would see only the good tags and send a partial batch. Also rejected: the form's own list fed by the `add` and `remove` callbacks, which an in-place edit of a tag does not update.
- **`normalizeEmailAddresses` lowercases only to drop repeats and to count.** `A.Lee@abc.edu` and `a.lee@abc.edu` count once, as the server invites them once, but the list sent is the typed entries.
- **The count is computed on the page.** Rejected: a dry-run route that could also report 8b before sending. Step 6 asks only for the number, and a second contract is not worth it for a use case run once a year.

## Data model

`user_invitation` (`UserInvitation`): one row per outstanding invitation, keyed by address, deleted at registration. Cited from the SRS's Business Domain Model; no change.

## Reuse & cross-cutting

Authorization by the foundation's `SectionOwnershipAuthorizationManager`; mail by `EmailService` (DE-gmail-smtp); logs name the course section, not the address (CO-ferpa). The refusal reuses the `Result` envelope and `StatusCode.INVALID_ARGUMENT`, and the shared Axios instance already toasts a 400's message, so the form adds only the inline list.

## Tests

| Use case, flow | Level (unit / integration) | Asserts |
|---|---|---|
| UC-STU-invite-students, main flow | unit, integration | `UserInvitationServiceTest.testSendEmailInvitations`; `SectionIntegrationTest.adminBingyangTestSendEmailInvitations` |
| main flow, spaces, empty entries, and repeats ignored | unit | `testSendEmailInvitationsIgnoresBlankEntriesAndDuplicates` |
| main flow, the use case's good examples pass | unit | each of the three good examples in the Associated Information, split on `;`, is invited in full (the trailing `;` leaves no entry) |
| main flow, a no-break space is trimmed as the page trims it | unit | `testSendEmailInvitationsTrimsANoBreakSpaceBeforeTheCheck` |
| main flow, a re-invite keeps the token | unit | `testSendEmailInvitationsKeepsTheTokenOfAnExistingInvitation` |
| 4a, the server's check | unit | a batch holding `v.gordon@abc.edu`, `john.doe.tcu.edu`, and `john.doe@tcu.edu f.smith@tcu.edu` throws, naming exactly the last two; no invitation is saved, no account lookup runs, no email is sent |
| 4a, the server's check | integration | the same body on the route: 400, `INVALID_ARGUMENT`, data lists the two entries; the pending invitations of the course section are unchanged |
| 4a and steps 5 to 7, the page | hand check (no frontend tests exist for this area) | a malformed tag is marked and listed and nothing is sent; with every tag well formed, the count matches the distinct addresses; Back to edit keeps the input; Send posts and shows the summary |
| 8a | unit | `testSendEmailInvitationsContinuesAfterOneAddressFails`, `testSendEmailInvitationsLogsAFailureWithoutTheAddress` |
| 8b | unit, integration | `testSendEmailInvitationsSkipsAnAddressThatAlreadyHasAnAccount`; `adminBingyangInvitesAStudentWhoHasAlreadyRegistered` |
| not the owner | integration | `adminTimTestSendEmailInvitations` |

## Open questions / risks

- **Each email goes out before its row commits,** so a link clicked mid-batch is refused until the batch ends (OI-53). The format check runs before the loop, so it adds nothing to that window.
- **`courseId` comes from the caller, and the address is not encoded in the link** (OI-95). The pattern accepts a `+`, which the link would turn into a space; no seeded or TCU address has one.

## Pending redesign

### UC-STU-invite-students

- **Trigger:** spec PR #188 (`005050e`, OI-91) kept the format check and the count and dropped the message preview and personalization. Behavior changes.
- **Interactions that change:** the page checks and counts before it sends, and asks a second time (steps 5 to 7); the server refuses a batch holding a malformed entry before saving or sending anything (4a).
- **Components:** `InviteUsersForm.vue`: on Confirm, read `tagify.value` and mark the failing tags (no Tagify `pattern` option); an input with nothing left after normalizing keeps today's "Please enter at least one email address" message; the confirmation step is an `ElMessageBox.confirm` with Send and Back to edit, where closing it means Back to edit and `submitting` guards Send; a 400 whose `data` is a list shows the list inline and adds no toast of its own (the interceptor already shows the message), and any other error keeps the generic failure message; new `utils/emailAddress.ts`; `UserInvitationService.sendEmailInvitations` gains `requireWellFormed`, applied when the role is `student`; new `InvalidEmailAddressesException` (a `RuntimeException` carrying the list) and its own handler in `ExceptionHandlerAdvice`.
- **Contract:** the route gains its 4a error (400 `INVALID_ARGUMENT` with the list).
- **Decisions added:** refuse the whole batch; check on both sides; explicit check, not Bean Validation; the pattern; validate trimmed, report as typed; count on the page. None is superseded.
- **Tests:** the rows for the good examples, the two 4a rows, and the page hand check are new. No existing test asserts the old behavior: every current test sends well-formed addresses, and they stay as they are.
