$project = Split-Path -Parent $MyInvocation.MyCommand.Path
Push-Location $project
try { docker compose down } finally { Pop-Location }
