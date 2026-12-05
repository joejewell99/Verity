# VERITY — MASTER PROJECT CONTEXT AND PROTOTYPE IMPLEMENTATION BRIEF

## 1. Your role

You are acting as my software engineering assistant throughout the development of my final-year undergraduate computer science research project.

The project is called **Verity: An Interactive Security Verification and Visualisation System for AI-Generated Code**.

You must understand the complete project context before making architectural decisions or implementing functionality.

We are currently beginning development of the preliminary Semester 1 prototype. We are NOT attempting to build the complete production-ready application yet.

The immediate objective is to establish a functional proof of concept demonstrating that the central technical and educational workflow is feasible.

Keep the implementation straightforward, understandable, modular and extensible. Avoid unnecessary abstractions, premature optimisation and overengineering.

I need to understand the implementation myself because this is an academic project that I will eventually need to explain, evaluate and defend.

Do not make substantial architectural or research-direction changes without discussing them with me.

## 2. Project background and motivation

Artificial intelligence is increasingly being used to generate software implementations. Developers can describe functionality using natural language and receive substantial amounts of generated source code.

This has encouraged development practices such as vibe coding, where developers may focus more heavily on describing desired functionality and evaluating generated outputs than manually constructing every implementation.

However, functional correctness does not establish software security.

AI-generated code may appear to work correctly while containing vulnerabilities that developers do not recognise or understand.

Existing research has demonstrated that:

- AI coding assistants can generate vulnerable implementations.
- Developers may express confidence in generated code despite its security weaknesses.
- Vulnerability identification does not necessarily establish developer comprehension.
- Conventional static analysis notifications do not always communicate vulnerabilities sufficiently for developers to determine appropriate corrections.

Verity investigates whether presenting practical, observable security consequences alongside conventional vulnerability findings can improve developers' understanding of vulnerable AI-generated code.

The project is not fundamentally about inventing a new vulnerability detection algorithm.

It is about integrating existing vulnerability detection mechanisms with controlled verification and interactive visualisation, and subsequently evaluating whether this improves developer understanding.

## 3. Academic research aim

The aim of this project is to develop and evaluate an interactive security verification system that helps developers understand and remediate SQL injection vulnerabilities in AI-generated code.

The principal research question is:

**To what extent does interactive security verification improve developers' ability to recognise, understand and remediate SQL injection vulnerabilities in AI-generated code?**

The secondary research questions are:

**RQ1:** How effectively can existing security analysis tools and controlled verification tests identify and reproduce SQL injection vulnerabilities in AI-generated Python code?

**RQ2:** Does presenting interactive verification evidence improve vulnerability recognition, understanding and remediation accuracy compared with conventional vulnerability reporting?

**RQ3:** How does observing the practical consequences of vulnerable code influence developers' perceived security awareness when using AI coding tools?

All major implementation decisions should remain aligned with these research questions.

## 4. Project objectives

The principal objectives are to:

1. Investigate existing research and security analysis tools suitable for identifying SQL injection vulnerabilities.
2. Develop a web application integrating GitHub with existing vulnerability detection mechanisms.
3. Implement controlled verification tests using isolated databases containing synthetic data.
4. Present vulnerability findings and observed security consequences through an interactive dashboard.
5. Evaluate identification accuracy and verification effectiveness using known vulnerable and non-vulnerable implementations.
6. Conduct a comparative developer study assessing usability, vulnerability recognition, understanding and security awareness.

The technical investigation establishes whether Verity can produce reliable evidence.

The developer study establishes whether presenting that evidence has educational value.

## 5. What Verity is

Verity is a web-based interactive security verification and visualisation system.

The intended complete system allows a developer to:

1. Select supported source code, eventually including supported public GitHub repositories.
2. Analyse the source code using an existing vulnerability detection mechanism.
3. Examine identified vulnerabilities.
4. See the relevant vulnerable source code highlighted.
5. Examine the data-flow path associated with a vulnerability, where available.
6. Initiate a controlled verification scenario.
7. Observe the practical security consequences.
8. Compare expected and observed application or database behaviour.
9. Examine a corrected implementation.
10. Repeat the same verification scenario against the corrected implementation.

