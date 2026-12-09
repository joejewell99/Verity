# Development log

## 7 December 2026 - Four progress-report figures

Read the user's attached report and mapped four requested figures to its functional requirements. Captured the actual production frontend at 1680 x 1200 CSS pixels and 1.5 device scale, forwarding requests unchanged to the already running local backend on port 8081. No mocked responses, replacement DOM content or compositing. Fresh CodeQL analyses returned vulnerable=1 and corrected=0. Browser interactions exercised actual synthetic PostgreSQL seed/reset, eight-row deletion, restoration and corrected preservation, and asserted zero page errors. Inspected all four PNGs. Retained API results, original analysis evidence, exact source snapshots, run identifiers and a capture manifest under docs/evidence/report-20261207. Added report-ready captions and explicit requirement limitations. A convenience ZIP containing only the four PNGs and captions is in ignored .work/verity-report-screenshots.zip. The database finishes with all eight purchases present. No runtime code changes or new dependency were needed; existing tests/builds were not rerun because this milestone adds evidence and documentation only.

## 5 December 2026

Inspected the empty workspace and available tools; preserved the complete supplied brief in PROJECT_CONTEXT.md and created agent instructions, actual architecture, implementation plan, README and results documentation.

Added two minimal manually authored Python fixtures using Flask request input and Psycopg2 operations, differing in SQL construction and binding. This keeps the future verification implementation identical to the analysed source and uses standard CodeQL source/sink models. No implementation was executed dynamically.

Installed workspace-local CodeQL CLI 2.27.6 after official checksum verification and downloaded Python query pack 1.9.2. Added a PowerShell runner retaining separate databases, source snapshots/hashes, commands, logs and SARIF. Corrected native stderr handling after the initial run stopped on progress output.

Both static analyses completed. Actual SARIF contains one py/sql-injection finding for the vulnerable fixture (line 21, with path) and zero results for the corrected fixture. Verified JSON counts and Python syntax. Evidence and limitations are recorded in PROTOTYPE_RESULTS.md. Tool directories and generated databases are ignored.

Outstanding: Docker engine unavailable at the tested endpoint; PostgreSQL verification unimplemented; JDK selection differs between Java and Maven. The runner is a manual experiment tool without a process timeout. Next logical task: controlled PostgreSQL feasibility, before backend or frontend integration. No architecture or research direction change was introduced.

## 5 December 2026 — Full-stack implementation

Implemented the subsequent FULL_STACK_BRIEF.md request across frontend, backend, verification and infrastructure. React/TypeScript/Vite/Monaco now retrieves actual backend source, switches examples, displays real CodeQL findings, highlights source and navigates flow steps. Verification displays expected versus observed rows, cross-owner disclosure, ordinary baseline and comparison outcomes.

Spring Boot 3.5.16/Maven targets Java 21 and runs with installed JDK 23. Services separate examples, bounded process execution, CodeQL, optional-field SARIF parsing, Docker verification and evidence retention. JDBC stores simple JSON evidence in separate application PostgreSQL when enabled; local evidence always remains. No JPA layer was necessary for one table. Source SHA-256 links selected, analysed and executed implementations.

Added separate PostgreSQL Compose services and a non-root restricted Python/Psycopg 3 runner. Modified both manually authored fixtures to Psycopg 3, then reran actual CodeQL and dynamic verification. Deterministic seed resets and advisory locking maintain equivalent conditions. No simulation ports or host mounts; only application DB binds localhost. Generated ignored .env with distinct random local passwords. Added launch scripts and reproducible README.

Resolved stopped Docker Desktop and worked around old BuildKit context-transfer failure using legacy builder. Updated Vite after dependency audit. Corrected a browser-test selector mismatch. Results: vulnerable one static finding and three returned test rows including another owner's record; corrected zero static findings and zero test rows. Both ordinary baselines returned record 1. Both complete Chrome workflows passed with no page errors; screenshots and original evidence retained. PostgreSQL retained two analysis and two verification runs. Four JUnit tests, production frontend build, proxy checks, unknown-ID rejection and evidence retrieval passed.

Known limits and detailed outcomes are in PROTOTYPE_RESULTS.md and ARCHITECTURE.md. No external dependency currently blocks the demonstrated local workflow. Next: inspect the functional prototype with the user; strengthen targeted failure tests and academic demonstration materials. Keep repository/GitHub and study expansion deferred.

## 5 December 2026 ? Additional implementation clarifications

