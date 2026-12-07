# Verity

Read docs/PROJECT_CONTEXT.md, docs/ARCHITECTURE.md, docs/DEVELOPMENT_LOG.md and docs/PROTOTYPE_RESULTS.md before changes.

This undergraduate research project investigates whether interactive SQL injection verification improves developers' recognition, understanding and remediation of vulnerable AI-generated Python code. Preserve the supplied research questions and scope.

Stack: React with Monaco, Java/Spring Boot, CodeQL CLI with the existing py/sql-injection query, Python and PostgreSQL. Build incrementally; first establish real CLI/SARIF feasibility, then disposable PostgreSQL verification, backend orchestration and frontend presentation. Discuss substantial architectural changes first.

The later implementation request is docs/FULL_STACK_BRIEF.md. The full-stack prototype now has React/TypeScript/Vite, a Java 21-target Spring Boot backend, Psycopg 3 examples, separate Docker PostgreSQL services and a restricted runner. Read current results before assuming old blockers persist. Start through scripts/start-backend.ps1 and scripts/start-infrastructure.ps1. Rebuild the runner after source edits; preserve source-hash linkage and original evidence.

Only analyse known local examples for this prototype. Execute only reviewed predefined implementations against disposable synthetic PostgreSQL databases, isolated from persistent storage and live systems. Never accept arbitrary executable code or shell commands. No credentials, generated CodeQL databases or tool installations in version control.

Static findings are potential weaknesses. Dynamic outcomes distinguish confirmed violations, no violation observed under the specified test, inconclusive, execution failure and unsupported scenarios. A negative test does not establish security. Keep analysed and executed source identical and record provenance.

Prefer straightforward modular code, minimal dependencies and explicit failures. No LLM integration, authentication, cloud deployment, arbitrary repository execution or participant-study infrastructure. Update relevant documentation after meaningful work; record genuine results and failures, never planned features as implemented.

## Version control

The GitHub repository is public: https://github.com/joejewell99/Verity. Use main and origin; preserve existing history and remote work. Do not create commits or push automatically. The user revoked the previous ongoing commit/push authorisation on 7 December 2026. Keep work local unless the user explicitly requests a commit or push. Before any authorised publication, review changes, run relevant tests/builds and check staged files for credentials and generated artefacts. Never force-push, rewrite shared history or delete remote branches without explicit permission. Report failures or authentication blockers honestly. Keep .env, tools, generated CodeQL databases, local workspaces and database storage ignored. Retain only reviewed experimental evidence; never publish credentials.
