---
description: Design a use case, a subsystem, or a non-use-case FR from its spec, work out the design (diagrams + decisions), and write the area's design doc. Stops before any code.
argument-hint: <UC-ID> | <subsystem> | <FR-ID>  (e.g. /design UC-DOC-create-use-case, /design AI proxy, /design FR-VAL-background-recheck)
---

# /design: Turn a use case, a subsystem, or a non-use-case FR into an approved design-of-record

Take the target named in `$ARGUMENTS` (a use case such as `UC-DOC-create-use-case`, or a subsystem or non-use-case FR, see below) and produce its **design-of-record**: the Level-2 design doc for its area under `docs/design/` ([`docs/design/README.md`](../../docs/design/README.md)). This is the first of two build stages and **it stops before any code**; `/implement` builds from what it leaves behind.

It runs in **two beats**: first **firm the problem** (challenge the use case and loop spec fixes back until it is sound, `🔬 Problem-validated`), then **design the solution** for approval (`📐 Designed`). A sound use case passes through both in one motion.

The use case is the contract, the linked FRs are the acceptance criteria, and the glossary fixes the vocabulary. The design says only *how*; it **cites** the UC and FRs, never restates them.

**Challenge the spec** (root `CLAUDE.md`, *The spec is authoritative but not infallible*). When a step is ambiguous, an assumption breaks against the code, requirements contradict, or a constraint looks stale, wrong, or not best practice, ask or push back: name the gap, say what you would do and why, and for a spec defect propose the doc edit (per `docs/CLAUDE.md`, then `/spec-build`). Never silently comply, invent missing detail, or inherit a constraint because it is written down. A step with no backing FR, or a cited FR that does not exist, is a question to raise.

## Designing a subsystem or a non-use-case FR

The target can be **shared machinery no use case owns**, named by one handle: a subsystem (`/design AI proxy`) or one non-use-case FR (`/design FR-VAL-background-recheck`). Gathering its requirements is this command's job. The phases apply with these substitutions:

| | For a use case | For a subsystem or FR |
|---|---|---|
| **Handle** | the UC-ID | A subsystem name must match a row of the architecture-of-record's *Cross-cutting subsystems* or *RAM cross-cutting subsystems* table; if it fits more than one, ask. A name matching no row is a subsystem the architecture lacks: say so and treat it as a Level-1 change (*Architecture deltas*). A row bundling two machines may be split, as a proposed Level-1 edit. |
| **Contract** | actors, steps, extensions | The row's FR family or the named FR, plus every `SI-*`, `CO-*`, `DI-*`, quality attribute, and business rule that cites them or that they cite (Grep the IDs across the SRS and `business-rules.md`, follow the citations). Also list the callers (use cases and FRs that will use it); a design that fits no caller is speculative. **Show the gathered set at the top of the Phase 2 proposal**, one line each on why it is in. |
| **Home** | `<area>.md` of the UC area | `<area>.md` of the FR family (`FR-AI-*` in `ai.md`), under a sequence heading named after it. Spanning areas: ask which doc. `SI-*`, `CO-*`, `DI-*` and quality attributes go in the doc of the FR they serve. `FR-SEC-*`, `FR-HIS-*`, `FR-SAVE-*` belong in the architecture-of-record's Crosscutting Concepts: the platform-tier rule (Phase 3) applies, so flag and confirm first. |
| **Sequence labels** | the UC step | the "shall" clause or stated condition it realizes; an interaction no clause names is a missing requirement or scope creep |
| **Tests** | main flow + every extension | one row per "shall" clause and per stated condition across the set (for FR-AI-degradation: the LLM service is down; a request times out) |
| **Missing requirements** | a step with no backing FR | behavior no gathered requirement states (a rate limit, a retry, what data may leave the system) is a spec gap: propose the requirement edit in Phase 2, never design it unasked |
| **Record** | the UC row | each realized FR's row in the *Non-use-case FR traceability* matrix. `SI-*`, `CO-*`, `DI-*` and quality attributes have no row; they are named in the design doc's *Realizes* or *Depends* header, which is also how `/implement <same handle>` finds the design. |

## The five modes

Every run is one of five modes, decided by two questions: does a design-of-record cover the target, and does behavior change? Phase 1 names the mode from the row's Design cell and Build state, and the Phase 2 proposal opens with it. The row moves in Phase 4 exactly as [the transition table](../../docs/traceability.md#workflows-and-state-transitions) gives it.

| Mode | The row | What the run does |
|---|---|---|
| **New** | Design `—`, nothing built | designs from the spec |
| **Redesign** | Design `design/<area>.md`, built, behavior changes (usually `(spec ahead)`) | revises the design in place and writes the delta as a Pending redesign entry |
| **Refactor** | Design `design/<area>.md`, built, no behavior change | as a redesign, with nothing in the spec changed |
| **As-built** | Design `legacy`, and no change is wanted | captures the design the code already embodies; ends at the merge |
| **Legacy + change** | Design `legacy`, and a redesign or refactor is wanted (usually `legacy (spec ahead)`) | an as-built baseline, then the delta on top, in one pull request |

