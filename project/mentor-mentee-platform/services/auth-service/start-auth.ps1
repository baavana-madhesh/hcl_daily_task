
# Ask for MySQL password
$secureDb = Read-Host "Enter MySQL password" -AsSecureString
$ptrDb = [Runtime.InteropServices.Marshal]::SecureStringToBSTR($secureDb)
try {
    $env:DB_PASSWORD = [Runtime.InteropServices.Marshal]::PtrToStringBSTR($ptrDb)
}
finally {
    [Runtime.InteropServices.Marshal]::ZeroFreeBSTR($ptrDb)
}

# JWT secret: generate only if not already set
if (-not $env:JWT_SECRET) {
    Write-Host "JWT_SECRET is not set. Set your existing secret before running this script."
    exit 1
}

# Admin details
$env:ADMIN_NAME = "Platform Admin"
$env:ADMIN_EMAIL = "admin@example.com"

$secureAdmin = Read-Host "Enter ADMIN password" -AsSecureString
$ptrAdmin = [Runtime.InteropServices.Marshal]::SecureStringToBSTR($secureAdmin)
try {
    $env:ADMIN_PASSWORD = [Runtime.InteropServices.Marshal]::PtrToStringBSTR($ptrAdmin)
}
finally {
    [Runtime.InteropServices.Marshal]::ZeroFreeBSTR($ptrAdmin)
}

Write-Host "Environment variables configured successfully!"

# Start Spring Boot
.\mvnw.cmd spring-boot:run