Read the attached clarifications and existing research/implementation documents. Found a partially introduced Catalog/SourceProvider layer with missing ExampleService, preventing backend compilation. Completed configuration-driven source retrieval and scenario integration rather than rebuilding the demonstrated stack. Preserved the supplied clarifications in IMPLEMENTATION_CLARIFICATIONS.md.

Added VerificationEvaluator with independent full-record expectations; catalog-driven runner inputs, source/catalog identity checks, retained configuration/provenance and finding-to-scenario associations. Updated dashboard selection, explanations and verification availability from metadata. Added displayed-source hash request headers and HTTP 409 stale-revision rejection. Both reviewed implementations remain eligible when static results are empty.

Added focused unit/MockMvc tests and scripts/test-workflow.ps1 for real integration. Ten JUnit tests passed; frontend production build passed with the existing Monaco size warning. Rebuilt runner via start-infrastructure.ps1 using the documented legacy-builder workaround. Docker engine access required sandbox escalation; approved execution succeeded. Started backend via start-backend.ps1 on port 8081 for isolated validation. Real CodeQL and PostgreSQL integration passed for both fixtures, including source-hash agreement, retained evidence retrieval and PostgreSQL SAVED status. Original evidence was preserved.

No research, stack or execution-boundary changes. No original Semester 1 report file was available in the workspace; preserved the supplied PROJECT_CONTEXT research questions and scope. Next work is user review of the educational presentation and preparing the academic demonstration, without adding GitHub retrieval or study infrastructure.

## 5 December 2026 - Public Git version control setup

Initialised Git on main without removing existing project files. The user explicitly requested public visibility, superseding the private setting in the attached setup brief. GitHub CLI authenticated as joejewell99 outside the restricted sandbox; no existing joejewell99/Verity repository was found. Configured repository-local author Joseph Jewell with GitHub's ID-based noreply address.

Expanded .gitignore for local credentials, tooling, dependencies, databases, caches and build output. Added .gitattributes to preserve exact fixture and original evidence bytes for recorded SHA-256 linkage. Reviewed 126 staged files: no matches for actual local .env secrets or common token/private-key signatures; no .env, tooling, generated analysis databases, node_modules or target output staged. Retained the placeholder .env.example and selected original synthetic experiment evidence. Added the authorised ongoing review/test/document/commit/push workflow to AGENTS.md. Ten backend tests passed again. Publication and remote verification are performed after this preparatory commit; do not infer success solely from this log entry.

Public repository creation and initial push succeeded: https://github.com/joejewell99/Verity. GitHub reports PUBLIC visibility and default branch main. Initial commit a717d55 (chore: initialise Verity full-stack research project) matched remote refs/heads/main; local main tracks origin/main. Frontend production build also passed, with the existing Monaco bundle-size warning. Git initially rejected mixed sandbox/user ownership; used a workspace-specific safe.directory entry for the user's Git account rather than disabling ownership checks globally. No authentication blocker remains. Future milestones follow AGENTS.md's review/test/document/commit/push workflow.

## 6 December 2026 - Guided dashboard redesign

Replaced the simultaneous technical dashboard with Explore, Analyse, Verify and Remediate stages. Added plain-language task guidance, explanations of static checks and SQL injection, readable outcome labels, neutral Implementation A/B navigation, and expandable technical findings/provenance. Remediation is revealed after the selected implementation completes analysis; navigation retains session results. Actual source remains unmodified, including its original comments, so this is not a blinded study interface. No study effectiveness is claimed.

Kept existing API calls, displayed-source hash headers, reviewed scenario eligibility and backend execution boundaries. Practical tests remain available independently of finding count. Expected/observed tables retain actual API records, and other-owner rows now include a text warning as well as colour. Did not add fabricated initial/final database snapshots: the current API does not expose those states. One reviewed scenario remains supported.

Validation: TypeScript/Vite production build passed (existing Monaco bundle-size warning). Headless Chrome passed neutral navigation, remediation gating, both implementations' retained analysis and verification display, source hash headers, finding navigation, stage switching, no uncaught page errors and no horizontal document overflow at 390px. Browser API responses replayed existing genuine local evidence; these checks are UI regressions, not fresh CodeQL/PostgreSQL experiments. Screenshots and browser harness remain in ignored .work. No new dependencies or backend changes.

## 6 December 2026 - Visual workbench overhaul (local review)

