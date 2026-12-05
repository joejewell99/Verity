param([string]$BaseUrl = 'http://127.0.0.1:8080')
$ErrorActionPreference = 'Stop'
# Real integration test: requires the launched backend, CodeQL and rebuilt Docker infrastructure.
$examples = Invoke-RestMethod "$BaseUrl/api/examples"
foreach ($id in @('vulnerable', 'corrected')) {
    $example = $examples | Where-Object id -eq $id
    if (-not $example) { throw "Missing reviewed fixture: $id" }
    $headers = @{ 'X-Source-Hash' = $example.sourceHash }
    $analysis = Invoke-RestMethod "$BaseUrl/api/analysis/$id" -Method Post -Headers $headers -TimeoutSec 360
    $verification = Invoke-RestMethod "$BaseUrl/api/verification/$id" -Method Post -Headers $headers -TimeoutSec 90
    $count = if ($id -eq 'vulnerable') { 1 } else { 0 }
    $outcome = if ($id -eq 'vulnerable') { 'CONFIRMED_VIOLATION' } else { 'NO_VIOLATION_OBSERVED' }
    if ($analysis.status -ne 'COMPLETED' -or @($analysis.findings).Count -ne $count) { throw "Unexpected real analysis: $($analysis | ConvertTo-Json -Depth 15)" }
    if ($verification.status -ne 'COMPLETED' -or $verification.outcome -ne $outcome) { throw "Unexpected real verification: $($verification | ConvertTo-Json -Depth 15)" }
    if ($analysis.sourceHash -ne $example.sourceHash -or $verification.sourceHash -ne $example.sourceHash) { throw 'Source revision mismatch' }
    foreach ($kind in @('analysis','verification')) {
        $run = if ($kind -eq 'analysis') { $analysis } else { $verification }
        $retained = Invoke-RestMethod "$BaseUrl/api/$kind/runs/$($run.runId)"
        if ($retained.sourceHash -ne $example.sourceHash) { throw 'Retained evidence hash mismatch' }
    }
    [pscustomobject]@{ Example=$id; Findings=@($analysis.findings).Count; Outcome=$verification.outcome; AnalysisRun=$analysis.runId; VerificationRun=$verification.runId; Persistence=$verification.persistenceStatus }
}
