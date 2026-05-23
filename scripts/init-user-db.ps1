param(
    [string]$DbHost = "localhost",
    [int]$DbPort = 3306,
    [string]$DbName = "xiaoyangtuo_o2o",
    [string]$DbUser = "root",
    [string]$DbPassword = "123456"
)

$scriptDir = Split-Path -Parent $MyInvocation.MyCommand.Path
$projectRoot = Split-Path -Parent $scriptDir

$mysqlCandidates = @(
    "C:\Users\Public\mysql\mysql-8.0.45-winx64\bin\mysql.exe",
    "C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql.exe"
)

$mysqlCommand = $mysqlCandidates | Where-Object { Test-Path $_ } | Select-Object -First 1
if (-not $mysqlCommand) {
    $mysqlOnPath = Get-Command mysql.exe -ErrorAction SilentlyContinue
    if (-not $mysqlOnPath) {
        $mysqlOnPath = Get-Command mysql -ErrorAction SilentlyContinue
    }
    if ($mysqlOnPath) {
        $mysqlCommand = $mysqlOnPath.Source
    }
}

if (-not $mysqlCommand) {
    Write-Host "mysql.exe not found. Please install MySQL or add mysql to PATH." -ForegroundColor Red
    exit 1
}

if ([string]::IsNullOrWhiteSpace($DbPassword)) {
    Write-Host "Creating database with empty password." -ForegroundColor Yellow
}

$sql = "CREATE DATABASE IF NOT EXISTS $DbName DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;"

Write-Host "Ensuring MySQL database exists: $DbName" -ForegroundColor Cyan

if ([string]::IsNullOrEmpty($DbPassword)) {
    $sql | & $mysqlCommand --host=$DbHost --port=$DbPort --user=$DbUser
} else {
    $sql | & $mysqlCommand --host=$DbHost --port=$DbPort --user=$DbUser --password=$DbPassword
}

if ($LASTEXITCODE -eq 0) {
    Write-Host "Database ready: $DbName" -ForegroundColor Green
} else {
    Write-Host "Database initialization failed. Please check MySQL host, port, account and password." -ForegroundColor Red
    exit $LASTEXITCODE
}
