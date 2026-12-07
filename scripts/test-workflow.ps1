param([string]$BaseUrl = 'http://127.0.0.1:8080')
$ErrorActionPreference = 'Stop'
function Invoke-Demo($id, $action) {
    $r = Invoke-RestMethod "$BaseUrl/api/simulations/$id/$action" -Method Post
    if ($r.status -ne 'COMPLETED') { throw $r.errorMessage }
    return $r
}
$seed = (Invoke-Demo vulnerable reset).after
if ($seed.Count -ne 8) { throw 'Unexpected seed count' }
$protected = Invoke-Demo corrected delete
if ($protected.outcome -ne 'EXPECTED_PROTECTION' -or $protected.deletedCount -ne 0 -or (ConvertTo-Json $protected.after) -ne (ConvertTo-Json $seed)) { throw 'Protection simulation failed' }
$loss = Invoke-Demo vulnerable delete
if ($loss.deletedCount -ne 8 -or $loss.after.Count -ne 0 -or (ConvertTo-Json $loss.before) -ne (ConvertTo-Json $seed)) { throw 'Deletion snapshots differ' }
if ((Invoke-Demo vulnerable delete).deletedCount -ne 0) { throw 'Repeat count differs' }
if ((ConvertTo-Json (Invoke-Demo corrected reset).after) -ne (ConvertTo-Json $seed)) { throw 'Reset differs' }
foreach ($example in (Invoke-RestMethod "$BaseUrl/api/examples")) {
    $result = Invoke-RestMethod "$BaseUrl/api/analysis/$($example.id)" -Method Post -Headers @{'X-Source-Hash'=$example.sourceHash} -TimeoutSec 360
    $expected = if ($example.id -eq 'vulnerable') {1} else {0}
    if ($result.status -ne 'COMPLETED' -or $result.findings.Count -ne $expected) { throw "Unexpected CodeQL result for $($example.id): $($result.errorMessage)" }
    Write-Output "$($example.id) findings: $expected"
}
