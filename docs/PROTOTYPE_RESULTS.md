# Prototype results

## 9 December 2026 - Reduced dashboard scope

Removed the remediation stage and screenshot-specific header/sidebar content, retaining Explore, Analyse and Demonstrate with neutral implementation labels. Neutralised source docstrings without changing executable statements. The TypeScript/Vite production build passed with the existing bundle warning, and the restricted runner was rebuilt for the new source bytes. Earlier CodeQL and execution results remain historical evidence; these presentation changes do not constitute new analysis or exploitation results.

## 7 December 2026 - Progress-report screenshot evidence

Four direct production-dashboard screenshots and report captions are retained in [report evidence](evidence/report-20261207/captions.txt). Fresh live CodeQL analyses reported one vulnerable finding and zero corrected findings. Actual isolated PostgreSQL operations restored eight purchases, deleted eight in the vulnerable consequence simulation, restored them and preserved all eight in the corrected simulation. The browser reported no uncaught page errors. Captures show analysis/data-flow navigation, the browser-only input preview, before/after record loss and side-by-side remediation with both static result counts. Run JSON, capture metadata, original SARIF and source snapshots are retained alongside the figures. No source or presentation code was changed for the screenshots.

The preview is a destructive stacked-statement-style example; it is not executed. The runner performs a fixed synthetic-row deletion, not DROP DATABASE or execution of the displayed Python. These manually authored fixtures do not satisfy the supplied report's AI-generated dataset requirement; GitHub retrieval and multiple current selectable consequence scenarios remain incomplete. Captions map visible features to the supplied requirements without claiming complete requirement coverage or educational effectiveness.

## 5 December 2026 — CodeQL feasibility

Repository was initially empty, with no existing configuration or documentation. This session preserves the supplied brief verbatim in PROJECT_CONTEXT.md.

### Environment observed

Windows, PowerShell; Java 25.0.2 on PATH; Maven 3.9.6 running JDK 23.0.2; Node 24.14.0; npm 11.9.0; Python 3.14.3; Docker CLI 25.0.2. Gradle, psql and CodeQL were not on PATH. PostgreSQL server installation was not established. A local CodeQL CLI 2.27.6 was downloaded from GitHub and verified against the official SHA-256 checksum before extraction. Python query pack 1.9.2 was downloaded to the normal user package cache. Python extractor reported 7.2.1.

### Method and genuine observations

Both manually authored Flask/Psycopg2 source fixtures parsed successfully with Python's AST parser. Each was extracted to a separate CodeQL database using `--language=python --build-mode=none`. Each was analysed with `codeql/python-queries@1.9.2:Security/CWE-089/SqlInjection.ql`, SARIF 2.1.0, two threads and 2048 MB requested RAM. Both commands completed with exit code zero.

| Example | Expected static result | Observed |
| --- | --- | --- |
| Vulnerable | SQL injection finding | One `py/sql-injection` finding at app.py line 21, columns 28–33; rule default level `error` |
| Corrected | No SQL injection finding | Zero results |

The finding says the query depends on a user-provided value. Its actual SARIF path contains line locations 5, 5, 14, 14, 14, 14, 17 and 21. Line 5 is the Flask request import, rather than the intuitive title lookup source line 14; retain the original locations rather than rewriting them. Query construction begins at line 17, and execution is line 21.

Raw evidence: [successful run](evidence/analysis-20261205-052502/commands.txt), [vulnerable SARIF](evidence/analysis-20261205-052502/vulnerable.sarif), [corrected SARIF](evidence/analysis-20261205-052502/corrected.sarif). That directory also includes original source snapshots, SHA-256 hashes, version JSON and create/analyse logs. An independent JSON read asserted the actual result counts were 1 and 0.

### Problems and limits

- Restricted network access initially prevented release metadata retrieval; an approved elevated invocation retrieved the official download and query pack.
- First script attempt stopped because Windows PowerShell treats native stderr progress as an error under `Stop`. The wrapper now captures native messages and checks process exit codes explicitly. The incomplete attempt remains in evidence/analysis-20261205-052449; it is not a completed analysis.
- Extraction emitted Python launcher/version-detection diagnostics but successfully extracted each app.py using Python 3.14.3. Query loading warned about limited heap and disabled stage caching; both analyses completed.
- Docker's initial check could not read user configuration. A check with an empty workspace-local DOCKER_CONFIG reached the engine lookup, which failed because the docker_engine pipe was absent. A running daemon was not available through that endpoint.
- No dynamic execution, synthetic database or information disclosure has been demonstrated. No backend, frontend or screenshot exists yet. No conclusions about general detection accuracy, AI-generated code or educational effectiveness follow from two manually authored fixtures. Zero corrected findings does not establish security.

