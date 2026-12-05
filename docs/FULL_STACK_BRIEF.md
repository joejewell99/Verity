# VERITY — BEGIN FULL-STACK PROTOTYPE IMPLEMENTATION

## Your task

Begin implementing my final-year computer science project, Verity: An Interactive Security Verification and Visualisation System for AI-Generated Code.

This is an implementation task, not a request for another project proposal or implementation plan.

I want you to create the actual application structure, initialise the correct technology stack, implement the core components and progressively connect them into a functioning full-stack prototype.

Inspect the existing repository before making changes. If the repository is empty, initialise the project from scratch.

Do not stop after explaining what you intend to build. Begin writing the application code during this session.

Keep the implementation relatively high-level, straightforward and suitable for an initial university project prototype. Do not overengineer it.

## 1. Product definition

Verity is a developer-facing web application that combines static vulnerability identification, controlled security verification and interactive visualisation.

The problem is that developers increasingly use AI-generated code that may appear functionally correct while containing security vulnerabilities they do not recognise or understand.

Conventional static analysis tools can identify vulnerabilities, but identifying a vulnerability does not necessarily mean a developer understands its practical consequences.

Verity aims to bridge this gap.

The application should allow developers to examine source code, identify potential security vulnerabilities, run controlled verification scenarios, observe actual security consequences and compare vulnerable implementations with corrected implementations.

The core product workflow is:

Select source code → Analyse with CodeQL → Display findings → Highlight vulnerable code → Run controlled verification → Display actual consequences → Examine corrected implementation → Repeat verification.

The prototype should demonstrate this entire workflow.

Verity is not a new vulnerability detection engine. It integrates CodeQL as an existing detection mechanism.

Verity is also not an AI chatbot or an AI code-generation tool. Do not introduce LLM APIs.

## 2. Research context

The academic aim is to develop and evaluate an interactive security verification system that helps developers understand and remediate SQL injection vulnerabilities in AI-generated code.

The principal research question is:

To what extent does interactive security verification improve developers' ability to recognise, understand and remediate SQL injection vulnerabilities in AI-generated code?

The eventual project will evaluate whether presenting interactive verification evidence improves developer understanding compared with conventional vulnerability reporting.

The prototype is intended to establish technical feasibility before conducting the full research evaluation.

The implementation must preserve the distinction between:

- Vulnerability identification.
- Practical vulnerability verification.
- Visualisation of security consequences.
- Developer understanding.

The system must never imply that detecting no vulnerabilities or failing to reproduce a vulnerability establishes comprehensive software security.

## 3. Mandatory technology stack

Build the application using the following stack.

### Frontend

- React.
- TypeScript.
- Vite.
- Monaco Editor.
- CSS or a lightweight styling solution.
- Fetch API or a straightforward HTTP client.

### Backend

- Java 21, unless the existing environment requires another supported Java version.
- Spring Boot.
- Maven.
- Spring Web.
- Jackson.
- Spring Data JPA where persistence is required.
- PostgreSQL JDBC driver.

Use a compatible stable Spring Boot version.

### Database

- PostgreSQL for persistent application storage.
- A separate PostgreSQL instance for controlled verification scenarios.

The simulation database must never be the same database as the persistent application database.

### Static analysis

- CodeQL CLI.
- Official Python CodeQL query pack.
- Existing SQL injection query identified by `py/sql-injection`.
- SARIF 2.1.0 output.

### Dynamic verification

- Python 3.
- psycopg for PostgreSQL connectivity.
- Reviewed local Python implementations.
- Synthetic database records.
- Docker-based controlled execution.

### Local development

- Docker.
- Docker Compose.
- Git.
- Environment-based configuration.

Do not replace Spring Boot with Node.js, Flask, FastAPI or another backend framework.

Python is used for the code being analysed and verified, not as the main application backend.

Do not replace PostgreSQL with SQLite.

Do not replace CodeQL with a custom vulnerability detector.

## 4. Initial repository structure

Create a straightforward repository structure similar to:

```text
verity/
├── frontend/
│   ├── src/
│   │   ├── components/
│   │   ├── pages/
│   │   ├── services/
│   │   ├── types/
│   │   ├── App.tsx
│   │   └── main.tsx
│   └── package.json
│
├── backend/
│   ├── src/main/java/
│   ├── src/main/resources/
│   ├── src/test/
│   └── pom.xml
│
├── examples/
│   ├── vulnerable/
│   └── corrected/
│
├── verification/
│   ├── runner/
│   └── database/
│
├── docs/
│   ├── PROJECT_CONTEXT.md
│   ├── ARCHITECTURE.md
│   ├── DEVELOPMENT_LOG.md
│   └── PROTOTYPE_RESULTS.md
│
├── docker-compose.yml
├── .env.example
├── .gitignore
├── AGENTS.md
└── README.md
```