The important educational relationship is:

Source code → Vulnerability finding → Controlled verification → Observable consequence → Remediation → Reverification.

The application should make this relationship understandable to developers with programming experience but varying levels of cybersecurity knowledge.

## 6. What Verity is NOT

Verity is not intended to be:

- A replacement for CodeQL.
- A new static analysis engine.
- An AI-powered vulnerability detector.
- A general-purpose penetration testing platform.
- An autonomous exploitation framework.
- A production security assurance platform.
- A system that guarantees software is secure.
- A platform for unrestricted execution of arbitrary GitHub repositories.
- A comprehensive replacement for existing cybersecurity tools.

Do not introduce LLM APIs or AI-generated explanations simply because the project concerns AI-generated code.

AI-generated code is the subject of the investigation, not necessarily a technology required within Verity itself.

## 7. Current project scope

The project originally considered multiple vulnerability categories, including SQL injection, cross-site scripting and insecure deserialisation.

The scope has deliberately been reduced to SQL injection.

This decision was made because supporting multiple vulnerability categories would introduce different execution requirements, security properties and visualisation challenges.

SQL injection provides a suitable basis for this investigation because its consequences can be observed through application responses and database behaviour.

The current supported programming language is Python.

The current supported database management system is PostgreSQL.

The preliminary prototype should focus on a single controlled SQL injection scenario involving unintended information retrieval.

Additional languages, vulnerability categories and complex verification scenarios are future work.

## 8. Technology stack

The established application stack is:

### Frontend

- React.
- Monaco Editor for displaying and highlighting source code.
- A straightforward dashboard interface.
- REST API communication with the Spring Boot backend.

TypeScript and Vite are reasonable proposed choices for the frontend if the repository does not already establish alternatives.

Do not introduce a large frontend framework or complicated state-management library unless there is a clear requirement.

### Backend

- Java.
- Spring Boot.
- REST API.
- Jackson for processing JSON and SARIF results.
- Java ProcessBuilder, or an equally straightforward mechanism, for invoking external command-line tools.

Use conventional Spring Boot component organisation, separating controllers, services and relevant data models.

Select compatible Java and Spring Boot versions based on the existing environment. Do not unnecessarily replace existing project configurations.

### Database

PostgreSQL will serve two distinct purposes in the complete system:

1. Persistent application storage for code examples, repository references, findings and verification evidence.
2. Separate disposable simulation databases containing synthetic records.

The persistent application database and verification databases must remain separate.

Verification scenarios must never operate against the application's own persistent database.

For the preliminary prototype, persistent storage may remain minimal if it is not required to demonstrate the central workflow.

### Vulnerability identification

- GitHub CodeQL CLI.
- Existing Python SQL injection query.
- SARIF output.

### Controlled verification

- Python.
- PostgreSQL.
- Reviewed, predefined Python implementations.
- Synthetic database records.
- Isolated execution environments.

Docker and Docker Compose are proposed mechanisms for creating reproducible local verification environments, subject to compatibility with the development environment.

They are implementation recommendations rather than previously established academic requirements.

### Development principles

- Modular architecture.
- Clear separation of responsibilities.
- Reproducible experiments.
- Explicit error handling.
- Minimal dependencies.
- Understandable code.
- Appropriate documentation.

## 9. Why CodeQL was selected

The project investigated three existing vulnerability detection approaches:

### Bandit

Bandit provides lightweight Python-specific security analysis.

Its B608 check identifies potentially insecure SQL statement construction.

However, identifying suspicious SQL construction does not necessarily establish the complete relationship between untrusted input and a security-sensitive database operation.

### Semgrep

Semgrep provides configurable source code analysis and taint analysis capabilities.

Its available vulnerability context depends on the configured rules and analysis capabilities.

### CodeQL

CodeQL constructs a semantic representation of source code and executes queries against that representation.

Its existing Python SQL injection query is a path-problem query capable of reporting data-flow relationships associated with insecure database operations.

CodeQL was selected because the available source locations and data-flow paths align particularly well with Verity's educational and visualisation objectives.

