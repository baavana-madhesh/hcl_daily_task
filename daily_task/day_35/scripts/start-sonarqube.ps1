param(
    [Parameter(Mandatory = $true)]
    [string]$SonarHome
)

$ErrorActionPreference = "Stop"
$startScript = Join-Path $SonarHome "bin\windows-x86-64\StartSonar.bat"

if (-not (Test-Path $startScript)) {
    throw "Could not find $startScript. Extract the SonarQube Windows ZIP and pass its root folder."
}

Write-Host "Starting SonarQube from: $SonarHome"
Write-Host "Keep this PowerShell window open while SonarQube is running."
Write-Host "When startup completes, open http://localhost:9000"
& $startScript