At the user's request, replaced the dark navy/mint dashboard styling with warm off-white surfaces, charcoal text, restrained rust accents, serif display headings and compact monospaced labels. Rebuilt the header, implementation rail, stage navigation, file headers and Explore composition. Desktop now places a scenario brief beside the code; mobile stacks the content. Added a matching light Monaco theme, focus outlines and reduced-motion support. Source bytes, API calls, scenario restrictions and source-hash checks are unchanged. No new dependencies.

TypeScript/Vite production build passed with the existing Monaco bundle warning. Headless Chrome inspected the actual running Explore page at 1500px and 390px and captured ignored local screenshots; no mobile document overflow. The UI regression harness passed both retained analysis/test displays, discovery/remediation gates, finding navigation, source hash headers, stage switching and zero page errors. The first harness attempt timed out because stage accessible names changed; selectors were updated and the rerun passed. Regression requests replay historical real evidence rather than claiming fresh CodeQL/PostgreSQL runs. Changes remain uncommitted and unpushed as explicitly requested by the user.

### Dark theme revision

Changed the workbench to a dark theme, then removed olive/green casts at the user's request. Surfaces and secondary text use neutral graphite/grey; copper remains the accent. Monaco uses a matching dark theme with warm neutral strings. Fixed Windows-1252 corruption in UI punctuation found during screenshot review. Headless Chrome regression checks passed with replayed evidence and no mobile document overflow. No commits or pushes were made.

## 7 December 2026 - Transaction-loss consequence simulation

The reviewed purchase fixtures support separate static analysis and simulated deletion. The live workflow observed eight seed rows, eight deletions, an empty repeat and deterministic restoration. The corrected demonstration preserved the seeded records. Real CodeQL reported one vulnerable finding and zero corrected findings. Maven tests, the TypeScript/Vite build and a Chrome dashboard exercise passed. Docker inspection showed separate application and simulation networks. These results illustrate potential loss and expected protection; neither demonstration executes the displayed application. Earlier evidence above describes the previous experiments.

## 7 December 2026 - Unused runtime dependency and asset cleanup

Removed Flask from the restricted runner requirements and the unused catalog COPY from its image. The displayed Flask fixtures remain unchanged for CodeQL and source-hash provenance; the simulation does not import them. Removed the unused Spring JDBC starter and redundant datasource auto-configuration exclusion: persistence uses java.sql directly with the retained PostgreSQL driver. Removed obsolete frontend verification/row/scenario types and unused Example properties. Limited Monaco imports to the editor API and Python grammar, reducing the main production JavaScript from 3,511.90 kB to 2,478.44 kB and transformed modules from 1,091 to 625. The existing large-chunk warning remains.

Deleted five ignored local review PNGs, four one-off Python editing scripts and a scratch access-check file. Kept original tracked research evidence (including its three referenced screenshots), source snapshots, CodeQL tools, startup/build configuration and useful tests. These support reproducibility and maintaining the application; they are not all runtime inputs. No credentials or generated databases were added.

Validation: nine Maven tests and backend packaging passed; TypeScript/Vite production build passed. Initial runner rebuild failed because Docker Desktop was stopped. Started the installed application and rebuilt successfully through scripts/start-infrastructure.ps1 with the documented legacy builder setting. Started the updated backend through scripts/start-backend.ps1 on port 8081. Actual PostgreSQL reset, corrected preservation, vulnerable eight-row deletion and final reset passed with SAVED evidence persistence. Production-build Chrome check passed Monaco rendering, asynchronously loaded Python token colours, live simulation display and zero page errors. Browser harness initially closed with a pending CodeQL status request and checked colours before grammar loading; teardown and readiness were corrected before the passing run. No new CodeQL analysis or educational-effectiveness claim is made by this cleanup.
# 9 December 2026 - Progress-report interface scope

Reduced future routine output: successful read-only simulation requests discard their temporary run directory and skip evidence persistence; successful analyses and simulations discard routine progress logs. Meaningful results and failure diagnostics remain retained. Added a regression check for state-read non-retention; original research evidence unchanged.

Removed ignored disposable .work CodeQL databases from the two 5 December feasibility attempts, six obsolete one-off browser check scripts, loose API/verification scratch JSON, inactive demo-backend/status logs and the duplicate screenshot archive. Retained docs/evidence originals, runtime .work/evidence used by retrieval endpoints, active launch logs, Docker config, screenshot capture tooling/dependencies and publication backups. Generated databases can be recreated; deleted ignored scratch files have no Git recovery.

