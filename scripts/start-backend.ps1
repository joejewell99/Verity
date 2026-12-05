$ErrorActionPreference = 'Stop'
$root = Split-Path $PSScriptRoot -Parent
$config = Join-Path $root '.env'
if (Test-Path $config) {
    foreach ($line in Get-Content $config) {
        if ($line -match '^(APP_DATABASE_PASSWORD|APP_DATABASE_URL|APP_DATABASE_USER|VERITY_PERSIST|CODEQL_PATH|CODEQL_QUERY_PACK)=(.*)$') {
            [Environment]::SetEnvironmentVariable($matches[1], $matches[2], 'Process')
        }
    }
}
$env:VERITY_ROOT = $root
if (-not $env:VERITY_PERSIST) { $env:VERITY_PERSIST = 'true' }
Push-Location (Join-Path $root 'backend')
try { & mvn.cmd spring-boot:run } finally { Pop-Location }
