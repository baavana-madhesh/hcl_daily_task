param(
    [Parameter(Mandatory = $true)]
    [string]$ProjectPath,

    [string]$ProjectKey = "books-api-day35",

    [string]$SonarHost = "http://localhost:9000"
)

$ErrorActionPreference = "Stop"

if (-not (Test-Path $ProjectPath -PathType Container)) {
    throw "Project folder not found: $ProjectPath"
}

$pom = Join-Path $ProjectPath "pom.xml"
if (-not (Test-Path $pom)) {
    throw "No pom.xml found in $ProjectPath. Pass the root folder of the Maven Books API."
}

if (-not (Get-Command mvn -ErrorAction SilentlyContinue)) {
    throw "Maven command 'mvn' was not found. Install/configure Maven and reopen PowerShell."
}

$secureToken = Read-Host "Paste your SonarQube user token (input is hidden)" -AsSecureString
$ptr = [Runtime.InteropServices.Marshal]::SecureStringToBSTR($secureToken)
try {
    $token = [Runtime.InteropServices.Marshal]::PtrToStringBSTR($ptr)
    Push-Location $ProjectPath
    try {
        Write-Host "Running Maven tests and SonarQube analysis..."
        & mvn clean verify "org.sonarsource.scanner.maven:sonar-maven-plugin:sonar" `
            "-Dsonar.projectKey=$ProjectKey" `
            "-Dsonar.host.url=$SonarHost" `
            "-Dsonar.token=$token"
        if ($LASTEXITCODE -ne 0) {
            throw "Maven/SonarQube scan failed with exit code $LASTEXITCODE."
        }
        Write-Host "Scan submitted. Open $SonarHost and select project '$ProjectKey'."
    }
    finally {
        Pop-Location
    }
}
finally {
    if ($ptr -ne [IntPtr]::Zero) {
        [Runtime.InteropServices.Marshal]::ZeroFreeBSTR($ptr)
    }
    $token = $null
}
