# Student (STU) Design

> Realizes: UC-STU-invite-students
> Depends on: BR-invitations-admin-only, AS-new-student-accounts, AS-one-section-per-student, CO-ferpa
> See: [use cases](../requirements/use-cases.md#student), [architectural-design.md](architectural-design.md#shared-foundation-components) (shared-foundation component view, Crosscutting Concepts)
> Captured as built against `main` at `51f5ce9` (2026-11-28).

## Overview

A course admin invites students to a course section by email; each invitee gets a registration link carrying a token unique to them, and registering (UC-ACC-setup-student-account) consumes it. The work lives in the shared foundation: the `section` slice owns the route, and `user/userinvitation` owns the invitation, its token, and the batch send through the foundation's `EmailService`. Nothing here is RAM.

This document captures the design the code embodied before the workflow existed. It departs from the use case in two places, flagged where they occur: no address is checked for format (step 5, extension 4a), and no count or second confirmation comes before the send (steps 6 and 7).

## Components & classes

```mermaid
classDiagram
    direction LR
    class InviteUsersForm {
        <<frontend, pages/sections>>
        Tagify input split on semicolons
        role: student or instructor
        Invitation Summary dialog
    }
    class SectionController {
        <<section>>
        sendEmailInvitationsToStudents(courseId, sectionId, emails)
    }
    class UserInvitationService {
        <<user/userinvitation>>
        sendEmailInvitations(courseId, sectionId, emails, role)
        createUserInvitation(email, courseId, sectionId, role)
        validateUserInvitation(...)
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
    InviteUsersForm --> SectionController : apis/section sendEmailInvitationsToStudents
    SectionController --> UserInvitationService
    UserInvitationService --> UserInvitation : save, reuse token
    UserInvitationService --> UserRepository : who already has an account
    UserInvitationService --> EmailService
```

- Page: [`InviteUsersForm.vue`](../../frontend/src/pages/sections/InviteUsersForm.vue), opened from `Sections.vue`; client: `sendEmailInvitationsToStudents` in [`apis/section`](../../frontend/src/apis/section/index.ts), with its 180-second timeout override.
- Route: `SectionController.sendEmailInvitationsToStudents`; guard: `SectionOwnershipAuthorizationManager` in `SecurityConfiguration`.
- Service and entity: [`user/userinvitation`](../../backend/src/main/java/team/projectpulse/user/userinvitation/).

The form also serves UC-INS-invite-instructors through its role choice; that use case is not designed here.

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
    Note over F: no format check, no count (departs from steps 5-7)
    F->>C: POST /sections/{sectionId}/students/email-invitations, courseId, addresses
    Note over C: SectionOwnershipAuthorizationManager, BR-invitations-admin-only
    C->>S: sendEmailInvitations(courseId, sectionId, addresses, student)
    S->>S: trim, lowercase, drop blank, drop repeats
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
```

## API contract

| Endpoint or job | Caller (who may) | Request | Success | Errors, by extension |
|---|---|---|---|---|
| `POST /sections/{sectionId}/students/email-invitations` | the course admin who owns the course section (BR-invitations-admin-only) | `courseId` (query), the addresses (body) | 200, `invited`, `failed` (8a), `alreadyExists` (8b) | 4a: none, nothing is checked; not the owner: 403 |

## Key decisions

- **Normalize at the edge.** Every address is trimmed and lowercased once, on the way in, because it is the invitation's primary key, the student's username, and the value the link carries. Rejected: comparing case-insensitively wherever an address is touched, which leans on the column collation and fails the first place someone forgets.
- **A re-invite reuses the token.** The row is keyed by address, so a fresh token would silently break the link already in the student's inbox, which is exactly what re-sending an apparently failed batch did (OI-53). Rejected: a new token per invitation.
- **One address's failure stays with that address (8a).** The send is caught per address and reported under `failed`. Rejected: letting the exception escape, which rolled back the rows of everyone already emailed and left them holding dead links.
- **One account lookup for the batch (8b).** `findByEmailIn` is called once, not per address. The skip is about a link that would dead-end; it is not what prevents duplicate accounts (the registration page's check-email call is).
- **The batch is synchronous.** One SMTP round trip per address inside one request, bounded by the client's 180-second override and the platform's 230-second limit. Rejected for now: a queue with progress, more machinery than a once-a-semester use case has justified (OI-53).

## Data model

`user_invitation` (`UserInvitation`): one row per outstanding invitation, keyed by address, deleted at registration. Cited from the SRS's Business Domain Model; no change.

## Reuse & cross-cutting

Authorization by the foundation's `SectionOwnershipAuthorizationManager`; mail by `EmailService` (DE-gmail-smtp); logs name the course section, not the address (CO-ferpa).

## Tests

| Use case, flow | Level (unit / integration) | Asserts |
|---|---|---|
| UC-STU-invite-students, main flow | unit, integration | `UserInvitationServiceTest.testSendEmailInvitations`; `SectionIntegrationTest.adminBingyangTestSendEmailInvitations` |
| main flow, spaces, empty entries, and repeats ignored | unit | `testSendEmailInvitationsIgnoresBlankEntriesAndDuplicates` |
| main flow, a re-invite keeps the token | unit | `testSendEmailInvitationsKeepsTheTokenOfAnExistingInvitation` |
| 4a | none | not built |
| 8a | unit | `testSendEmailInvitationsContinuesAfterOneAddressFails`, `testSendEmailInvitationsLogsAFailureWithoutTheAddress` |
| 8b | unit, integration | `testSendEmailInvitationsSkipsAnAddressThatAlreadyHasAnAccount`; `adminBingyangInvitesAStudentWhoHasAlreadyRegistered` |
| not the owner | integration | `adminTimTestSendEmailInvitations` |

## Open questions / risks

- **Each email goes out before its row commits,** so a link clicked mid-batch is refused until the batch ends (OI-53).
- **`courseId` comes from the caller and the address is not encoded in the link** (OI-95).