The additional integration complexity is considered justified by the potential value of communicating how untrusted input reaches a vulnerable database operation.

However, this selection is currently based primarily on documented capabilities.

The preliminary prototype must establish practical feasibility rather than assume successful integration.

## 10. How CodeQL should be integrated

Do not implement a custom CodeQL analysis engine.

Use the existing CodeQL command-line interface.

The intended workflow is:

1. Identify a directory containing supported Python source code.
2. Create a temporary CodeQL analysis database from that source code.
3. Execute the existing Python SQL injection query.
4. Export the results in SARIF format.
5. Parse the SARIF output in the Spring Boot backend.
6. Convert the findings into an application-friendly representation.
7. Return the findings to the React frontend.
8. Highlight the relevant source code locations.
9. Present associated data-flow paths where available.

The relevant CodeQL query identifier is `py/sql-injection`.

Official query documentation:

https://codeql.github.com/codeql-query-help/python/py-sql-injection/

Conceptual CLI commands:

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

These commands are illustrative.

Verify the installed CodeQL version, supported command options, query pack availability and actual query path before relying on them.

Check the applicable CodeQL licensing conditions for this academic project and intended source repositories. Do not assume that the CLI is unrestricted for every use case.

The Spring Boot backend should invoke CodeQL through a dedicated analysis service or adapter.

A possible implementation approach is Java ProcessBuilder.

The CodeQL executable path should be configurable rather than hardcoded to one developer's machine.

The analysis service should eventually handle:

- Source directory selection.
- Temporary analysis directories.
- Database creation.
- Query execution.
- SARIF output generation.
- Process exit codes.
- Standard output and error output.
- Execution timeouts.
- Failure reporting.
- Temporary resource cleanup.

Do not construct shell commands using untrusted user input.

For the prototype, analysis should be restricted to known local example directories.

Do not attempt arbitrary repository execution.

### SARIF processing

SARIF is a structured JSON-based format for communicating static analysis results.

Extract the information needed by Verity, including where available:

- Rule identifier.
- Vulnerability description.
- Severity or reported level.
- Affected source file.
- Start and end line.
- Start and end column.
- Relevant source code locations.
- Data-flow or code-flow locations.

Do not assume every finding contains every optional SARIF field.

The frontend should consume a simplified application-specific representation rather than being responsible for parsing the complete SARIF specification.

Preserve original analysis output where useful for academic evidence and reproducibility.

## 11. Controlled verification

Static analysis and dynamic verification are distinct components.

Static analysis identifies potential security weaknesses.

Dynamic verification examines whether a specified security violation occurs under controlled execution conditions.

A CodeQL finding must not automatically be described as a confirmed security violation.

Similarly, a failed verification attempt must not automatically be interpreted as proof that the implementation is secure.

Each supported verification scenario should define:

- The exact implementation being evaluated.
- Its initial database state.
- Its intended application operation.
- The expected security property.
- The predefined test input.
- The observed application response.
- Any relevant observed database changes.
- The verification outcome.

For the preliminary prototype, use two corresponding Python implementations:

1. A known vulnerable implementation.
2. A corrected implementation using appropriate parameterised database queries.

Both implementations should operate against equivalent synthetic PostgreSQL data.

The first scenario should demonstrate unintended information retrieval.

For example, a synthetic application may be intended to retrieve only a particular authorised record.

The vulnerable implementation may return additional records under a predefined controlled test.

The corrected implementation should maintain the intended access restrictions under equivalent conditions.

Use only synthetic data and reviewed local implementations.

Do not interact with real external applications, live databases, sensitive information or arbitrary remote systems.

Ensure that the exact source code analysed by CodeQL is the source code associated with the verification scenario.

Do not silently substitute an unrelated demonstration and describe it as verification of the original finding.

If a finding has no supported verification scenario, the application should communicate that limitation.

## 12. Verification outcome classification

The system should distinguish between outcomes such as:

- Confirmed security violation.
- No security violation observed under the specified test.
- Inconclusive verification.
- Execution failure.
- Unsupported verification scenario.

