---
description: Implement a use case from its approved design: plan, code, and test from the area's docs/design doc. Run /design first.
argument-hint: <UC-ID> | <subsystem> | <FR-ID>  (e.g. /implement UC-DOC-create-use-case, /implement AI proxy)
---

# /implement: Implement a use case, a subsystem, or a non-use-case FR from its design

Take the target named in `$ARGUMENTS` (a use case such as `UC-DOC-create-use-case`, or a subsystem or non-use-case FR, see below) and drive it from its **design-of-record** to working, tested code. This is the second build stage: `/design` wrote the Level-2 doc under `docs/design/`; this command builds it. The use case is the contract, the linked FRs are the acceptance criteria, the glossary fixes the vocabulary, and the **design doc is the how**.

**Precondition: the design exists.** Confirm there is something approved to build: the row reads `📐 Designed`, or its Design cell carries `(redesign pending)`. A design doc whose *Realizes* header lists the target is not enough on its own; an as-built design lists what is already built and has nothing to implement. **If not, stop and send the developer to `/design`** (or offer to switch to designing). Never design on the fly in the code stage.

**Precondition: a fresh session.** The build reads the merged design, not the conversation that produced it. If this session carries the `/design` conversation or unrelated work, ask the developer to `/clear` and start again. Anything the documents leave unanswered is a design gap: ask, fix `docs/design/<area>.md` on this branch (Phase 3, step 4), and name it under Reviewer focus. The session continues across the trunk pause; clearing happens between gates, not within one.

**Challenge the spec and the design** (root `CLAUDE.md`, *The spec is authoritative but not infallible*). When a step is ambiguous, an assumption breaks against the code, the spec and the design disagree, or an approach is stale or not the best way, ask or push back: for a spec defect propose the doc edit (`docs/CLAUDE.md`, then `/spec-build`), for a design defect update `design/<area>.md` (`docs/design/README.md`). Never silently comply or invent. **Shouting means saying it, not doing it:** a better way the use case does not need is proposed, never built unasked.

## Implementing a subsystem or a non-use-case FR

The target can be the same handle `/design` was given: a subsystem name or one FR ID. Its design is the heading named after it in the `<area>.md` of its FR family, whose *Realizes* header lists the requirement set. The phases apply with these substitutions:

| | For a use case | For a subsystem or FR |
|---|---|---|
| **Precondition** | the UC row | the realized FRs' rows in the *Non-use-case FR traceability* matrix read `📐 Designed` or carry `(redesign pending)`; no design names it: send to `/design` |
| **What to read** | the use case | each realized FR in the SRS and every requirement the *Realizes* and *Depends* header names; Phase 2 and Traces to name those FRs or the subsystem |
| **Acceptance criteria** | main flow + every extension | each "shall" clause and stated condition, as the design's test list enumerates them; an untested clause is an untested requirement |
| **Callers** | n/a | build only the caller-facing behavior the design lists; a caller use case gets its own `/implement` run |
| **Record** | the UC row | each realized FR's row (Design, Code, Tests, Build, Verify); `SI-*`, `CO-*`, `DI-*` and quality attributes have no row |

**No argument?** Ask which to implement, or list candidates in **Release** order: rows of either matrix whose Build is `📐 Designed`, and every row whose Design cell reads `(redesign pending)`.

The design was approved in `/design`, so there is **no second approval gate on it**. The command pauses once, **after the trunk commit** (Phase 3), and stops before any code when the target needs a refactor the design does not name. Otherwise only trouble stops it: a contradiction or an unsettled decision, which you raise rather than guess.

## Phase 1: Understand the spec and the design (read only)