Adapt this structure if existing project files establish sensible alternatives.

Do not create unnecessary abstractions or empty components purely to match the directory structure.

## 5. Prototype application requirements

The initial application should contain a single primary dashboard.

The dashboard should support two predefined Python implementations:

1. A vulnerable implementation containing a known SQL injection weakness.
2. A corrected implementation using parameterised database queries.

Both implementations should represent the same intended application functionality.

The developer must be able to:

- Select either implementation.
- View its source code.
- Initiate CodeQL analysis.
- View actual analysis findings.
- See affected source code locations highlighted.
- Inspect available vulnerability data-flow information.
- Run a predefined controlled verification scenario.
- View expected and observed application behaviour.
- Examine returned database records.
- Identify whether unexpected information disclosure occurred.
- Switch to the corrected implementation.
- Repeat the same analysis and verification workflow.

Use real analysis and verification results.

Temporary frontend mock data is acceptable during development only if clearly labelled and subsequently replaced.

## 6. Frontend design

Create a clean, developer-oriented dashboard.

The interface should feel like a lightweight security analysis workspace, rather than a generic business administration dashboard.

Use a restrained, professional visual design with clear typography and readable source code.

A dark developer-tool appearance is a reasonable initial design direction.

The interface should contain the following regions.

### Header

Display:

- Verity branding.
- A short application description.
- Current workspace or prototype status.

### Left sidebar

Display:

- Available local code examples.
- Vulnerable implementation.
- Corrected implementation.
- Analysis engine status.

The sidebar should eventually support GitHub repositories, but GitHub integration is not required in the first implementation.

### Main source code workspace

Use Monaco Editor.

Display the actual Python source code retrieved from the backend.

Include:

- Python syntax highlighting.
- Line numbers.
- Filename.
- Read-only source code presentation.
- Highlighting of affected lines using CodeQL findings.

Where SARIF contains data-flow information, allow users to inspect relevant source locations.

A simple clickable list of data-flow steps is sufficient initially.

Do not build a complex graph visualisation engine.

### Findings panel

Display:

- Analysis status.
- Number of findings.
- Vulnerability name.
- CodeQL rule identifier.
- Description.
- Affected file.
- Source line.
- Relevant data-flow locations where available.
- Whether controlled verification is supported.

Include an Analyse Code button.

Include a Run Verification button for supported scenarios.

### Verification results workspace

Display:

- Scenario description.
- Expected security behaviour.
- Observed security behaviour.
- Expected returned records.
- Actual returned records.
- Unexpected returned records.
- Verification outcome.

Use simple side-by-side panels and database result tables.

Highlight unexpected records clearly.

The purpose of the visualisation is to help developers understand the practical consequences of vulnerable code.

Do not focus on decorative charts or unrelated statistics.

### Remediation comparison

Provide a straightforward way to switch between the vulnerable and corrected implementations.

Allow developers to repeat the same controlled scenario against both implementations.

Eventually this may become a side-by-side code comparison, but a simple implementation selector is sufficient initially.

## 7. Backend architecture

Create a modular Spring Boot application.

Use conventional controller, service, model and repository organisation.

The initial backend should contain the following logical components.

### Example service

Responsible for:

- Listing supported local examples.
- Retrieving their metadata.
- Retrieving their actual source code.
- Resolving approved source directories.
- Associating examples with supported verification scenarios.

Use predefined example identifiers.

Do not accept arbitrary filesystem paths from frontend requests.

### CodeQL analysis service

Responsible for:

- Checking CodeQL availability.
- Preparing temporary analysis workspaces.
- Creating CodeQL databases.
- Executing the SQL injection query.
- Exporting SARIF results.
- Handling process failures and timeouts.
- Returning analysis results.

### SARIF parser

Responsible for converting CodeQL output into application-specific findings.

Extract relevant fields including:

- Rule ID.
- Finding description.
- Reported severity or level.
- Affected file.
- Start line.
- End line.
- Start column.
- End column.
- Data-flow steps where available.

Handle missing optional SARIF fields gracefully.

### Verification service

Responsible for:

- Resolving predefined verification scenarios.
- Preparing controlled database conditions.
- Executing the reviewed Python implementation.
- Collecting actual execution outputs.
- Comparing observed behaviour against expected security properties.
- Classifying verification outcomes.
- Cleaning up temporary resources.

### Persistence component

Use PostgreSQL for storing useful application evidence where appropriate.

For the prototype, keep persistence simple.

At minimum, consider retaining analysis and verification runs, their associated example identifiers, timestamps and outcomes.

Do not build an elaborate database schema before the core workflow functions.

## 8. Initial REST API

Implement a small, clear REST API.

Suggested endpoints:

```text
GET  /api/health
GET  /api/examples
GET  /api/examples/{id}
GET  /api/examples/{id}/source
GET  /api/tools/codeql/status

POST /api/analysis/{exampleId}
POST /api/verification/{exampleId}

GET  /api/analysis/runs/{runId}
GET  /api/verification/runs/{runId}
```

The exact endpoint structure can be refined if necessary.

The frontend must obtain source code, findings and verification results from the backend.

Do not hardcode the final analysis results into React components.

The analysis and verification endpoints must only operate on supported predefined examples.

CodeQL execution may take time. Provide appropriate loading states and bounded execution.

A simple asynchronous run-status mechanism is acceptable if necessary, but do not introduce external message brokers or distributed job queues.

## 9. Application data models

Use straightforward application-specific data models.

A code example should contain information such as:

```text
id
name
description
language
filename
sourceCode
implementationType
verificationSupported
sourceHash
```

An analysis result should contain information such as:

```text
runId
exampleId
status
findings
duration
toolVersion
errorMessage
```

A vulnerability finding should contain information such as:

```text
id
ruleId
title
description
severity
file
startLine
endLine
startColumn
endColumn
dataFlowSteps
```

A verification result should contain information such as:

```text
runId
exampleId
scenarioId
status
expectedBehaviour
observedBehaviour
expectedRecords
observedRecords
unexpectedRecords
outcome
duration
errorMessage
```

These are conceptual data structures, not rigid database schemas.

Use sensible Java records, classes or DTOs and corresponding TypeScript interfaces.

Avoid unnecessary complexity.

## 10. CodeQL integration

CodeQL should run as an external command-line analysis tool.

The Spring Boot backend should coordinate its execution using Java ProcessBuilder.

Do not attempt to install CodeQL as an ordinary Maven dependency or recreate its analysis capabilities.

The CodeQL executable should be configurable through an environment variable or application configuration.

For example:

```text
CODEQL_PATH
CODEQL_WORKSPACE
```

The analysis workflow should be:

1. Resolve the approved Python example directory.
2. Create a unique temporary analysis workspace.
3. Invoke CodeQL to create a Python analysis database.
4. Execute the official SQL injection query.
5. Export findings as SARIF.
6. Parse the SARIF file.
7. Return structured findings to the frontend.
8. Retain relevant evidence.
9. Clean up temporary analysis resources.

Illustrative commands:

```bash
codeql database create ./analysis-db \
  --language=python \
  --source-root=./examples/vulnerable \
  --build-mode=none
```

```bash
codeql database analyze ./analysis-db \
  codeql/python-queries:Security/CWE-089/SqlInjection.ql \
  --format=sarifv2.1.0 \
  --output=./results.sarif
```

These commands are illustrative, not verified against the local environment.

Inspect the installed CodeQL CLI version and query packs. Confirm the correct query path and supported options before implementing the final commands.

The relevant official query documentation is:

https://codeql.github.com/codeql-query-help/python/py-sql-injection/

Confirm applicable CodeQL licensing conditions for the intended academic use and source code.

Do not silently substitute fabricated findings if CodeQL is unavailable.

If CodeQL is not installed, provide a clear unavailable status, document installation requirements and continue implementing the integration components where possible.

Ensure the application can distinguish:

- Analysis not started.
- Analysis running.
- Analysis completed with findings.
- Analysis completed without findings.
- Analysis failed.
- CodeQL unavailable.

A successful analysis containing zero findings must not be described as proof that the source code is secure.

## 11. Python example implementations

Create two small, reviewed Python implementations demonstrating the same database retrieval functionality.

Use PostgreSQL and psycopg.

The vulnerable implementation should contain a deliberate SQL injection weakness in the handling of untrusted input.

The corrected implementation should use appropriate parameterised queries.

The examples must be suitable for analysis by the official CodeQL Python SQL injection query.

The source code analysed by CodeQL must be the same source code executed during verification.

Do not analyse one implementation and then demonstrate a different implementation.