A Design cell citing `design/architectural-design.md#…` (platform machinery such as `FR-SEC-*`) counts as a design-of-record, so the redesign and refactor modes apply, under the platform-tier rule in Phase 3: flag and confirm first. If the Design cell and the developer's request disagree (a `legacy` row the developer calls a redesign), ask.

**No argument?** Ask which use case to design, or list candidates: rows of either matrix whose Build is `❌ Not started`, leaving out use cases with a `**Status:**` line (Deferred, Tabled), plus every row whose Build is `🔬 Problem-validated` (firmed, design still owed) or whose Design cell carries `(spec ahead)`, in **Release** order (earliest first, `Later` last).

Work in phases. **Stop for approval after Phase 2, before writing the design doc.**

## Phase 1: Understand the spec (read only)

Read widely and skeptically; note anything that looks off for Phase 2.

1. **The use case** in `docs/requirements/use-cases.md`: Grep for `### **UC-` and the ID, never read the file whole. Capture actors, trigger, pre- and postconditions, main success scenario, extensions, business rules, associated information, related use cases.
2. **Its FRs.** The use case's own "The system …" steps and Associated Information are its detailed functional spec. Add the cross-cutting non-use-case FRs it depends on (the matrix's FR IDs column lists them; `docs/CLAUDE.md` names the FR areas and the behaviors that have no FR, such as locking).
3. **Vocabulary** from `docs/requirements/project-glossary.md`. Use the defined terms in identifiers and prose; no synonyms.
4. **What exists, and the mode.** Check `docs/traceability.md` for the row and `docs/design/` for the area doc; extend, never duplicate (one doc per area, revised in place). Name the mode (*The five modes*):
   - **As-built and legacy + change:** the foundation, performance tracking, and much of RAM predate this workflow. Read the code (step 7) and capture the design it already embodies (real class boundaries, flow, schema, decisions), not a fresh design the code would contradict. Each place the code departs from the spec is an open question for Phase 2.
   - **Redesign, refactor, and legacy + change:** read the current design (or the as-built baseline) and its code; Phase 2 leads with what changes. A spec change comes first (`docs/methodology.md` Phase D): if it has not merged, make it on this branch as the first commit and run `/spec-build` (for legacy + change, the baseline and the delta follow it; see Phase 3).
5. **Cross-cutting behavior to reuse, not reinvent:** the subsystem tables in the architecture-of-record (locking, collaboration, validation, notifications, the course/section/team/auth model, and the rest).
6. **The Level-1 frame.** In `docs/design/architectural-design.md`, cite (never redraw) the Container Diagram and Architectural Conventions, plus the RAM component view and the subsystems the area plugs into. From the SRS: Design & Implementation Constraints, Operating Environment, Assumptions & Dependencies, the Business Domain Model (entities and tables must align), Quality Attributes (non-functional acceptance criteria even when no step names them), and Software Interfaces for AI/CFG/EXP. Treat them as binding but fallible: flag a stale constraint rather than obey it. Fit the one Project Pulse architecture; never invent a parallel one.
7. **The existing code** for the area (views, store, api; controller, service, repository, entity; migrations). Extend it, never shadow it.

## Phase 2: Work out the design (propose, then wait)

Present the design for approval before writing the doc; this is where the shape is cheap to change. The sections, and what a design doc keeps or drops, follow `docs/design/README.md` (*What a design doc contains*: lean, by concern, and the API contract, decisions, and tests are never dropped).