### Reproduction and next experiment

Follow README.md and scripts/analyse-examples.ps1. Exact executed commands and hashes are retained with the evidence. Preserve source identity when adding dynamic verification. Next: resolve Docker availability; prepare synthetic owner-separated rows and compare ordinary versus fixed injection requests against both exact implementations in disposable PostgreSQL environments.

## 5 December 2026 — Full-stack prototype

Implemented React/TypeScript/Vite with locally bundled Monaco, Spring Boot 3.5.16 (Java 21 compilation target), separate application/simulation PostgreSQL 17.7 services, Psycopg 3 fixtures and a restricted Python runner. New brief preserved in FULL_STACK_BRIEF.md. Current implementation supersedes the earlier statements that backend/frontend and verification were absent; historical experiment records remain unchanged.

### Genuine full-stack observations

| Condition | Ordinary lookup | Test result | Outcome |
| --- | --- | --- | --- |
| Vulnerable, ordinary Welcome input | Record 1, owner 1 | Baseline succeeds | Intended ordinary behaviour observed |
| Vulnerable, fixed security test | Same independent baseline | Records 1, 2 and 3; record 3 belongs to owner 2 | CONFIRMED_VIOLATION |
| Corrected, equivalent fixed test | Record 1, owner 1 | Zero records, matching intended literal-title semantics | NO_VIOLATION_OBSERVED |

Both updated Psycopg 3 fixtures were analysed through the actual Java ProcessBuilder workflow using CodeQL 2.27.6, Python query pack 1.9.2 and the official SQL injection query. Vulnerable: one finding at line 21 with flow locations. Corrected: zero findings. Backend analysis databases were removed while SARIF, source snapshots, command logs and metadata were retained. Executed image source hashes matched backend source hashes for both examples.

Evidence directory: [full-stack run files](evidence/full-stack-20261205/analysis-vulnerable/result.json), with corresponding analysis-corrected, verification-vulnerable and verification-corrected directories. Each analysis includes raw SARIF and source snapshots. Python in the runner was 3.13; installed dependency versions are retained in python-dependencies.txt and the exact Python version in python-version.txt. Fixtures remain manually authored, not a measured AI-generated dataset.

Genuine browser screenshots: [vulnerable workflow](evidence/full-stack-vulnerable.png) and [corrected workflow](evidence/full-stack-corrected.png). Headless installed Chrome exercised source selection, Monaco rendering, real analysis, verification and switching to corrected. Browser reported no uncaught page errors; corrected view contained zero highlighted unexpected rows. The vulnerable table highlighted the owner 2 row. Both screenshots show PostgreSQL retention SAVED.

### Validation

- Maven backend compilation and four JUnit tests passed: missing optional SARIF fields, real captured SARIF/path and negative control, rejected unknown/path example IDs, unavailable CodeQL status.
- TypeScript and Vite production build passed. Monaco produces a large bundle warning; optimisation is deferred for this local prototype.
- Frontend dependency audit initially found a Vite advisory; Vite updated to 6.4.6 and npm reported zero known vulnerabilities.
- Vite proxy returned backend health UP and both actual examples. Unknown analysis example returned HTTP 404. A retained analysis was retrievable through GET run endpoint.
- PostgreSQL query confirmed two analysis and two verification evidence rows after the browser test with persistence enabled. Raw credentials were not included in evidence.
- Compose configuration validated; runner executes non-root with only simulation networking, no host mounts, restricted resources and read-only root. Simulation database has no published port; application database binds localhost only.
- Python syntax checked. Repeated verification runs reset to equivalent seed state and reproduced the same outcomes.

### Failures encountered and resolved

Docker Desktop initially was stopped. Starting the installed application in the background made its Linux engine 25.0.2 available. Restricted-shell access to user Docker configuration required an empty workspace-local DOCKER_CONFIG and approved engine invocation. BuildKit repeatedly failed with `changes out of order` during context transfer; DOCKER_BUILDKIT=0 built the same reviewed image successfully. This workaround is documented in README.

The first browser check completed the vulnerable workflow but failed to locate the corrected selector due to the test's incorrect accessible-name string. Correcting the test selector allowed both complete workflows to pass. No application result was fabricated or substituted.

### Remaining limits

Only the reviewed owner-record scenario is supported. No GitHub integration, developer-study infrastructure or production deployment. Requests are synchronous; UI state is session-local. GET evidence endpoints read local retained files, even when PostgreSQL also stores copies. Dependency failures are explicit; no broad failure-injection suite or comprehensive isolation audit has been completed. Docker is not claimed to support arbitrary untrusted code. The simulation database service persists during the local session, with deterministic per-condition resets and tmpfs storage. Negative results apply only to the selected query and test.

