param(
    [string]$CodeQL = "$PSScriptRoot/../.tools/codeql/codeql.exe",
    [Parameter(Mandatory = $true)][string]$QueryPack
)
$ErrorActionPreference = 'Stop'
$root = Split-Path $PSScriptRoot -Parent
$run = Join-Path $root ('.work/analysis-' + (Get-Date -Format 'yyyyMMdd-HHmmss'))
New-Item -ItemType Directory -Path $run | Out-Null
$evidence = Join-Path $root ('docs/evidence/' + (Split-Path $run -Leaf))
New-Item -ItemType Directory -Path $evidence -Force | Out-Null

function Invoke-CodeQL([string[]]$Arguments, [string]$Log) {
    ('codeql ' + ($Arguments -join ' ')) | Add-Content "$evidence/commands.txt"
    # Windows PowerShell treats native stderr progress as errors under Stop.
    $previousPreference = $ErrorActionPreference
    try {
        $ErrorActionPreference = 'Continue'
        & $CodeQL @Arguments 2>&1 | ForEach-Object { "$_" } | Tee-Object -FilePath $Log
        $exitCode = $LASTEXITCODE
    } finally { $ErrorActionPreference = $previousPreference }
    if ($exitCode -ne 0) { throw "CodeQL failed ($exitCode); see $Log" }
}

Invoke-CodeQL -Arguments @('version', '--format=json') -Log "$evidence/version.json"
foreach ($example in @('vulnerable', 'corrected')) {
    $source = Join-Path $root "examples/$example"
    $database = Join-Path $run $example
    Get-FileHash "$source/app.py" -Algorithm SHA256 | Select-Object Hash, Path |
        ConvertTo-Json | Set-Content "$evidence/$example-source.json"
    Copy-Item "$source/app.py" "$evidence/$example-app.py"
    Invoke-CodeQL -Arguments @('database', 'create', $database, '--language=python', "--source-root=$source", '--build-mode=none') -Log "$evidence/$example-create.log"
    Invoke-CodeQL -Arguments @('database', 'analyze', $database, "codeql/python-queries@${QueryPack}:Security/CWE-089/SqlInjection.ql", '--format=sarifv2.1.0', "--output=$evidence/$example.sarif", '--threads=2', '--ram=2048') -Log "$evidence/$example-analyze.log"
}
Write-Output "Evidence: $evidence"