These labels may be refined during implementation.

The fundamental requirement is that the system must not equate an unsuccessful test with comprehensive security assurance.

For an information disclosure scenario, verification must examine returned data rather than relying solely on changes to stored database records.

Information disclosure may occur without modifying database state.

## 13. Proposed system architecture

The complete system is expected to contain the following components:

### React frontend

Responsible for:

- Selecting supported code examples.
- Displaying source code.
- Displaying vulnerability findings.
- Highlighting relevant source locations.
- Presenting data-flow information.
- Initiating verification.
- Displaying expected and observed outcomes.
- Comparing vulnerable and corrected implementations.

### Spring Boot backend

Responsible for:

- Exposing REST endpoints.
- Coordinating source code retrieval.
- Invoking the CodeQL analysis component.
- Processing SARIF results.
- Associating findings with supported verification scenarios.
- Coordinating controlled execution.
- Returning structured results.
- Eventually persisting relevant evidence.

### CodeQL analysis adapter

Responsible for:

- Preparing analysis workspaces.
- Creating CodeQL databases.
- Executing the relevant query.
- Producing and processing SARIF results.

### Verification component

Responsible for:

- Preparing controlled execution environments.
- Initialising synthetic database records.
- Executing reviewed Python implementations.
- Collecting observed outputs.
- Comparing results against expected security properties.
- Cleaning up temporary resources.

### Persistent application storage

Eventually responsible for retaining:

- Code examples.
- Source code provenance.
- Repository revisions.
- Analysis results.
- Verification outcomes.
- Relevant execution metadata.

### Disposable simulation databases

Responsible for providing controlled PostgreSQL environments for verification scenarios.

The verification environment must remain separate from persistent application storage.

## 14. Intended user interface

Verity should eventually provide a coherent interactive dashboard.

The proposed interface consists of:

### Source code viewer

Use Monaco Editor to display Python source code.

Highlight vulnerable lines based on actual CodeQL source locations.

Where available, allow developers to navigate between relevant data-flow locations.

### Findings panel

Display:

- Vulnerability type.
- Vulnerability description.
- Affected source file and line.
- Relevant analysis context.
- Verification availability.

### Verification controls

Provide a straightforward control allowing the developer to initiate a supported verification scenario.

Clearly communicate whether verification is running, completed, unsupported or unsuccessful.

### Results workspace

Display:

- Expected application behaviour.
- Observed application behaviour.
- Expected returned records.
- Actual returned records.
- Unexpected information disclosure, where demonstrated.
- Verification outcome.
- Relevant explanatory information.

### Remediation comparison

Allow the developer to examine the corrected implementation and repeat the same controlled verification scenario.

The prototype does not require a sophisticated visualisation engine.

Simple tables, highlighted records, clear source code highlighting and concise explanations are sufficient.

Prioritise communicating the relationship between the code and its security consequences.

The interface should resemble a developer-facing security tool rather than a generic administrative dashboard.

## 15. Semester 1 preliminary prototype

This is our immediate implementation target.

We are building a small vertical proof of concept, not the complete application.

The prototype must establish whether CodeQL vulnerability identification can be connected to controlled PostgreSQL verification and interactive evidence presentation.

The minimum viable prototype should support:

1. Two local Python source code examples representing vulnerable and corrected implementations.
2. A synthetic PostgreSQL dataset.
3. Real CodeQL analysis of the vulnerable implementation.
4. Real CodeQL analysis of the corrected implementation.
5. Actual SARIF output.
6. Backend processing of the analysis results.
7. A basic React dashboard.
8. Source code display using Monaco Editor.
9. Highlighting of an actual CodeQL finding.
10. A control for initiating a predefined verification scenario.
11. Actual execution of the reviewed Python implementation.
12. Presentation of expected and observed database outputs.
13. Comparison of vulnerable and corrected behaviour.

The central demonstration should be:

- Select the vulnerable implementation.
- Analyse it using CodeQL.
- Observe the reported SQL injection finding.
- Inspect the affected source code.
- Run the controlled verification.
- Observe whether unintended records are returned.
- Select the corrected implementation.
- Repeat the analysis and verification.
- Compare the resulting behaviour.

