$ErrorActionPreference = 'Stop'
$root = Split-Path $PSScriptRoot -Parent
if (-not (Test-Path (Join-Path $root '.env'))) {
    throw 'Create .env from .env.example and set distinct local passwords first.'
}
Push-Location $root
try {
    & docker compose build runner
    if ($LASTEXITCODE -ne 0) { throw 'Runner build failed. For the documented Docker Desktop BuildKit issue, retry with $env:DOCKER_BUILDKIT="0".' }
    & docker compose up -d app-db simulation-db
    if ($LASTEXITCODE -ne 0) { throw 'Database startup failed' }
} finally { Pop-Location }
