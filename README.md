# Verity

Local research prototype connecting React/Monaco, Spring Boot, real CodeQL SQL injection findings and controlled PostgreSQL consequence simulations. Only two reviewed synthetic examples are supported.

## Start on Windows

Prerequisites: JDK 21+ (validated with Maven JDK 23), Maven, Node 24/npm, Python 3, Docker Desktop with a running Linux engine and Docker Compose. CodeQL CLI 2.27.6 and official Python queries 1.9.2 were used. CodeQL is already installed locally in this workspace under .tools.

For a fresh checkout, download codeql-win64.zip and its checksum from the [official release](https://github.com/github/codeql-cli-binaries/releases/tag/v2.27.6), verify SHA-256 and extract to .tools/codeql. Review [CodeQL terms](https://github.com/github/codeql-cli-binaries) for academic/source use. Configure CODEQL_PATH if installed elsewhere.

From the repository root:

```powershell
Copy-Item .env.example .env # fresh checkout only; preserve any existing .env
# Edit .env: set distinct local database passwords. Never commit it.
& ./.tools/codeql/codeql.exe pack download codeql/python-queries@1.9.2
& ./scripts/start-infrastructure.ps1
& ./scripts/start-backend.ps1
```

In another terminal:

```powershell
cd frontend
npm.cmd ci
npm.cmd run dev
```

Open **http://127.0.0.1:5173**. Select an implementation and use Analyse to inspect real CodeQL findings and paths. Open Demonstrate and select Reset Database to restore eight synthetic purchases. Select Drop Database to preview the example input, then press Enter in the focused field. The preview stays in the browser. The demonstration models transaction loss by deleting only the synthetic rows for the vulnerable example. For the corrected example the runner reads the rows and preserves them. Both views show PostgreSQL snapshots. The simulation does not establish exploitability or verify remediation.

This workspace already has a generated ignored .env with distinct passwords and built database/runner images. The backend launcher loads approved .env settings, sets VERITY_ROOT and enables PostgreSQL retention. Direct `cd backend; mvn spring-boot:run` defaults to local evidence only unless VERITY_PERSIST=true is exported. Spring does not automatically read .env. Configuration: CODEQL_PATH, CODEQL_QUERY_PACK, VERITY_ROOT, APP_DATABASE_URL, APP_DATABASE_USER, APP_DATABASE_PASSWORD, VERITY_PERSIST and PORT. Changing .env does not change the password inside an already initialised database volume.

## Historical results for the earlier record lookup fixtures

| Implementation | CodeQL findings | Ordinary Welcome lookup | Fixed security test |
| --- | --- | --- | --- |
| Vulnerable | 1 | Record 1 | 3 rows, including another owner's record; confirmed violation |
| Corrected | 0 | Record 1 | No rows; no violation observed under this test |

Zero findings or a negative test does not establish comprehensive security. See [evidence](docs/PROTOTYPE_RESULTS.md) and [architecture](docs/ARCHITECTURE.md).

## Infrastructure and troubleshooting

Application PostgreSQL publishes only 127.0.0.1:5433; simulation PostgreSQL has no published port. Runner access is limited to the simulation network. Examples are copied into the image: rebuild after edits. The backend rejects stale source hashes.

The installed Docker Desktop/BuildKit failed with `changes out of order`. Successful workaround:

```powershell
$env:DOCKER_BUILDKIT='0'
& ./scripts/start-infrastructure.ps1
```

If a restricted shell cannot read Docker configuration, use an empty local configuration for these public images:

```powershell
New-Item -ItemType Directory -Force .work/docker-config | Out-Null
$env:DOCKER_CONFIG=Join-Path (Get-Location) '.work/docker-config'
```

Start Docker Desktop if the engine pipe is missing. Backend needs permission to invoke Docker and access the CodeQL cache. Errors appear explicitly; logs are in .work/evidence. Analysis takes tens of seconds. Keep this unauthenticated development prototype local.

Stop React/Spring with Ctrl+C. `docker compose stop` stops databases while preserving application evidence. Simulation rows persist between actions until reset or the disposable database stops. Local evidence also remains under ignored .work/evidence, with source snapshots, hashes, commands and SARIF. No expiry policy exists yet.

## Checks and API

```powershell
cd backend
mvn test
cd ../frontend
npm.cmd run build
```

GET /api/health, /api/examples, /api/examples/{id}, /api/examples/{id}/source, /api/tools/codeql/status. POST /api/analysis/{id}, /api/simulations/{id}/{state|delete|reset}. GET /api/simulation/runs/{uuid}, /api/analysis/runs/{uuid}, /api/verification/runs/{uuid}. IDs are only vulnerable/corrected. Requests are synchronous with bounded subprocesses. The standalone static experiment remains available as `scripts/analyse-examples.ps1 -QueryPack 1.9.2`.

## Reviewed catalog and integration checks

The catalog links reviewed examples to CodeQL rules and demonstration scenarios. The backend selects a fixed runner command. The runner checks the fixture hash before connecting to the isolated simulation service. Initialisation, operation and snapshots share a transaction and an advisory lock. Only deletion is implemented.

Python dependencies are pinned in verification/runner/requirements.txt and installed inside the runner image; host Python packages are not required for the web demonstration. No GitHub retrieval or arbitrary executable input is supported.

After starting infrastructure and backend, run the real integration check from the root:

```powershell
powershell -NoProfile -ExecutionPolicy Bypass -File scripts/test-workflow.ps1
```

This invokes actual CodeQL and Docker/PostgreSQL, asserts both fixture outcomes, checks source hashes and retrieves retained runs. Use -BaseUrl http://127.0.0.1:8081 if testing a backend started with PORT=8081. This is separate from mvn test, which uses mocked runner failures and does not require Docker. If local PowerShell policy blocks startup scripts, invoke them with the same process-only -ExecutionPolicy Bypass option; no machine policy change is required.

## Version control

Public project repository: [joejewell99/Verity](https://github.com/joejewell99/Verity). Work on main and keep changes local unless the user explicitly requests a commit or push. Automatic commits and pushes are not authorised. Before authorised publication, review staged files and update documentation. Keep local credentials, tools, generated databases and run workspaces out of Git. Source fixtures and original evidence retain their exact bytes through .gitattributes so recorded source hashes remain reproducible.
