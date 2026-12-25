$ErrorActionPreference = 'Stop'
$project = Split-Path -Parent $MyInvocation.MyCommand.Path
Push-Location $project
try {
    .\mvnw.cmd -DskipTests package
    if ($LASTEXITCODE -ne 0) { throw 'Maven package failed.' }
    docker compose up --build -d
    if ($LASTEXITCODE -ne 0) { throw 'Docker Compose failed to start.' }
    Write-Output 'Stack started. Open http://localhost:8080/instance'
} finally { Pop-Location }
