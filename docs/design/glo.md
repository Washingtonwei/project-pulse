# Glossary (GLO) Design

> Realizes: UC-GLO-create-term and UC-GLO-rename-term, the artifact key and the version check only; UC-GLO-edit-term-definition
> Depends on: BR-artifact-key-unique, BR-edit-lock-required, BR-glossary-term-unique, BR-team-scoped-access, DI-artifact-key-assignment, DI-concurrency-control, FR-AI-degradation, SEC-llm-data-minimization
> See: [use cases](../requirements/use-cases.md#glossary), [art.md](art.md#artifact-keys) (the artifact key machinery every type shares), [architectural-design.md](architectural-design.md#ram-components) (RAM component view)
> History: first written 2026-11-24, for name-based artifact keys (spec PR #164). 2026-12-03: UC-GLO-edit-term-definition captured as built, then both saves redesigned to refuse a stale version (spec PR #194) and to keep notes (OI-97), and built the same day. The rest of the glossary was built before this workflow and is not designed here yet.

## Scope

This doc covers how a glossary term gets and renames its artifact key, and how its definition is changed. The glossary's other behavior (finding, viewing, deleting, the term-name rules) was built before the design workflow and is not recorded here; it is designed when a glossary use case is next changed.

Not covered: the rename preview and the term-name uniqueness of UC-GLO-rename-term, which the built code does not do yet; they are outside the key work.

## Overview

A glossary term is a requirement artifact of type `GLOSSARY_TERM`, with no document section home. Its key is `GLO-<slug>`, chosen by the student through the shared key field, and checked by the same service methods as every other artifact's ([art.md](art.md#artifact-keys)). Creating a term no longer mints `GLO-n`: `GlossaryService` passes the key the request carries to `RequirementArtifactService.createRequirementArtifact`. Renaming a term leaves the key alone; the rename dialog shows the current key, and a changed slug is a deliberate key rename through `renameKey`. Changing a definition is a single Save on the term's page, which writes the term's content and notes and nothing else. A glossary term has no lock (BR-edit-lock-required): both saves carry the version of the term the student last read, and the service refuses one a teammate has since changed.

## Components & classes

- **Changed:** [`GlossaryService`](../../backend/src/main/java/team/projectpulse/ram/glossary/GlossaryService.java) (create takes the key from the request; rename calls `renameKey` when the key changed), [`RamGlossary.vue`](../../frontend/src/pages/ram/RamGlossary.vue) (the create and rename dialogs each get `ArtifactKeyField`).
- **Key work, unchanged:** [`GlossaryController`](../../backend/src/main/java/team/projectpulse/ram/glossary/GlossaryController.java) needed no change for keys: its routes already convert the body through `RequirementArtifactDtoToRequirementArtifactConverter`, which now maps `artifactKey`. (It changed for the version check, below.)
- **Definition:** `GlossaryController.updateGlossaryTermDefinition` → `GlossaryService.updateGlossaryTermDefinition`, which loads the term by id, team and type (`findByIdAndTeamTeamIdAndType`) and copies the content and notes; `RamGlossary.vue` `saveDefinition` sends the whole term it last read.
- **Version check (changed):** both `GlossaryController` PATCH handlers pass `glossaryTermDto.version()` separately, as `RequirementArtifactController.updateRequirementArtifact` does; both `GlossaryService` methods take it as `expectedVersion`, load the term with `findGlossaryTermById`, check the version with `VersionCheck.requireCurrent`, then `saveAndFlush`. **New in `RamGlossary.vue`:** on a 409, `saveDefinition` and `renameTerm` re-read the term (`showCurrentTerm`), show it only if it is still the open term (`showTerm`), and warn (`warnStale`), modelled on the 409 reaction in `RamDocumentEditor.vue`. **Reused:** `ExceptionHandlerAdvice.handleOptimisticLock` (409), `RequirementArtifactRejectedException` (400), `getGlossaryTermById`. **Unchanged:** `RequirementArtifactDtoToRequirementArtifactConverter`, which keeps leaving the version out.
- **Reused:** everything in [art.md, Artifact keys](art.md#artifact-keys): `ArtifactKeys`, `RequirementArtifactService.createRequirementArtifact`, `renameKey`, `findKeyHolder`, the key-holder and key-suggestion routes, and `ArtifactKeyField.vue`.

## Sequence

### Creating and renaming a term's key

```mermaid
sequenceDiagram
  actor S as Student
  participant G as RamGlossary.vue
  participant C as GlossaryController
  participant GS as GlossaryService
  participant R as RequirementArtifactService
  S->>G: term, definition, and the key through ArtifactKeyField (Suggest sends the term as title and the definition as content)
  G->>C: POST glossary-terms with title, content, notes, artifactKey
  C->>GS: saveGlossaryTerm(teamId, term)
  GS->>R: createRequirementArtifact: GLO- prefix and format (4a), holder (4b), flush (8a)
  R-->>G: the term with its key
  S->>G: Rename: a new term name, and the key, which starts as the current one
  G->>G: a changed slug shows the reminder that mentions of the old key in free text keep it (before step 6)
  G->>C: PATCH glossary-terms/{id}/rename with title and artifactKey
  C->>GS: renameGlossaryTerm(teamId, id, update, version)
  GS->>GS: load, then the version as below (8b)
  GS->>R: renameKey, only if the key changed: format (4b), holder (4c), flush (8a)
  GS-->>G: the term, renamed, the key unchanged unless the student changed it
```

### Changing a term's definition, and refusing a stale save

The version steps apply to the rename above as well (8b), in the same place: after the load, before anything is written.

```mermaid
sequenceDiagram
  actor S as Student
  participant G as RamGlossary.vue
  participant C as GlossaryController
  participant GS as GlossaryService
  S->>G: edits the definition of the open term and clicks Save (steps 3 to 8 in one action)
  G->>C: PATCH glossary-terms/{id} with the term as last read, version included
  C->>GS: updateGlossaryTermDefinition(teamId, id, update, version)
  GS->>GS: load by id, team and GLOSSARY_TERM, 404 if not the team's term
  GS->>GS: no version, 400. A version other than the stored one, OptimisticLockException (9a)
  GS->>GS: copy content and notes only, saveAndFlush
  GS-->>G: the term with its new version (step 9), shown in the page and the list
  alt 409, a teammate saved first (9a1, 8b1)
    G->>C: GET glossary-terms/{id}
    G-->>S: the current name, key and definition replace the page, with a warning to reapply (9a2, 8b2)
  end
```

## API contract

| Endpoint | Caller (who may) | Request | Success | Errors |
|---|---|---|---|---|
| `POST /teams/{teamId}/glossary-terms` (changed) | team member | adds `artifactKey` (required, `GLO-` and a slug) | the term with its key | 400 a missing or malformed key (4a); 400 a key another artifact of the team holds, with the holder as `data` (4b, 8a) |
| `PATCH /teams/{teamId}/glossary-terms/{glossaryTermId}/rename` (changed) | team member | adds `artifactKey` (required: the current key, or a new one); adds `version` (required, the term as last read) | the term, with its new version | 404 not the team's glossary term; 400 no version; 409 a stale version (8b); 400 a malformed new key (4b); 400 a new key another artifact holds, with the holder as `data` (4c, 8a) |
| `PATCH /teams/{teamId}/glossary-terms/{glossaryTermId}` (changed) | team member | `content`, `notes`, and `version` (required, the term as last read); any other field is ignored | the term, with its new version | 404 not the team's glossary term; 400 no version; 409 a stale version (9a) |

The messages are the shared ones in [art.md, Refusals](art.md#refusals).

## Key decisions

- **Renaming the term never renames the key on its own.** UC-GLO-rename-term asks for that: a key changes only when the student chooses to. Rejected: deriving the key from the term again on every rename, which would silently change a key that traceability views and free text already show.
- **The rename sends the key every time.** One body shape, and the service compares it with the stored key, so an unchanged key is neither checked nor written. Rejected: an optional field, which makes a missing key ambiguous (keep it, or clear it).
- **The service compares the version the student read, explicitly.** `@Version` alone checks against the version the service itself just loaded, so it never sees a teammate's earlier save. Rejected: mapping `version` in the converter, which also feeds the create routes (a non-null version makes Spring Data treat a new term as existing), and which the service would ignore anyway, since it copies fields onto the loaded term.
- **Load first, then check the version.** Another team's term is 404 whether or not the body carries a version, so the cross-team refusal never depends on the body. Rejected: `updateRequirementArtifact`'s order (no version is 400 before the load), which would answer another team's term with 400.
- **One version for the whole term.** A rename and a definition change made at the same time conflict, though they touch different fields. Rejected: merging by field, which no extension asks for, for a record this small.
- **The definition save also saves the notes (OI-97).** The page has always offered the field, and every other requirement artifact's notes are editable. Rejected: making the field read-only on the glossary page, which leaves terms the only artifacts whose notes cannot change after creation.
- **On a 409 the page shows the current term in place of what the student typed**, as the document editor does for UC-ART-edit-artifact 10a and as 9a1 and 8b1 say. Rejected: keeping the draft beside the current text, a merge view that costs more than retyping a definition. A long definition makes retyping costly after all; keeping the refused text in every version-checked editor alike is OI-98.
- **Both saves `saveAndFlush`,** so the returned term carries the new version the page sends next, as `updateRequirementArtifact` does. The rename returns the loaded term after that flush, even when `renameKey` has already saved it, so the version it returns is the stored one.
- **Superseded 2026-12-03:** the version check is now `VersionCheck.requireCurrent`, shared by every versioned save ([art.md, Version checks](art.md#version-checks)); a missing version throws `VersionRequiredException`, and the messages below are its pattern. Was: **The refusals reuse `updateRequirementArtifact`'s exceptions.** No version: `RequirementArtifactRejectedException` (400), "The glossary term's version is required to save a change." Stale: `jakarta.persistence.OptimisticLockException`, "This glossary term has been changed by someone else. Please refresh and try again.", which `ExceptionHandlerAdvice.handleOptimisticLock` answers with 409. The version is an `Integer`, compared with `equals`.
- **The page's own warning names what happened.** The 409's message is the generic one from `handleOptimisticLock` (the specific text is in `data`), and the shared Axios instance toasts it, as it does for the document editor. The page then adds "Someone else changed this term. Its current text is now shown; reapply your change.", or, when the re-read failed, asks the student to reload the page, and when the student has opened another term meanwhile, names the term whose change was not saved. Rejected: suppressing the shared toast, which no other page does.
- **After a 409 the student is back where the extension sends her.** The definition fields stay editable, showing the current term (9a2, step 5). The rename dialog stays open, with its fields reset to the current name and key (8b2, step 3).

## Tests

| Use case, flow | Level | Asserts |
|---|---|---|
| UC-GLO-create-term, key | integration | A term sent with `GLO-peer-evaluation` is stored with that key |
| UC-GLO-create-term, 4a | integration | A missing key, `GLO-Peer`, and `FR-peer` are each refused with 400; nothing is stored |
| UC-GLO-create-term, 4b | integration | A key another artifact of the team holds is refused with 400 naming it |
| UC-GLO-create-term, title length (4a) | integration | A 1,001-character term is refused with 400 keyed to `title`; a 1,000-character term is stored ([art.md, Title length](art.md#title-length)) |
| UC-GLO-rename-term, title length (4b) | integration | A 1,001-character new term name is refused with 400 and the term is unchanged; 1,000 characters renames it |
| UC-GLO-rename-term, key kept | integration | A new term name with the current key renames the term and keeps the key |
| UC-GLO-rename-term, key renamed (4b, 4c) | integration | A free new key is stored; a malformed one and a held one are refused, and the term's name and key are both unchanged |
| UC-GLO-edit-term-definition, main | integration | A new definition and notes sent with the current version are stored and returned with the next version; the body's type, key and title are ignored |
| UC-GLO-edit-term-definition, 9a | integration | A stale version is refused (`OptimisticLockException`) and the definition is unchanged; no version is refused with 400 and nothing is written |
| UC-GLO-rename-term, 8b | integration | A rename with a stale version throws `OptimisticLockException`, and the term's name and key are both unchanged; no version is refused with 400 |
| UC-GLO-rename-term, key renamed, then saved again | integration | After a rename that changes the key, a definition save with the returned version succeeds (the returned version is the stored one) |
| Both, over HTTP | controller (`GlossaryControllerTest`, MockMvc) | A stale version answers 409; another team's term stays 403 by URL and 404 through the own team's URL, with no version in the body |
| Both, on the page | manual, recorded in the PR | Two browsers on one term: the second save shows the warning and the first student's text |
| Rename dialog | manual, recorded in the PR | The key starts as the current one; a changed slug shows the reminder; Suggest uses the new term name and the definition |

## Open questions / risks

- **The rest of UC-GLO-rename-term is not built:** the reference preview (steps 5 and 7) and the term-name uniqueness check (4a). Out of scope here; the key work does not depend on them.
- **UC-GLO-edit-term-definition, where the code departs from the spec:**
  - Steps 6 to 8 (validate, show, confirm) are one Save click; no validation rule is stated for Definition, so 6a has nothing to check.

## Pending redesign

### UC-GLO-create-term

- **Trigger and changes:** spec PR #226 (issue #225): a term is at most 1,000 characters (4a). The limit, the 400's message and the counter on the new term field are the shared change in [art.md, Title length](art.md#title-length); the glossary routes already take `RequirementArtifactDto`, so nothing glossary-specific changes on the server. No test asserts the old limit.

### UC-GLO-rename-term

- **Trigger and changes:** as UC-GLO-create-term, for the new term name (4b), with the counter on the rename field. No test asserts the old limit.
