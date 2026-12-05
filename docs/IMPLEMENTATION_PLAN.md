# Incremental implementation plan

1. **Phase 0:** inspect environment, preserve context, install local CodeQL CLI with official checksum, resolve and record Python query-pack version. Do not alter global PATH or Java configuration.
2. **Phase 1 (current):** statically analyse both local examples with py/sql-injection; retain commands, versions, hashes, raw SARIF and logs. Expected vulnerable finding and corrected absence are hypotheses. Investigate any unexpected result before integrating further.
3. **Phase 2:** establish Docker daemon access, build a limited Python environment, initialise disposable PostgreSQL synthetic rows, run ordinary and predefined adversarial requests against the exact examples, collect returned rows and outcomes. Repeat from clean state.
4. **Phase 3:** choose compatible Java/Spring Boot versions, implement allowlisted analysis and verification endpoints and robust optional-field SARIF parsing. Preserve source provenance and distinguish static findings from confirmed violations.
5. **Phase 4:** add Vite/React/TypeScript and Monaco; display real backend evidence and allow corrected comparison. No elaborate styling or graph engine.
6. **Phases 5–6:** validate end-to-end workflow, failure paths and reproducibility; retain real evidence and screenshots. Then revisit GitHub integration separately.

Minimum components: two reviewed examples, CodeQL CLI plus Python queries, evidence files; next PostgreSQL and a Python runner; then Spring Boot and React. Do not advance through blocked feasibility phases using simulated results.

## Full-stack milestone update — 5 December 2026

The implementation request in FULL_STACK_BRIEF.md authorised progressing through all application stages. The local workflow is now implemented and exercised through Chrome with genuine CodeQL and PostgreSQL results. Read ARCHITECTURE.md and PROTOTYPE_RESULTS.md for actual behaviour. Remaining work is focused failure testing and academic demonstration preparation; broader GitHub integration remains deferred.