- **The as-built baseline** (legacy + change only, first): the design the code embodies today, in the same sections as any design, with each departure from the spec flagged. It is reviewed as the starting point, so the delta below reads against it.
- **What changes** (redesign, refactor, and legacy + change): the trigger (the spec diff that forced it and its commit or pull request, or the reason for a design-only change); the interactions, components, contract rows, and data that change; each key decision it replaces; and the test rows that change, naming every existing test that asserts the old behavior. **Say whether behavior changes at all**: that answer decides the traceability row (Phase 4). In Phase 3 this list becomes one `###` entry, named for the use case or FR, in a `## Pending redesign` section at the end of `<area>.md`, the one place `/implement` reads it from. The rest of the doc is revised in place by concern; a replaced key decision stays, marked **Superseded** with what replaced it and why.
- **What this realizes:** the UC and the cross-cutting FR IDs. Flag a step relying on cross-cutting behavior with no backing FR, and any cited FR that does not exist.
- **Diagrams, the core deliverable, in the proposal itself:** at least a sequence diagram of the main success scenario, each interaction tied to the step it implements; a class diagram for new structure, an ER diagram for the data delta, a state diagram for any lifecycle (README, *Which diagram for what*).
- **Components and classes**, marked reused or new, each a pointer to its file.
- **API contract:** one row per endpoint or scheduled job added or changed: method and path (or job and trigger), who may call it, request fields, success response, and the error each extension returns. No field types or JSON bodies.
- **Key decisions**, only the non-obvious (invariants, the permission rule, a trade-off, a reuse choice), **each naming the alternative it rejected and why**. No rival, probably no decision.
- **Tests:** one row per flow (main success scenario and every extension): level and what it asserts. This is the definition of done; `/implement` writes exactly these and may add more.
- **Data-model delta**, citing the SRS's Business Domain Model rather than redrawing it.
- **Reuse vs. new** subsystems.
- **Architecture deltas (Level 1):** the RAM component boundaries and subsystem owners in the architecture-of-record are provisional. If this design contradicts them (a split or merge, a different owner, a new `ram/*` component), propose the edit here so it is reviewed with the design. A platform-tier change is flagged for separate confirmation (Phase 3).
- **Open questions and risks.**

**Present it in plan mode** (enter it if not already there), rendered in the terminal, and iterate by reply until the developer accepts the shape. That lets you write the doc; the approval gate is the pull request (Phase 4). **Optionally**, offer to write the proposal to a scratch `.md` in the OS temp dir (never in the repo), print its absolute path, and pause while the developer edits it; then read it as the revised design and delete it. Apart from that file, **edit nothing in Phase 2.**

## Phase 3: Write the design doc (after the shape is accepted)

Write or revise `docs/design/<area>.md` (the lowercase area code) by the README's skeleton and rules: one doc per area, revised in place (append the IDs to *Realizes / Depends*, append a sequence per new flow, edit the area-wide overview, class, and ER diagrams), cite never restate, lean.

- **Legacy + change takes its commits in one order:** any unmerged spec fix, then the as-built baseline, then the delta (the doc revised in place plus the `## Pending redesign` entry). The reviewer then sees the change as a diff against what the code does today.

- **Fold an approved Level-1 change into the architecture-of-record** in this run (the RAM component diagram, the subsystems table, the affected prose), then run `/spec-build`. Only a change approved in Phase 2; never a silent one.
- **The platform-tier sections** (context and container views, conventions, deployment), which every module inherits, are never rewritten by a `/design` run: flag the change and confirm first.

## Phase 4: Record the design and open the gate

Work on a branch. Update the row in `docs/traceability.md` by its mode's line in [the transition table](../../docs/traceability.md#workflows-and-state-transitions), and nothing more. Two reasons behind that table are worth keeping in mind: a row past `📐` never drops below its code (the matrix must not under-report code that exists), and a behavior-changing redesign lowers Build and Verify and names the old-behavior tests in the Tests cell (e.g. `EvaluationServiceTest edit tests assert the old window; amended rule untested`), because the code no longer does what the approved design says. A run that pauses after firming the problem (spec fixes need their own review round, or the developer stops after Phase 2) records `🔬` with the spec diff as its evidence; a run that reaches an approved design writes its final state directly.

If designing showed the use case or an FR is wrong, incomplete, or contradictory, propose the doc edit (`docs/CLAUDE.md`, then `/spec-build`) before handing off. If this run revised the RAM component view, confirm it is saved, run `/spec-build`, and say in the handoff that the architecture moved.

**Open the gate.** Commit the design doc, the row, and any spec fix, and draft the pull request description per `.github/PULL_REQUEST_TEMPLATE.md`: the UC ID under Traces to; the challenge-loop findings and the spec edits they caused under What changed (for a redesign, name it and point to its Pending redesign entry); the questions test under How it was verified; under Reviewer focus, the decisions most likely to be wrong and any change to the architecture-of-record. **The questions test:** a fresh agent session in plan mode reads only the use case, its cited FRs and business rules, the architecture-of-record's Crosscutting Concepts, and this design, and lists every point it would still have to guess. Fix the design for each, or keep it with a one-line reason a wrong guess breaks no requirement; the list goes in a collapsed `<details>` block, outside the three-line cap. **The design is approved when someone other than its author reviews and merges the pull request**; only then is `📐 Designed` true.

**Hand off.** Tell the developer the design is on a branch with a pull request ready, and that after it merges they run `/clear` and then `/implement` with the same handle, in a fresh session that reads the merged design. **An as-built run ends at the merge**, with no hand-off to `/implement`. Each departure from the spec it flagged becomes a spec edit (if the code is right) or an `OPEN-ISSUES.md` entry (if the code is wrong), and a code fix is then a redesign. A legacy + change run hands off to `/implement` like a redesign.