Cleanup: removed obsolete header/sidebar/remediation/summary styles, unused finding props and frontend metadata fields, dead shop-message state, unreachable result-title logic, ordinary current-source comments and an unused test field/import. Removed scripts/test-dashboard.cjs because its selectors and assertions targeted the replaced interface. Kept backend regression tests, the real workflow check, Vite's required type-reference directive and original research evidence. No standalone diagrams were found in current project documentation. Frontend build passed with the existing bundle warning; runner rebuilt. No new CodeQL findings or security results claimed.

Consolidated the remaining Explore prompt and action into a compact toolbar above the full-width editor, with a copper outline button and stacked mobile layout. Recent presentation edits also remove the provenance disclosure and scenario copy, rename stage 03 to Simulate and its heading to YOU ARE THE ATTACKER, and add a search-icon submit control to the mock shop. Database result panels now appear only after a simulation; reset clears them. Original retained evidence remains unchanged.

Removed the red before/current summary banner. The “Current database” panel now always uses the after snapshot rather than showing the pre-simulation state under a current-state heading. The separate attack-result panel retains removed-record comparison evidence.

Renamed comparison headings to “Current database” (explicitly marked as before the simulation) and “Database after SQL injection attack”. Reset now shows only the restored current database, clearing the comparison display. The existing simulation disclosure remains visible; the heading does not signify actual execution of the input SQL.

Replaced ambiguous deletion tables with explicit Before and After snapshots and a before/current count summary. Before rows remain unmodified. After shows the actual remaining count and rows, with red struck-through removed rows separately labelled as comparison evidence, not current database contents. Removed rows are derived from order IDs absent from the after snapshot.

At the user's request, the mini shop now shows all customers' purchases rather than filtering to customer 1. Each card identifies the customer. This is a synthetic all-customer transaction-history display, not an authenticated customer's account; the underlying Python fixture still uses customer 1 for its intended removal operation.

Set the mock shop viewport to 390px with internal vertical scrolling and contained scroll behaviour. Purchase cards already derive from the latest simulation response's after snapshot: deletion removes them from the shop and reset restores them without separate mock data.

Updated the mock shop to a Store.com header with purchase-history navigation, basket and default account icons, and a white purchase-list surface. The field now searches customer 1's product names locally on Enter; the exact predefined injection still triggers the fixed deletion simulation. Reset clears the search. This visual search interaction does not execute the displayed Python removal endpoint. Frontend production build passed with the existing bundle warning.

Revised the mini shop following user clarification: customer 1's purchase cards and editable removal form sit inside the mock site; all-customer database snapshots and simulation controls sit outside it. Only the exact predefined injection example triggers the existing fixed operation. Other submissions show an unsupported-input message and perform no operation. Input remains browser-local. This presents the attacker interaction separately from the database observer view.

The demonstration now sits inside a small scrollable shop page with purchase-history data, a product field and a Remove purchase submit button. Removed the Enter instruction. The example-input control only fills the field; submission triggers the existing fixed simulation, and Reset Database retains its previous behaviour. A short simulation note distinguishes the preview from executed SQL. No arbitrary input or execution was introduced.

Finding presentation now exposes the SARIF rule fullDescription as a “Why this matters” explanation when supplied. Result-message SARIF numeric links are displayed as plain text. A compact path groups repeated file/line locations and shows actual source excerpts with clickable navigation; all original steps remain in expandable CodeQL details. “Show me why” opens the existing simulation (zero findings uses “Explore the simulation”). Nine backend tests and the frontend build passed; existing bundle warning remains. Backend restarted to load the parser change. No new CodeQL or security experiment was run.

Simplified the Analyse stage heading to “Discover the issue” and removed its two introductory paragraphs. Its action button now follows the dark outlined, copper-accented demonstration controls. Analysis behaviour is unchanged.

Follow-up: removed module docstrings and inline comments from both current Python fixtures, renamed visible dataset titles to “purchase history dataset example”, and removed the sidebar tagline. Executable statements are unchanged; original evidence snapshots are preserved. Frontend production build passed with the existing bundle warning and the runner was rebuilt for the updated source hashes. Analysis must be rerun to obtain findings for the new line locations.

Removed the Remediate screen and comparison guidance, the top branding bar, and sidebar method, connection and footer content at the user's request. Implementation selection uses neutral A/B labels and the demonstration no longer displays catalog names revealing the variant. Source fixture docstrings now use identical neutral wording; original experimental snapshots remain unchanged. Rebuild the runner to match the updated source hashes. Analysis and fixed consequence operations remain available; this is not participant blinding or an educational-effectiveness result.