Document whether examples were AI-generated, manually authored or subsequently modified. Do not falsely attribute code provenance.

Keep the examples minimal and understandable so they can be used in academic demonstrations.

## 12. Controlled PostgreSQL verification

Create a small synthetic database containing fictional user records.

Use a separate PostgreSQL simulation environment.

The initial scenario should demonstrate unintended information retrieval.

The intended application behaviour is that a request returns only records permitted by the defined scenario.

Verification should compare actual returned records against independently specified expected records.

Implement three initial experimental conditions:

1. Vulnerable implementation under ordinary input.
2. Vulnerable implementation under a predefined controlled security test.
3. Corrected implementation under the equivalent controlled security test.

The corrected implementation's expected result must be defined according to its actual intended query semantics. Do not assume it always returns exactly one record.

The Python runner should execute the actual reviewed implementation and return structured JSON containing observed outputs and relevant execution information.

Spring Boot should process these outputs and determine the verification outcome.

The verification environment should start from equivalent initial database conditions for each comparable experiment.

Use deterministic synthetic records.

Reset or recreate simulation state between runs.

Do not use real personal data.

Do not interact with external systems.

## 13. Verification outcome classification

Support meaningful outcomes such as:

```text
CONFIRMED_VIOLATION
NO_VIOLATION_OBSERVED
INCONCLUSIVE
EXECUTION_FAILED
UNSUPPORTED
```

A confirmed violation should only be reported when actual observed behaviour violates the scenario's defined security property.

A successful execution alone does not establish a violation.

An unsuccessful reproduction attempt does not establish that the implementation is secure.

Information disclosure must be assessed using returned records, because it can occur without modifying database state.

The frontend should explain these distinctions clearly.

## 14. Docker and local environment

Create a Docker Compose configuration supporting the required local database infrastructure.

Use separate services for:

- Persistent Verity application PostgreSQL.
- Controlled simulation PostgreSQL.

Create an appropriate Python verification runner environment.

The verification runner should only have access to the simulation database and resources required for its predefined scenario.

Use environment variables for configuration.

Do not commit secrets.

Do not expose simulation database ports publicly.

Do not provide the verification runner with access to persistent application storage.

Use restricted networking, appropriate permissions, execution timeouts and resource limits.

Avoid unnecessary host filesystem mounts.

Do not mount the Docker socket into an exposed web application.

For the initial prototype, it is acceptable to run React, Spring Boot and CodeQL directly on the development machine while PostgreSQL and the verification runner use Docker.

Do not force every component into containers if that unnecessarily complicates CodeQL installation and development.

Document the chosen local execution arrangement.

## 15. Security restrictions

The prototype must only analyse and dynamically execute approved local examples.

Do not implement arbitrary repository execution.

Do not allow users to submit arbitrary commands.

Do not allow unrestricted filesystem access.

Do not expose sensitive host resources.

Do not execute code against real external applications or databases.

Docker alone must not be presented as a comprehensive security sandbox for arbitrary untrusted code.

The initial verification safety model depends on executing reviewed predefined implementations in restricted environments.

## 16. Implementation order

Begin actual implementation immediately.

Work through the following stages incrementally.

### Stage 1 — Initialise the application

- Inspect the repository.
- Initialise the React TypeScript Vite frontend.
- Initialise the Java Spring Boot Maven backend.
- Configure PostgreSQL.
- Create the Docker Compose infrastructure.
- Establish the application directory structure.
- Create environment configuration.
- Implement a backend health endpoint.
- Confirm that React can communicate with Spring Boot.

### Stage 2 — Build the initial workspace

- Create the two supported Python examples.
- Implement the example service.
- Implement the example REST endpoints.
- Build the dashboard layout.
- Integrate Monaco Editor.
- Retrieve actual example source code from the backend.
- Implement example switching.

At this stage, the application should already be a usable full-stack source code workspace.

### Stage 3 — Integrate CodeQL

- Check CodeQL availability.
- Establish a working manual analysis command.
- Analyse the vulnerable example.
- Analyse the corrected example.
- Inspect actual SARIF output.
- Implement the CodeQL analysis service.
- Implement SARIF parsing.
- Connect the analysis endpoint to the frontend.
- Display actual findings.
- Highlight actual source code locations.

### Stage 4 — Implement controlled verification

- Create the synthetic PostgreSQL dataset.
- Implement the reviewed Python verification runner.
- Establish repeatable simulation conditions.
- Execute the initial experimental scenarios.
- Capture actual results.
- Implement the Spring Boot verification service.
- Expose the verification endpoint.

