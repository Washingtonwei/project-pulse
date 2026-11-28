# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

Project Pulse is a web application for managing senior design / capstone course projects. Students submit weekly activity reports and peer evaluations; instructors monitor progress via dashboards. It also includes a Requirements Authoring & Management (RAM) module that lets student teams define software requirements before coding — project glossary, vision and scope, use cases, business rules, software requirements specifications, and traceability.

RAM functionality is built **spec-first**: its requirements live as Markdown under `docs/requirements/` and drive implementation through the `/design` → `/implement` workflow. See **Spec-driven development** below before adding or changing RAM features.

The overarching development methodology these workflows instantiate — spec-driven and agent-assisted, with a *breadth-complete, depth-shallow* architecture validated by a thin vertical slice before fanning out per use case — is written up in [`docs/methodology.md`](docs/methodology.md).

## Starting the Project

All three services must be running for local development. Run them in this order:

1. **Docker services** (MySQL on 3306, Mailpit SMTP on 1025 / web UI on 8025):
   ```
   docker-compose up -d
   ```
2. **Backend** (Spring Boot on port 80, dev profile with seed data):
   ```
   cd backend
   mvnw.cmd spring-boot:run       # Windows
   ./mvnw spring-boot:run          # macOS/Linux
   ```
3. **Frontend** (Vite dev server on http://localhost:5173):
   ```
   cd frontend
   npm install
   npm run dev
   ```

The app is ready at http://localhost:5173. Mailpit UI is at http://localhost:8025.

## Stopping the Project

1. **Backend & Frontend:** Kill processes by port to avoid affecting other Java/Node processes:
   ```
   # Windows (PowerShell) — backend on port 80, frontend on port 5173
   (Get-NetTCPConnection -LocalPort 80 -ErrorAction SilentlyContinue).OwningProcess | ForEach-Object { Stop-Process -Id $_ -Force }
   (Get-NetTCPConnection -LocalPort 5173 -ErrorAction SilentlyContinue).OwningProcess | ForEach-Object { Stop-Process -Id $_ -Force }
   
   # macOS/Linux
   lsof -ti:80 | xargs kill
   lsof -ti:5173 | xargs kill
   ```
2. **Docker services:**
   ```
   docker-compose down
   ```

## Development Commands

### Backend (Spring Boot 4 + Maven)
Use `mvnw.cmd` on Windows, `./mvnw` on macOS/Linux:
```
cd backend
mvnw.cmd spring-boot:run                    # Run with dev profile (port 80)
mvnw.cmd test                               # Run all tests
mvnw.cmd test -Dtest=ActivityServiceTest     # Run a single test class
mvnw.cmd test -Dtest="ActivityServiceTest#testFindActivityByIdSuccess"  # Single method
mvnw.cmd package                            # Build jar (runs tests)
mvnw.cmd package -DskipTests                # Build jar without tests
mvnw.cmd verify                             # Tests plus SpotBugs and PMD (what CI runs)
mvnw.cmd verify -DskipTests                 # SpotBugs and PMD only
```

**Static analysis.** Run `mvnw.cmd verify` before calling a backend change done; CI runs the same command. Never add a baseline entry to make a build pass: fix the finding, or suppress it at the site with a written reason, then delete its baseline entry. Never turn a rule off without the user's agreement. The full rule and its files: [Architectural conventions](docs/design/architectural-design.md#architectural-conventions).

### Frontend (Vue 3 + Vite + TypeScript)
```
cd frontend
npm run dev          # Dev server on http://localhost:5173
npm run build        # Type-check + production build
npm run build-only   # Production build without type-check
npm run type-check   # vue-tsc type checking
npm run lint         # ESLint with auto-fix
npm run lint:check   # ESLint without fixing (what CI runs)
npm run format       # Prettier
npm run cy:open      # Cypress E2E tests
```

### Dev Credentials
- Student: `j.smith@abc.edu` / `123456`
- Instructor (admin): `b.wei@abc.edu` / `123456`

## Architecture

> **Canonical architecture-of-record:** [`docs/design/architectural-design.md`](docs/design/architectural-design.md) — the single whole-product architecture: the C4 context/container views, the foundation/performance-tracking and RAM component views, the binding conventions, the cross-cutting subsystems, and deployment. When the architecture changes, update *that* doc; the summary below is just orientation for working in the code. The architecture-of-record follows the **arc42** template (with **C4** for the context/building-block views); the requirements specs follow **Wiegers & Beatty** — see [`docs/methodology.md`](docs/methodology.md).

### Monorepo Layout
- `backend/` — Spring Boot 4.0 (Java 21); DDD vertical-slice packages under `team.projectpulse.*`, RAM under `ram/`. **Conventions, package map, testing:** [`backend/CLAUDE.md`](backend/CLAUDE.md)
- `frontend/` — Vue 3 + Vite + TypeScript SPA; Element Plus, Pinia, per-domain `apis/` over a shared Axios instance. **Conventions:** [`frontend/CLAUDE.md`](frontend/CLAUDE.md)
- `docker-compose.yml` — MySQL 8, Mailpit, Prometheus, Grafana, Zipkin

### Deployment
One Azure deployment for the whole platform (frontend bundled into the Spring Boot jar, served alongside the API). Canonical detail — pipeline stages, environments, SPA serving — is in the architecture-of-record's [Deployment](docs/design/architectural-design.md#deployment-view) section; see also **CI** at the end of this file.

## Spec-driven development

Project Pulse is developed **spec-first**: its requirements are authored as Markdown and are the contract the code implements. This is the standing method for new work and applies most actively to the RAM module (built spec-first from the start). Don't design features ad hoc — start from the spec, build from it, and trace the work back.

### The spec is the source of truth

`docs/` is the spec, organized **doctype-first** — one spec set for the whole product (shared foundation, performance tracking, RAM), grouped by document type, not by module. The directory layout, the five requirements docs and their ID schemes, and the rule that `docs/product/` is **runtime content, not a spec of Project Pulse**, are all described in [`docs/CLAUDE.md`](docs/CLAUDE.md). Two files you'll touch from code: `docs/traceability.md` (the spec→code map, one row per use case) and `docs/design/` (the architecture-of-record plus per-area design docs).

Use cases are grouped by **area** — a short code that mirrors a backend bounded context (`docs/CLAUDE.md` enumerates them). The foundation and performance-tracking features were built before this spec set existed, so their use cases are documented retrospectively; RAM use cases drive new implementation.

**Functional requirements.** A **use case is itself a high-level functional requirement** (the SRS's Use Cases section) — its "The system ..." steps + Associated Information are its detailed spec. The SRS's **Non-Use Case Functional Requirements** section holds only the non-use-case, system-level behaviors, with IDs in `FR-<AREA>-<slug>` format (parallel to `UC-<AREA>-<slug>`; `docs/CLAUDE.md` enumerates the area codes). **Business rules** (`BR-*`, in `business-rules.md`) are cited by use cases and the SRS. The naming and stability conventions for all these ID spaces are specified in `docs/CLAUDE.md`.

### Spec-driven feature workflow

A feature begins as a use case. The loop:

1. A use case is added or changed in `docs/requirements/use-cases.md` (follow `docs/CLAUDE.md`; run `/spec-build` to resync anchors and cross-references).
2. Run **`/design <UC-ID>`** (`.claude/commands/design.md`) to turn it into an approved **design-of-record** — the area's `docs/design/<area>.md` doc (diagrams + non-obvious decisions). Design is a separately-reviewed stage that **stops before code**.
3. Run **`/implement <UC-ID>`** (`.claude/commands/implement.md`) to build from that design — plan → code → test.
4. The work is recorded back into `docs/traceability.md`. Each pull request moves the row exactly as that file's [Workflows and state transitions](docs/traceability.md#workflows-and-state-transitions) table says. The same table covers changing a built feature (a spec pull request marks the row `(spec ahead)`, then `/design` runs a redesign) and features built before this workflow (their Design cell reads `legacy`, and `/design` captures the design as built, adding any change on top).
5. Every change (spec, design, or code) merges by pull request. Descriptions follow `.github/PULL_REQUEST_TEMPLATE.md`: at most three lines per section (a design's questions-test list goes in a collapsed `<details>` block, outside the cap), and never restate the diff.

Shared machinery no use case owns (the AI proxy, a scheduled job) goes through the same loop, named by one handle in place of a UC-ID: a subsystem (`/design AI proxy`) or a single non-use-case FR. The command gathers the related requirements itself and shows them for review; its record is the realized FRs' rows in the traceability matrix's non-use-case FR table.

Treat the use case as the contract:
- The **use case** gives actors, trigger, main success scenario, extensions, and pre/postconditions — *what to build and the flows to test*. Its system-subject steps plus their **Associated Information** are themselves the detailed functional requirement (a use case is a high-level FR); the cross-cutting **non-use-case FRs** (`FR-SAVE-*`, `FR-VAL-*`, …) it cites are the additional atomic "shall" statements it must honor. Together they are the *acceptance criteria* — don't restate the use-case flow as a new FR, and don't invent missing detail silently.
- **Citation is at the use-case level.** Traceability is one row per UC and tests are tagged to the UC — there is no finer (per-step) handle, so the UC's tests must cover the whole main flow **and every extension**, and a use case must stay small enough that "UC-X passes" is a meaningful statement. The extensions carry the edge-case requirements.
- The **glossary** fixes vocabulary — use the defined term in code identifiers and UI text, never a synonym.
- **The spec is authoritative but not infallible.** When a step is ambiguous, an assumption breaks against the existing code, or requirements contradict — ask a clarifying question or challenge the spec; don't silently comply or silently invent. Fix the spec and re-derive rather than diverging quietly in code. `/design` and `/implement` build this in.
- **Check before claiming.** Before stating how code behaves at runtime (what a query returns and how many rows, when a request runs relative to another, what a missing field does), read the code path the claim depends on. A recommendation names the case that would make it wrong; "fine for consistency" is not a reason. A claim or recommendation that the developer's first question overturns was not checked.
- **Build for the cases the data shows.** Before writing logic for a case (a sort order for keys with numbers in them, a repair of malformed input), find a real instance in the spec, the seed data or production; if there is none, build the simple version and say what would make it insufficient. Validate what comes from outside (a request body, an LLM's answer) and refuse what fails; never repair it on the caller's behalf. Worked examples in comments and tests use real-looking values from the spec, never values invented to justify the code.

Cross-cutting behavior is already specified, and much of it is built: document-section and use-case locking, document templates, comment threads, the glossary, authorship auditing, email notifications, authorization, autosave, ReqLint validation, the AI proxy, export, and project source material. Plug a feature into the existing machine rather than reinventing it: the [cross-cutting subsystems](docs/design/architectural-design.md#cross-cutting-subsystems) and [RAM cross-cutting subsystems](docs/design/architectural-design.md#ram-cross-cutting-subsystems) tables name each one, its owning package, and how an area plugs in. The binding code conventions every feature follows are in [Architectural conventions](docs/design/architectural-design.md#architectural-conventions).

When implementing, **extend the existing `ram/*` packages** and the shared foundation (the package map is in [`backend/CLAUDE.md`](backend/CLAUDE.md)). RAM is a module inside this codebase, not a separate system, so don't fork or duplicate the architecture "for RAM." Then map the use case back into `docs/traceability.md` (frontend `apis/` + views + stores, backend `ram/*` controller/service/repository/entity, tests).

**Comments follow behavior.** When a change alters what code does, search for the comments, Javadoc and docs that describe the old behavior and fix them in the same commit, not in a later pass. The rule is in [Architectural conventions](docs/design/architectural-design.md#architectural-conventions).

### Editing the docs

When editing anything under `docs/`, the rules in `docs/CLAUDE.md` apply (anchor slugs, FR/BR/UC ID schemes, cross-doc terminology). Run **`/spec-build`** to verify and resync.

To catch drift between the specs and the **code** (not just within the docs), run **`/sync-check`** (`.claude/commands/sync-check.md`) — the periodic spec↔code conformance audit that complements `/spec-build` (docs-internal consistency). It reads the business rules / use cases / FRs, checks them against the actual services, controllers, and enums, and records any new divergence as an `OI-n` in `docs/requirements/OPEN-ISSUES.md`. Run it after a batch of code or spec changes, or on a schedule.

## CI

- **PR checks:** `maven-build.yml` runs `mvn package` (builds + tests backend) on PRs to `main`
- **Deploy:** `azure-webapps-deploy.yml` on push to `main` — builds frontend, bundles into Spring Boot jar, Docker image → GHCR → Azure Web App staging slot
