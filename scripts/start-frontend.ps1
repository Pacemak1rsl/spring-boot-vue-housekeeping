param(
    [int]$Port = 5173
)

$scriptDir = Split-Path -Parent $MyInvocation.MyCommand.Path
$projectRoot = Split-Path -Parent $scriptDir
$webDir = Join-Path $projectRoot "alpaca-o2o-web"

if (-not (Test-Path $webDir)) {
    Write-Host "Frontend project not found: $webDir" -ForegroundColor Red
    exit 1
}

function Resolve-NpmCommand {
    $candidates = @(@(
        "C:\Program Files\nodejs\npm.cmd",
        "C:\Program Files (x86)\nodejs\npm.cmd",
        "$env:LOCALAPPDATA\Programs\nodejs\npm.cmd",
        "$env:APPDATA\nvm\npm.cmd",
        "C:\nvm4w\nodejs\npm.cmd"
    ) | Where-Object { $_ -and (Test-Path $_) })

    if ($candidates.Count -gt 0) {
        return [string]$candidates[0]
    }

    $npmOnPath = Get-Command npm.cmd -ErrorAction SilentlyContinue
    if (-not $npmOnPath) {
        $npmOnPath = Get-Command npm -ErrorAction SilentlyContinue
    }

    if ($npmOnPath) {
        return $npmOnPath.Source
    }

    return $null
}

$npmCommand = Resolve-NpmCommand
if (-not $npmCommand) {
    Write-Host "Node.js / npm not found on this computer." -ForegroundColor Red
    Write-Host ""
    Write-Host "Please install Node.js LTS first, then rerun this script." -ForegroundColor Yellow
    Write-Host "Recommended download: https://nodejs.org/" -ForegroundColor Yellow
    Write-Host ""
    Write-Host "After installation, run:" -ForegroundColor Cyan
    Write-Host "  cd `"$webDir`"" -ForegroundColor Cyan
    Write-Host "  npm install" -ForegroundColor Cyan
    Write-Host "  powershell -ExecutionPolicy Bypass -File `"$scriptDir\start-frontend.ps1`"" -ForegroundColor Cyan
    exit 1
}

Set-Location $webDir
$env:PORT = "$Port"

Write-Host "Starting frontend dev server at http://localhost:$Port ..." -ForegroundColor Cyan
& $npmCommand run dev