### Stage 5 — Connect verification visualisation

- Implement the Run Verification control.
- Display actual expected and observed results.
- Highlight unexpected database records.
- Display verification outcomes.
- Support comparison between vulnerable and corrected implementations.

### Stage 6 — Validate the complete prototype

- Test the full workflow.
- Test both implementations.
- Confirm analysis and verification operate on the same source code.
- Test missing dependencies and execution failures.
- Record genuine experimental results.
- Document how to reproduce the demonstration.

Do not stop after generating this implementation plan.

Start Stage 1 and continue implementing as far as the available environment permits.

If an external dependency prevents a particular stage from being completed, document the blocker and continue with independent implementation work.

## 17. Prototype acceptance criteria

The prototype is successful when I can:

1. Start the local application.
2. Open the React dashboard.
3. Select the vulnerable Python implementation.
4. View its actual source code in Monaco Editor.
5. Click Analyse Code.
6. Obtain genuine CodeQL findings.
7. See the relevant vulnerable source code highlighted.
8. Click Run Verification.
9. Execute the reviewed implementation against synthetic PostgreSQL data.
10. Observe actual returned records.
11. Understand whether a security violation occurred.
12. Select the corrected implementation.
13. Repeat the analysis and verification.
14. Compare the resulting behaviour.

The application does not need to be production-ready.

It does need to demonstrate genuine end-to-end functionality.

## 18. Future application direction

The eventual complete application will support retrieval of selected public GitHub repositories.

It will associate findings with supported verification scenarios where technically appropriate.

However, retrieving source code for static analysis does not automatically make that source code eligible for dynamic execution.

The initial prototype should establish the core local workflow first.

Keep the architecture sufficiently modular to introduce GitHub retrieval later without rewriting the analysis and visualisation components.

Future research evaluation will compare conventional vulnerability reporting with reporting supplemented by interactive verification.

Keep findings and verification presentation sufficiently separable to support these experimental conditions later.

Do not implement the developer study itself yet.

## 19. Out-of-scope features

Do not implement:

- Authentication.
- User accounts.
- Billing.
- Cloud deployment.
- Microservices.
- Kubernetes.
- Distributed job queues.
- AI chatbots.
- LLM integration.
- Custom vulnerability detection algorithms.
- Additional programming languages.
- Additional vulnerability categories.
- Unrestricted repository execution.
- Automated exploitation of external systems.
- Complex graph visualisation.
- Elaborate administrative dashboards.

Focus on the actual Verity workflow.

## 20. Project context and continuity

Create a root AGENTS.md containing persistent project instructions.

Maintain docs/PROJECT_CONTEXT.md containing the research motivation, objectives, scope, technology stack and intended workflow.

Maintain docs/ARCHITECTURE.md describing the actual implemented architecture.

Maintain docs/DEVELOPMENT_LOG.md recording meaningful implementation progress, decisions, blockers and next tasks.

Maintain docs/PROTOTYPE_RESULTS.md recording genuine analysis and verification results.

Keep README.md updated with installation, configuration and execution instructions.

Do not spend the entire first session writing these documents. Create concise initial versions and update them alongside implementation.

Distinguish implemented functionality from planned functionality.

Future coding sessions must be able to recover the project context from these files without access to the original conversation.

## 21. Working expectations

I want you to act as an implementation partner.

Make ordinary engineering decisions independently when they are consistent with the established architecture.

Do not repeatedly ask for confirmation about routine implementation details.

Ask before making substantial changes to the technology stack, academic research direction or security boundaries.

Keep code readable and suitable for an undergraduate developer to understand.

Avoid premature abstraction and unnecessary design patterns.

Run relevant builds and tests.

Report actual results and genuine blockers.

Never fabricate CodeQL findings, verification results or completed functionality.

At the end of the session, summarise:

- What was implemented.
- Which files and components were created.
- What currently works.
- How to start the application.
- Which dependencies remain unavailable.
- What needs implementing next.

## Begin implementation now

Inspect the repository and development environment, initialise the correct full-stack application and begin implementing the Verity prototype.

Do not respond with only a proposed architecture or another lengthy plan.

Create the actual project files, install or configure appropriate dependencies where permitted, write the initial implementation and test the components.

Our objective is a functioning prototype of Verity, built incrementally using React, TypeScript, Monaco Editor, Java Spring Boot, PostgreSQL, CodeQL and controlled Python verification.

Begin now.