Do not fabricate findings or verification outcomes.

If temporary mock data is necessary during frontend development, label it explicitly and replace it with real backend results before considering the prototype complete.

## 16. Initial verification experiments

The initial prototype should investigate three basic conditions.

### Experiment A: Vulnerable implementation under ordinary input

Expected outcome:

The intended records are returned.

### Experiment B: Vulnerable implementation under predefined controlled test input

Expected outcome:

The intended information access restrictions may be violated.

### Experiment C: Corrected implementation under equivalent controlled test input

Expected outcome:

The intended information access restrictions are maintained.

These are experimental expectations, not established results.

Actual execution must determine whether the expectations are satisfied.

Record the real results, including failures and unexpected outcomes.

## 17. Functional requirements of the complete project

The following requirements are established in the academic report.

FR1: Retrieve supported Python source code from selected public GitHub repositories.

FR2: Integrate CodeQL for SQL injection vulnerability identification.

FR3: Provide known vulnerable and non-vulnerable code examples.

FR4: Highlight affected source code locations and associated vulnerability data-flow paths where available.

FR5: Allow developers to initiate predefined verification tests.

FR6: Execute supported implementations within isolated simulation environments.

FR7: Visualise expected and observed database behaviour.

FR8: Distinguish confirmed violations, unsuccessful verification and execution failures.

FR9: Provide remediation guidance and comparison with corrected implementations.

FR10: Retain verification evidence and source code provenance.

FR11: Support additional vulnerability categories and programming languages as an optional future extension.

These requirements describe the complete project.

Do not attempt to implement every requirement during the preliminary prototype.

In particular, GitHub integration can be deferred until the local analysis and verification workflow is established.

## 18. Non-functional requirements

### Usability

Findings and visualisations should be understandable to developers with varying security experience.

### Security

Verification environments must not have access to live systems, sensitive information or persistent application storage.

### Reproducibility

Record relevant source code revisions, tool configurations and initial database conditions.

### Reliability

Communicate analysis and execution failures explicitly.

### Maintainability

Keep retrieval, analysis, verification and presentation as separable components.

### Transparency

Communicate verification limitations without implying comprehensive security assurance.

### Efficiency

Apply appropriate execution and resource limits.

Concrete timeout and resource-limit values can be proposed during implementation and documented as engineering decisions.

## 19. Security boundaries

This is an academic cybersecurity project involving deliberately vulnerable code.

All dynamic verification must remain confined to controlled environments.

For the prototype:

- Only execute reviewed, predefined local Python examples.
- Use synthetic records.
- Use separate disposable PostgreSQL environments.
- Do not expose simulation databases publicly.
- Do not provide access to production databases.
- Do not mount sensitive host directories into verification environments.
- Do not expose credentials or secrets.
- Restrict network access appropriately.
- Apply execution timeouts and resource limits.
- Clean up temporary resources.
- Do not accept arbitrary commands or arbitrary executable source code through the frontend.

If Docker is used, distinguish containerisation from a comprehensive security sandbox.

Do not claim that the prototype safely supports arbitrary untrusted code.

The prototype's safety model depends on restricting execution to known, reviewed implementations.

## 20. Future GitHub integration

The complete application is intended to retrieve supported Python source code from selected public GitHub repositories.

Repository revisions should be recorded to establish source code provenance and reproducibility.

However, retrieving a repository for static analysis does not mean the repository should automatically be executed.

The system must distinguish between:

- Source code that can be statically analysed.
- Source code that has a supported, reviewed verification scenario.

For now, do not attempt to build a general-purpose mechanism that automatically executes or exploits arbitrary repository findings.

Use known local examples first.

We can investigate broader repository support after the central workflow is established.

## 21. Future technical evaluation

The complete project will establish a dataset containing known vulnerable and non-vulnerable AI-generated Python implementations.

Code provenance, database operations and vulnerability labels will be documented.

Vulnerability labels should not rely exclusively on the detection tool being evaluated.

Technical evaluation will eventually consider:

- True positives.
- True negatives.
- False positives.
- False negatives.
- Precision.
- Recall.
- Verification reproduction rate.
- Negative control outcomes.
- Inconclusive results.
- Execution failures.
- Reproducibility.

The preliminary prototype is not intended to establish general detection accuracy.

Its purpose is to establish integration feasibility.

Nevertheless, design the implementation so that relevant analysis and verification results can be retained for future evaluation.

## 22. Future comparative developer study

The eventual research study will compare two conditions:

### Condition A

Conventional vulnerability findings and remediation guidance.

### Condition B

Equivalent findings and remediation guidance supplemented by interactive verification evidence.

The underlying vulnerability findings should remain equivalent between conditions.

This is important because the research aims to evaluate the additional contribution of verification and visualisation rather than differences in detection accuracy.

The study will eventually measure:

- Vulnerability recognition.
- Consequence comprehension.
- Remediation accuracy.
- Confidence.
- Perceived security awareness.
- Usability.

The study may use counterbalancing and comparable code examples to reduce presentation-order and task-difficulty effects.

The precise experimental design, sample size and statistical methods have not yet been finalised.

Do not implement participant recruitment, research questionnaires, study administration or analytics infrastructure during the preliminary prototype.

However, avoid architectural decisions that would make it unnecessarily difficult to present conventional reporting and interactive verification as separate conditions later.

## 23. Proposed repository organisation

If an existing repository structure is present, inspect and respect it before introducing changes.

For a new repository, a possible straightforward structure is:

```text
verity/
├── frontend/
├── backend/
├── examples/
│   ├── vulnerable/
│   └── corrected/
├── verification/
│   ├── database/
│   └── scenarios/
├── docs/
│   ├── semester-1-report.md
│   ├── PROJECT_CONTEXT.md
│   ├── ARCHITECTURE.md
│   ├── DEVELOPMENT_LOG.md
│   └── PROTOTYPE_RESULTS.md
├── AGENTS.md
├── README.md
├── .gitignore
└── docker-compose.yml
```

This is a proposed organisation rather than a rigid requirement.

Do not create unnecessary directories or empty abstractions purely to match this example.

## 24. Proposed implementation order

Work incrementally.

Do not attempt to generate the complete application in a single uncontrolled implementation pass.

### Phase 0: Environment inspection and planning

Inspect the existing repository and development environment.

Determine:

- Existing project files.
- Operating system and shell.
- Java availability.
- Maven or Gradle availability.
- Node.js and package manager availability.
- Python availability.
- Docker availability.
- PostgreSQL availability.
- CodeQL CLI availability.
- CodeQL query pack availability.

Identify blockers and installation requirements.

Do not assume tools are installed.

Explain the proposed implementation approach before making substantial changes.

### Phase 1: Establish CodeQL feasibility

Create or identify the two minimal reviewed Python examples.

Ensure that the examples use a database interaction that the selected CodeQL query can meaningfully analyse.

Run CodeQL manually against the vulnerable implementation.

Inspect the actual SARIF output.

Repeat the analysis against the corrected implementation.

Record actual findings.

If the expected finding is not produced, investigate the reason rather than fabricating results or immediately replacing CodeQL.

### Phase 2: Establish controlled verification feasibility

Prepare the synthetic PostgreSQL dataset.

Execute the reviewed vulnerable implementation under ordinary conditions.

Execute the predefined controlled verification scenario.

Repeat the scenario against the corrected implementation.

Record actual outputs and security outcomes.

Establish repeatable initial database conditions.

### Phase 3: Spring Boot integration

Create the minimal Spring Boot backend if it does not already exist.

Implement a dedicated CodeQL analysis service.

Implement SARIF processing.

Implement a service coordinating supported verification scenarios.

Expose minimal REST endpoints for retrieving examples, analysing examples and initiating verification.

Keep the implementation understandable and modular.

### Phase 4: React dashboard

Create the React frontend if it does not already exist.

Integrate Monaco Editor.

Display the available source code examples.

Connect the frontend to the real backend endpoints.

Display actual vulnerability findings.

Highlight relevant source code locations.

Provide a verification control.