Reproduce through README.md. Next work: review the prototype together, add focused timeout/stale-source and runner-failure tests, and prepare the controlled demonstration for academic evidence collection before expanding scope.

## 5 December 2026 ? Catalog integration validation

Ran scripts/test-workflow.ps1 against the newly launched backend on 127.0.0.1:8081 after rebuilding the reviewed Docker runner. This was real CodeQL/Python/PostgreSQL execution, separate from mocked failure tests.

| Example | Actual CodeQL findings | Actual verification | Retention |
| --- | --- | --- | --- |
| vulnerable | 1 | CONFIRMED_VIOLATION: three test records including owner 2 | SAVED |
| corrected | 0 | NO_VIOLATION_OBSERVED: empty test response | SAVED |

Both baselines matched the full independently configured record 1. Selected, analysed and executed source hashes agreed; runner catalog hashes agreed with backend configuration. GET evidence retrieval assertions passed. Evidence copies, source snapshots, catalog, original SARIF and runner output are retained under [catalog validation evidence](evidence/catalog-20261205/analysis/77f12300-71c8-40ff-8684-495c995514bd/result.json). Corrected analysis run: 26a3bd30-9319-4f55-88e1-a5c8cc89093d. Verification runs: 4d2bc296-8aab-48a5-a169-8516b61b38de and 29af8a06-0326-4e2f-bb1d-f6102d007bcf.

Ten JUnit tests passed. Tests include real local source retrieval/hash checks and captured SARIF parsing; Mockito/MockMvc tests cover API rejection, runner failure, simulated timeout and stale executed-source rejection. Missing CLI tests invoke a deliberately absent executable. These failure tests do not claim real Docker timeout validation. React TypeScript/Vite production build passed; Monaco bundle size warning remains. Initial Maven test compilation failed because old tests used the replaced constructor; tests were updated and the final run passed.

No broad isolation audit or educational-effectiveness evaluation was performed. Negative outcomes remain specific to the predefined conditions.

Headless installed Chrome subsequently passed the updated dashboard check: Monaco rendered actual source, catalog explanations appeared, vulnerable verification highlighted one cross-owner row and corrected verification highlighted zero. No uncaught page errors occurred. Browser requests were routed to the isolated test backend on port 8081. The first restricted-browser navigation timed out; rerunning with approved local browser access passed. [Updated dashboard screenshot](evidence/catalog-dashboard.png).

## 6 December 2026 - Dashboard presentation validation

The dashboard now separates exploration, requested analysis, practical testing and correction comparison. TypeScript/Vite build passed with the existing Monaco chunk-size warning. Headless installed Chrome replayed retained real analysis/verification JSON for both reviewed fixtures and checked discovery labels, correction gating, source hash request headers, evidence tables, finding navigation, stage transitions and mobile document overflow (390px). All assertions passed; no uncaught page errors occurred. These were frontend regression checks with intercepted API responses, not new CodeQL or Docker/PostgreSQL runs. Existing experimental results above remain the execution evidence.

Full initial/final database snapshots are not available in the current frontend API and have not been fabricated. The screen shows actual returned records from each supplied run. Original source comments remain visible in the read-only viewer; neutral navigation does not constitute experimental blinding.

## 7 December 2026 - Transaction-loss consequence simulation

The reviewed purchase fixtures support separate static analysis and simulated deletion. The live workflow observed eight seed rows, eight deletions, an empty repeat and deterministic restoration. The corrected demonstration preserved the seeded records. Real CodeQL reported one vulnerable finding and zero corrected findings. Maven tests, the TypeScript/Vite build and a Chrome dashboard exercise passed. Docker inspection showed separate application and simulation networks. These results illustrate potential loss and expected protection; neither demonstration executes the displayed application. Earlier evidence above describes the previous experiments.

## 7 December 2026 - Runtime cleanup validation

Nine backend tests, backend packaging and the frontend production build passed after removing unused dependencies and types. Rebuilt runner contains Psycopg without Flask. Actual API calls on a separately launched backend confirmed reset to eight purchases, corrected preservation, vulnerable deletion of eight purchases and restoration; all reported PostgreSQL evidence retention SAVED. Production-build Chrome confirmed Monaco source rendering, Python syntax colours and live simulation rows with no page errors. Main JavaScript decreased from 3,511.90 kB to 2,478.44 kB by excluding unused language support. The large-bundle warning remains. No source fixture or original experimental evidence was changed, and CodeQL analysis was not rerun for this cleanup. See DEVELOPMENT_LOG.md for resolved validation failures.