1. **The design-of-record**, `docs/design/<area>.md`: its diagrams, components, decisions, and data delta are the plan. Skim the architecture-of-record's Container Diagram and RAM component view so you build inside the one Project Pulse architecture.
2. **The use case** in `docs/requirements/use-cases.md` (Grep for `### **UC-` and the ID, never read it whole): actors, trigger, pre- and postconditions, main flow, extensions, business rules, associated information, related use cases. These are the flows your tests cover.
3. **Its FRs:** the use case's own system steps and Associated Information are its spec; add the cross-cutting FRs it depends on (the matrix's FR IDs column; `docs/CLAUDE.md` names the FR areas and the behaviors that have no FR).
4. **Vocabulary** from `docs/requirements/project-glossary.md`, in identifiers and UI strings; no synonyms.
5. **What is built** (`docs/traceability.md`): reuse it, never duplicate. **A redesign** is a row whose Design cell reads `(redesign pending)`, whichever `/design` mode wrote it (redesign, refactor, or legacy + change); its `###` entry in the doc's `## Pending redesign` section lists the delta you build, not the area from scratch. A row still reading `(spec ahead)` has no design for its change yet: send the developer to `/design`.
6. **The architecture-of-record's Crosscutting Concepts, in full.** It is the one normative home of the conventions every feature follows and names the machinery to plug into. Where existing code breaks a convention, follow the convention and note the drift for the report. The SRS's Quality Attributes are acceptance criteria too.
7. **The existing code** for the area: what to extend.

If the design disagrees with the spec or the code, **flag it now** and update the design (or raise the spec defect) before building on it.

## Phase 2: Plan (then proceed)

State a brief plan and **go straight into Phase 3**; the only stop is a refactor the design does not name. Cover:

- **Acceptance criteria:** the main-flow steps and extensions as testable outcomes, tied to the use case itself; tie a step to a non-use-case FR only where it invokes cross-cutting behavior (a lock step ties to the editing use case and `BR-edit-lock-required`/`BR-lock-expiry`). Flag a step with no backing FR and any cited FR that does not exist.
- **Backend:** endpoints, service logic, repository and entity changes, migrations, and the permission rule (who may do this).
- **Frontend:** views, store, API calls, and the UI states of each extension and error path.
- **Tests,** mapped to the acceptance criteria. Traceability cites the whole use case, so its tests cover the entire main flow **and every extension**; an untested extension has nowhere else to surface.
- **Conformance:** any deviation from the design, which then updates the design doc.
- **Reuse vs. new.**
- **For a redesign, the delta:** from its Pending redesign entry, which code changes and which stays, and every existing test asserting the old behavior, each changed to the new behavior or deleted because the behavior is gone. A test is never loosened to make it pass.
- **Open questions and risks;** a true blocker pauses here.

## Phase 3: Implement

Work on a branch, never `main`, and **commit in steps a reviewer can read, cut along the design.** Code accepted without understanding is cognitive debt.

- **A refactor the target needs is proposed before it is made.** If the code must change shape first (a method extracted, a class split, logic moved to one owner), stop before writing code and say what you would change, why, and every place the old way appears. After agreement, make it in its own commit, first: no behavior change, existing tests green before and after, finished everywhere so no second way remains. A refactor the design names needs no second approval.
- **Trunk first, in its own commit** (`docs/methodology.md` Phase C step 2): code many paths depend on (the services, queries, and entities the class diagram puts under more than one flow), code that changes behavior existing users rely on, or code hard to roll back. Then **stop**, name the commit to read, and wait until the developer can say what changed and why.
- **Then one commit per leaf:** each flow's own controller, view, or job.
- **In a redesign,** each test encoding the old behavior changes in the same commit as the behavior it tests, never later.
- **A security rule (`SecurityConfiguration`) or a schema migration gets a commit of its own.**
- **Each commit carries and passes its tests,** run as targeted classes (`-Dtest=...`), not the full suite.
- **Small target, no trunk?** One commit, no pause (security rules and migrations still alone).
- **A gap the design does not cover is checked against the sibling features before you propose a fix.** If the build turns up one (for example, a refused save that throws away what the user typed), first read how the features that do the same thing handle it. If they all behave the same way, match them and list the gap under Reviewer focus as one follow-up covering every feature it touches. Propose a fix in this target alone only when it is the odd one out.