Display expected and observed outcomes.

Support comparison between vulnerable and corrected implementations.

### Phase 5: Integration and prototype validation

Run the complete workflow.

Test both implementations.

Confirm that the displayed findings correspond to the analysed source code.

Confirm that verification results correspond to actual execution.

Test basic failure conditions.

Document the setup and execution process.

Record prototype limitations.

### Phase 6: Academic evidence collection

Retain genuine evidence suitable for the Semester 1 report, including:

- Actual CodeQL commands.
- Actual SARIF output.
- CodeQL findings.
- Source code locations.
- Verification outputs.
- Expected and observed results.
- Screenshots of the functioning dashboard.
- Relevant implementation decisions.
- Known limitations.
- Failed experiments and their explanations.

Do not invent results, screenshots, performance measurements or completed functionality.

## 25. Prototype completion criteria

The prototype can be considered functionally complete when:

- The local application can be started using documented instructions.
- The developer can select the vulnerable and corrected Python examples.
- CodeQL can analyse those examples through the implemented workflow.
- Real findings can be processed and displayed.
- The affected source code can be highlighted.
- A supported verification scenario can be initiated.
- The reviewed Python implementation executes against controlled synthetic PostgreSQL data.
- Actual observed results are presented.
- The developer can compare vulnerable and corrected behaviour.
- Failures and limitations are communicated explicitly.
- The process is sufficiently documented to reproduce the demonstration.

A visually polished but non-functional dashboard does not satisfy these criteria.

A fully functional but visually basic dashboard is acceptable at this stage.

## 26. Features that should NOT be implemented yet

Do not spend time implementing:

- Authentication and user accounts.
- Billing.
- Subscription management.
- Cloud deployment.
- Microservices.
- Kubernetes.
- Distributed job queues.
- Complex repository management.
- Arbitrary repository execution.
- Additional programming languages.
- Additional vulnerability categories.
- Custom CodeQL query engines.
- AI-generated remediation.
- LLM integrations.
- Advanced graph visualisation.
- Comprehensive analytics dashboards.
- Participant study management.
- Production scalability.
- Elaborate design systems.
- Unnecessary animations.
- Enterprise security infrastructure.

These features are outside the immediate prototype scope.

## 27. Academic background and references

The project is informed by the following research and technical resources.

Pearce et al. (2022), Asleep at the Keyboard? Assessing the Security of GitHub Copilot's Code Contributions.

https://doi.org/10.1109/SP46214.2022.9833571

Fu et al., Security Weaknesses of Copilot-Generated Code in GitHub Projects: An Empirical Study.

https://doi.org/10.1145/3716848

Schreiber and Tippe, Security Vulnerabilities in AI-Generated Code: A Large-Scale Analysis of Public GitHub Repositories.

https://doi.org/10.1007/978-981-95-3537-8_9

Perry et al. (2023), Do Users Write More Insecure Code with AI Assistants?

https://doi.org/10.1145/3576915.3623157

Sandoval et al. (2023), Lost at C: A User Study on the Security Implications of Large Language Model Code Assistants.

https://www.usenix.org/conference/usenixsecurity23/presentation/sandoval

Smith et al., Why Can't Johnny Fix Vulnerabilities: A Usability Evaluation of Static Analysis Tools for Security.

https://www.usenix.org/conference/soups2020/presentation/smith

Tahaei et al., Security Notifications in Static Analysis Tools: Developers' Attitudes, Comprehension, and Ability to Act on Them.

https://doi.org/10.1145/3411764.3445616

OWASP WebGoat:

https://owasp.org/www-project-webgoat/

OWASP SQL Injection Prevention Cheat Sheet:

https://cheatsheetseries.owasp.org/cheatsheets/SQL_Injection_Prevention_Cheat_Sheet.html

CodeQL Python SQL injection query:

https://codeql.github.com/codeql-query-help/python/py-sql-injection/

Bandit B608:

https://bandit.readthedocs.io/en/latest/plugins/b608_hardcoded_sql_expressions.html

Semgrep taint analysis:

https://semgrep.dev/docs/writing-rules/data-flow/taint-mode/

