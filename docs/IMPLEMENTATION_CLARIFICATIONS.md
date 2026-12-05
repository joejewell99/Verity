# ADDITIONAL IMPLEMENTATION CLARIFICATIONS

## Build the foundation of the eventual application

Although we are developing a preliminary prototype, this should be the first working version of Verity rather than a disposable demonstration.

The initial implementation should be sufficiently modular that we can progressively extend it throughout the remainder of the academic project.

Do not hardcode the two example implementations throughout the frontend and backend.

Instead, treat them as the first entries in a collection of supported source code examples.

The eventual introduction of GitHub repository retrieval should not require rewriting the CodeQL integration, findings processing or visualisation components.

Keep source retrieval, vulnerability analysis, verification and presentation logically separate without introducing unnecessary architectural complexity.

## Source code lifecycle

The initial source code provider will retrieve predefined local Python examples.

Eventually, another source code provider will retrieve supported Python source code from selected public GitHub repositories.

Both should conceptually provide source code and associated metadata to the same analysis workflow.

Record source code provenance and a source hash where appropriate.

Ensure that the source code displayed to the developer, analysed by CodeQL and executed during controlled verification corresponds to the same implementation revision.

Do not silently analyse one implementation and verify another.

## Verification scenario association

CodeQL identifies potential vulnerabilities. It does not automatically generate verification scenarios.

For the prototype, introduce a straightforward mechanism for associating supported examples and relevant vulnerability findings with predefined verification scenarios.

A simple configuration, mapping or registry is sufficient.

Each scenario should define:

- Supported implementation.
- Relevant vulnerability category.
- Initial synthetic database conditions.
- Intended application behaviour.
- Expected security property.
- Predefined test conditions.
- Expected permitted records.
- Verification procedure.
- Method of evaluating observed results.

Do not build an automated exploit-generation engine.

If a CodeQL finding does not have an associated supported verification scenario, communicate that verification is unavailable.

Corrected implementations should remain eligible for the predefined comparison scenario even when CodeQL reports no findings.

## Visualisation is a core research feature

Verity is not simply a static analysis dashboard with an additional execution button.

The primary educational objective is to communicate the relationship between insecure source code and its practical security consequences.

The interface should progressively communicate:

1. Where untrusted input enters the implementation.
2. How that input propagates through the code.
3. Where it reaches a database operation.
4. What the intended database behaviour is.
5. What actually happens during controlled verification.
6. Which returned records violate the expected security property.
7. How the corrected implementation changes the observed behaviour.

Use actual CodeQL data-flow information where available.

For the prototype, highlighted source code, clickable data-flow locations, simple explanations and side-by-side expected versus observed result tables are sufficient.

Do not build elaborate animations or complex graph visualisations yet.

However, do not reduce the visualisation component to a generic list of vulnerability findings.

The eventual academic contribution depends on making the consequences of vulnerable code understandable.

## Database separation and verification lifecycle

Maintain a strict distinction between persistent application storage and controlled simulation databases.

The application database may retain analysis and verification metadata.

The simulation database must contain only synthetic records and must not contain persistent application information.

Each verification run should initialise or restore known database conditions.

Use equivalent initial conditions when comparing vulnerable and corrected implementations.

Record actual execution results and compare them against independently defined security expectations.

Do not determine verification success solely from whether a process executed successfully.

Apply appropriate execution timeouts, restricted permissions and resource limits.

Prevent concurrent verification runs from interfering with one another. Serial execution is acceptable for the initial prototype.

Ensure temporary verification resources are cleaned up after execution, including when execution fails.

## Evidence and reproducibility

The application should retain sufficient evidence to reproduce meaningful experiments.

Where appropriate, record:

- Example identifier.
- Source code hash.
- CodeQL version.
- Query identifier and query pack version.
- Analysis timestamp.
- Analysis configuration.
- Original SARIF output.
- Verification scenario identifier.
- Initial database conditions.
- Expected results.
- Actual results.
- Verification outcome.
- Relevant execution failures.

For the prototype, a combination of simple PostgreSQL persistence and local evidence files is acceptable.

Do not introduce an elaborate evidence management platform.

Never fabricate experimental results.

## Testing requirements

Include meaningful automated tests alongside implementation.

Prioritise tests for:

- Retrieval of supported examples.
- Rejection of unsupported example identifiers.
- SARIF parsing.
- Missing optional SARIF fields.
- Source location processing.
- Data-flow extraction.
- Verification outcome classification.
- Expected versus observed record comparison.
- CodeQL execution failures.
- Verification execution failures.
- Backend API behaviour.

Use actual integration tests for CodeQL and PostgreSQL where the development environment permits.

Clearly distinguish mocked unit tests from real integration tests.

Run the frontend and backend builds and report actual results.

## Local development experience

Provide a straightforward documented procedure for starting the application.

The README should explain:

- Required Java version.
- Required Node.js version.
- Python dependencies.
- Docker requirements.
- CodeQL installation and configuration.
- Query pack configuration.
- Environment variables.
- Starting PostgreSQL infrastructure.
- Starting Spring Boot.
- Starting React.
- Running the prototype demonstration.
- Running automated tests.
- Common dependency or configuration failures.

Use configuration rather than hardcoded machine-specific paths.

Provide an environment configuration example without committing secrets.

Where useful, provide simple startup scripts, but do not introduce unnecessary development tooling.

## Implementation priorities

Prioritise functionality in this order:

1. Establish the full-stack application foundation.
2. Establish communication between React and Spring Boot.
3. Display actual supported Python source code in Monaco Editor.
4. Establish genuine CodeQL analysis.
5. Parse and visualise genuine vulnerability findings.
6. Establish controlled PostgreSQL verification.
7. Display actual verification consequences.
8. Support vulnerable and corrected implementation comparison.
9. Test and document the complete workflow.

Do not spend excessive time polishing the interface before the underlying mechanisms work.

Do not stop at scaffolding if further implementation is possible.

If CodeQL or Docker cannot run in the current environment, implement the independent components, report the blocker explicitly and provide the exact steps required to continue.

## Final instruction

Use the original Semester 1 report as the authoritative source for the academic project direction.

Use the implementation brief as the specification for the preliminary prototype.

Make sensible routine engineering decisions independently, but do not change the established technology stack, research objectives or security boundaries.

Keep the implementation high-level, functional, readable and suitable for an undergraduate research project.

Begin writing the actual application now.