Within a commit, build back to front: entity and migration, repository, service (permission checks and the lock, collaboration, and validation hooks), controller; then API client, store, view. Keep to the target: an improvement it does not need (a rename, a tidier method, a convention fixed elsewhere, shared behavior changed for every caller) is listed under Reviewer focus as a follow-up, not made. **Keep the design honest:** if the build forced a change (a class boundary, a table, a flow), revise `design/<area>.md` in place to describe what was built. A contradiction or unsettled decision pauses the build.

## Phase 4: Test and verify

1. Tests for every acceptance criterion, including extension and exception flows.
2. **Check the diff against Crosscutting Concepts** before running anything. At minimum: every new endpoint has a route rule **and** a team-scoped lookup, with a test for each refusal (`403` at the route, `404` for another team's id through your own team's URL); ids in request bodies are re-resolved through a scoped finder; DTO request bodies carry `@Valid`; the caller's identity comes from `UserUtils`; calendar time reads the injected `Clock` and elapsed time the real clock; a schema change has a Flyway migration and matching `DataInitializer` seed data; frontend calls go through an `src/apis/<feature>/` module on the shared `request` instance. Fix a miss or record it as a deliberate deviation.
3. Once every commit is in, run the full backend and frontend suites (root `CLAUDE.md`). The backend suite takes minutes, so the developer may run it; report the result either way.
4. **Hand check before the pull request opens.** Ask the developer to check in the running app what the tests do not reach (an editor-only extension, UI wording, the main success scenario where practical), and guide the check: how to start the app, then one line per thing to see. Record what passed in the row as `Hand-checked: …, <date>` (Phase 5), on this branch. If the developer cannot check until the pull request is open, push the note to it (check it is still open first) before it merges, never as a pull request of its own.
5. Report faithfully what passed, what was skipped, and why.

## Phase 5: Trace it back

Update the row in `docs/traceability.md` by [the transition table](../../docs/traceability.md#workflows-and-state-transitions) (a new design built, or a redesign delta built). Set **Build** from the code alone, `🟡 In progress` or `✅ Built` (a refactor leaves it as it was), and **Verify** independently from the tests you wrote: `✅ Verified` only if tests cover the main flow *and* every extension and pass, `🟡 Partial` if some are untested, `🔎 None` if none pass. Built but untested reads `✅ Built` / `🔎 None`; that honesty is the point. Fill FR IDs, Frontend, Backend, DB changes, and Tests; the Tests cell follows the matrix's Tests convention (test classes, then an extension summary such as `E1 E3; E2 untested`, and `Hand-checked:` for a check made by hand). Make sure the design doc reflects any change Phase 3 made.

For a redesign, also delete its entry from `## Pending redesign` (and the section once empty) and the row's `(redesign pending)` marker, then set Build from the code and Verify from the tests as above.

If the build showed the use case or an FR is wrong, incomplete, or contradictory, propose the doc edit (`docs/CLAUDE.md`, then `/spec-build`).

## Phase 6: Open the pull request

Keep the Phase 3 commits separate; the repository merges with a merge commit, so trunk and leaves stay readable on `main`. Draft the description per `.github/PULL_REQUEST_TEMPLATE.md`, at most three lines per section:

- **Traces to:** the UC ID (or FRs, or subsystem) and `docs/design/<area>.md`.
- **How it was verified:** under Verified, the tests mapped to the design's test-list rows and what Phase 4 ran; under Not verified, every extension the row marks untested and anything skipped. Never state a confidence level.
- **Reviewer focus:** the trunk commit; any refactor commit and why; for a redesign, every existing test changed or deleted and why (so a deleted assertion is not mistaken for a weakened one); every change to shared code, first any new route rule in `SecurityConfiguration`; and any change to `docs/design/<area>.md`, named as a design change.

Recommend a fresh-context review (a new session, or `/code-review`) before a human reviewer, and add its findings under How it was verified. Then tell the developer the pull request is ready for a reviewer who did not write it, and that once it merges they close the use case (`docs/methodology.md`, Phase C step 4) before starting the next. The hand check and the traceability row are already in this pull request, so closing needs no pull request for them.
