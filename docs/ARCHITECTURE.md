# Current demonstration architecture

Routine retention update (9 December 2026): successful simulation state reads return data without retaining run files or a PostgreSQL evidence row. Successful simulations discard runner/cleanup logs; successful CodeQL analyses discard create/analyse progress logs. Meaningful analysis and reset/deletion results, source provenance and original SARIF remain retained. Failures and uncertain cleanup retain diagnostics. Historical files are not retroactively deleted.

Runtime cleanup (7 December 2026): the runner installs only Psycopg and its binary dependency; Flask is unnecessary because displayed fixtures are read and hashed, never imported. The runner image no longer copies the backend catalog. Evidence persistence uses the JDK JDBC API and PostgreSQL driver directly, without Spring JDBC or a connection pool. Monaco bundles its editor API and Python grammar only. Build tooling, tests and original research evidence remain available outside the runtime image.

Spring Boot maps reviewed implementation IDs and three fixed actions to a restricted Compose runner. It can reach only simulation-db. The runner never imports the displayed Python application. It reads ordered before/after snapshots in one locked PostgreSQL transaction. Reset restores the seed. Delete removes all synthetic purchases for the vulnerable example and preserves them for the corrected example. React renders the returned database rows. CodeQL runs independently against the displayed local source. Historical execution evidence remains available separately.

## Earlier prototype architecture

﻿# Implemented architecture

The local full-stack prototype is implemented. PROJECT_CONTEXT.md preserves the original research brief; FULL_STACK_BRIEF.md preserves the subsequent implementation request. Fixtures are manually authored and were modified from Psycopg2 to Psycopg 3; older evidence retains its original snapshots.

## Host components

React 18/TypeScript/Vite serves the dashboard on 127.0.0.1:5173 and proxies /api to Spring Boot on 127.0.0.1:8080. Monaco and its worker are bundled locally. Actual source is read-only, SARIF findings decorate lines, and flow steps navigate the editor. Analysis and verification presentation remain separate for future study conditions.

Spring Boot 3.5.16 compiles for Java 21 and was validated using Maven JDK 23. ExampleService allowlists exactly vulnerable/corrected, retrieves source and computes SHA-256. AnalysisService invokes CodeQL through ProcessBuilder with a source snapshot, unique database, pinned query pack and bounded processes (30/120/180 seconds). SARIF, logs, source and hashes remain as evidence; temporary analysis databases are removed. SarifParser handles absent optional fields and maps code-flow locations.

VerificationService runs a fixed Docker Compose command for the selected allowlisted fixture, checks the executed source hash against current source, classifies returned records and attempts named-container cleanup even on failure. Timeout is 60 seconds. Source edits require rebuilding the runner image.

EvidenceService always saves local JSON under .work/evidence/{analysis|verification}/{uuid}. With VERITY_PERSIST=true it additionally retains run JSON in the separate application PostgreSQL evidence_runs table through JDBC. Failures retain local evidence and report persistence failure. JPA is unnecessary for one evidence table. GET run endpoints currently read local files; database recovery after removing local files is not implemented.

## Docker boundaries

app-db uses a persistent named volume, application network and localhost-only port 5433. simulation-db has no published port, uses tmpfs and joins only the internal simulation network. The non-root runner joins only simulation, has no host mounts or Docker socket, a read-only root, small tmpfs, dropped capabilities, no-new-privileges and CPU/memory/PID limits.

The host backend is a trusted local development process controlling Docker. This is not a sandbox for arbitrary untrusted code. Only reviewed baked-in fixtures execute. Simulation credentials control only synthetic simulation data. An advisory lock serializes resets across runners; data resets before each condition and after execution. Simulation database lifetime is the Compose service lifetime.

## Scenario

Fixed synthetic identity: owner 1. Ordinary title Welcome independently expects record 1. Fixed test title is a string containing a quote, OR 1=1 and a SQL comment; under intended parameterised semantics no title matches, so expected test records are empty. Returned other-owner rows confirm disclosure. Invalid baseline or unexplained same-owner test rows are inconclusive. Empty test response after a valid baseline means no violation observed under this test. Errors are EXECUTION_FAILED. The two allowlisted examples both support this scenario; unsupported example requests receive HTTP 404.

## Limits

Runs use synchronous HTTP and loading states; each service serializes its own runs. No distributed scheduler, authentication, GitHub integration or research-study infrastructure. Comparison state lasts for the browser session. CLI status checks executable availability; missing query packs fail explicitly during analysis. Evidence has no automatic expiry. No claim of general security or educational effectiveness follows from this demonstration.

## Catalog and provider integration (5 December 2026)

The earlier ExampleService description is superseded by a configuration-driven catalog. config/catalog.json contains the reviewed examples, authorship, local source directories, remediation text and predefined scenario association. SourceProvider and LocalSourceProvider retrieve bytes; ExampleService returns source, SHA-256 and provenance. CodeQL and presentation consume these snapshots without selecting implementations by name. No GitHub provider or arbitrary execution was added.

The runner reads the same catalog baked into its restricted image and accepts only configured local fixtures and the implemented owner-records-v1 procedure. It reports source and catalog hashes; backend verification rejects mismatches. Both corrected and vulnerable fixtures remain eligible independently of findings. Analysis returns finding-to-scenario associations only for configured rule and filename matches. Other findings have no supported verification association.

VerificationEvaluator compares full ordinary and test records against independent catalog expectations as multisets, preserving duplicate counts. Cross-owner rows in either condition confirm a violation; malformed evidence fails execution; other expectation mismatches are inconclusive. Evidence now retains catalog snapshots/hash, provenance, scenario expectations and structured runner output. Analysis records query ID and configured query-pack version alongside original SARIF and CLI version output. The dashboard sends its displayed source hash; stale requests receive HTTP 409 before orchestration. The header is optional for direct API clients, which must compare returned hashes themselves.

Catalog changes require backend restart and runner image rebuild. Source edits require rebuilding the runner. The catalog is trusted developer configuration, never API input. There is no automatic scenario generation. Application/simulation separation and execution restrictions are unchanged.

## Guided dashboard (6 December 2026)

The frontend uses four session-local stages: Explore, Analyse, Verify and Remediate. Example navigation uses neutral labels while rendering original source bytes. Analysis findings decorate source only in the Analyse stage. Technical metadata and input paths are expandable; verification outcomes have plain-language labels and unexpected rows have explicit text markers. Remediation comparison becomes available after a completed analysis for the selected source. Verification remains independent of finding count. Source hash headers and backend orchestration are unchanged. No extra dependencies, executable inputs or study infrastructure were added.

## Visual presentation update (6 December 2026)

The local dashboard now uses a light paper/charcoal/rust visual system with a matching Monaco theme. Header, sidebar, stage navigation and Explore markup were revised; the scenario and source are adjacent on desktop and stacked on mobile. Workflow state, API contracts, source bytes and execution boundaries remain unchanged. No additional frontend dependencies were introduced.

The subsequent user review changed this visual system to neutral dark graphite/grey with copper accents and a matching dark Monaco theme. The layout and execution contracts are unchanged.