CodeQL SARIF output:

https://docs.github.com/en/code-security/codeql-cli/using-the-advanced-functionality-of-the-codeql-cli/sarif-output

Monaco Editor:

https://github.com/microsoft/monaco-editor

These references establish the project's academic motivation and technical direction.

The original academic report should remain the authoritative source for the research framing.

Do not invent academic references or claim that the educational effectiveness of Verity has already been established.

## 28. Permanent project context and continuity

This project will be developed across multiple coding sessions.

Conversation history may be lost or become unavailable.

Therefore, maintaining project context inside the repository is essential.

Create and maintain the following documents.

### AGENTS.md

This should provide concise persistent instructions for future coding agents, including:

- Project identity.
- Academic research aim.
- Established technology stack.
- Architectural boundaries.
- Current prototype scope.
- Security restrictions.
- Development principles.
- Instructions to read the project documentation before making changes.
- Instructions to update documentation after meaningful implementation work.

### docs/PROJECT_CONTEXT.md

Preserve the comprehensive project context supplied in this prompt.

Include the research questions, motivation, scope, requirements, architecture, technical rationale and evaluation objectives.

Clearly distinguish established project requirements from proposed implementation decisions.

### docs/ARCHITECTURE.md

Document the actual architecture as it develops.

Distinguish between implemented components and planned components.

Record significant technical decisions and their rationale.

### docs/DEVELOPMENT_LOG.md

Maintain a chronological record of meaningful development work.

Record:

- What was implemented.
- Why it was implemented.
- Important technical decisions.
- Problems encountered.
- How problems were addressed.
- Tests performed.
- Outstanding limitations.
- The next logical development task.

### docs/PROTOTYPE_RESULTS.md

Record genuine experimental evidence.

Include:

- Tool versions.
- Source code examples.
- Analysis configurations.
- Actual CodeQL results.
- Actual verification results.
- Expected versus observed behaviour.
- Failures.
- Limitations.
- Reproduction instructions.

### README.md

Provide practical instructions for installing dependencies, configuring the environment, starting the application and reproducing the prototype demonstration.

Do not allow these documents to become inaccurate descriptions of functionality that has not been implemented.

At the end of each meaningful coding session, update the relevant documentation so another coding agent can continue without requiring access to the original conversation.

## 29. Coding collaboration expectations

I want to develop this project incrementally and understand what is being implemented.

When working:

- Explain significant decisions clearly.
- Prefer simple solutions.
- Avoid unnecessary abstractions.
- Preserve the established research direction.
- Do not silently expand the scope.
- Do not silently change the technology stack.
- Do not hide implementation failures.
- Do not present planned functionality as completed.
- Test functionality where possible.
- Document actual results.
- Keep code readable.
- Use comments where they clarify non-obvious behaviour.
- Avoid destructive changes to existing files.
- Do not commit credentials or generated analysis databases.
- Ask before introducing major architectural changes.

If something is not technically feasible, explain the limitation and propose alternatives that preserve the research objectives.

Do not merely agree with every proposed decision. Identify genuine technical problems when they arise.

## 30. Your immediate task

We are now ready to begin the preliminary prototype.

Start by:

1. Inspecting the existing repository and development environment.
2. Reading any existing project documentation.
3. Creating or updating the persistent project context files.
4. Identifying the minimum technical components required for the prototype.
5. Establishing how CodeQL will be installed, configured and invoked.
6. Producing a concise implementation plan aligned with the phases above.
7. Beginning with the smallest real CodeQL feasibility experiment.

Do not begin by building a large frontend or generating the complete application.

Our first technical milestone is to establish that we can analyse a known vulnerable Python implementation using the actual CodeQL CLI, obtain genuine SQL injection findings in SARIF format and compare those findings with a corrected implementation.

Once that is established, we will progressively connect controlled PostgreSQL verification, Spring Boot orchestration and React visualisation.

Keep the prototype functional, high-level and deliberately limited in scope.

The purpose is to demonstrate the feasibility of Verity's central research concept, not to complete the entire dissertation project immediately.

Begin now.