param(
    [string]$DbHost = "localhost",
    [int]$DbPort = 3306,
    [string]$DbName = "xiaoyangtuo_o2o",
    [string]$DbUser = "root",
    [string]$DbPassword = "123456",
    [string]$RedisHost = "localhost",
    [int]$RedisPort = 6379,
    [int]$ServerPort = 8080,
    [switch]$SkipBuild,
    [switch]$SkipRedisStart
)

$scriptDir = Split-Path -Parent $MyInvocation.MyCommand.Path
$projectRoot = Split-Path -Parent $scriptDir
$serverDir = Join-Path $projectRoot "xiaoyangtuo-o2o-user-server"
$localMaven = Join-Path $projectRoot "apache-maven-3.9.9\bin\mvn.cmd"
$localRedisServer = Join-Path $projectRoot "redis\install\Redis-8.6.2-Windows-x64-msys2-with-Service\redis-server.exe"
$localRedisDir = Split-Path $localRedisServer -Parent
$localJdkRoot = Join-Path $projectRoot ".tools\jdk17_extracted"

if (-not (Test-Path $serverDir)) {
    Write-Host "User backend project not found: $serverDir" -ForegroundColor Red
    exit 1
}

$javaHome = $null
$localJdk = Get-ChildItem $localJdkRoot -Directory -ErrorAction SilentlyContinue | Select-Object -First 1
if ($localJdk) {
    $javaHome = $localJdk.FullName
} elseif ($env:JAVA_HOME -and (Test-Path (Join-Path $env:JAVA_HOME "bin\java.exe"))) {
    $javaHome = $env:JAVA_HOME
}

if (-not $javaHome) {
    $javaOnPath = Get-Command java.exe -ErrorAction SilentlyContinue
    if (-not $javaOnPath) {
        $javaOnPath = Get-Command java -ErrorAction SilentlyContinue
    }
    if ($javaOnPath) {
        $javaHome = Split-Path (Split-Path $javaOnPath.Source -Parent) -Parent
    }
}

if (-not $javaHome) {
    Write-Host "Java not found. Please install JDK 17 or place a local JDK under .tools\\jdk17_extracted." -ForegroundColor Red
    exit 1
}

$javaCommand = Join-Path $javaHome "bin\java.exe"
if (-not (Test-Path $javaCommand)) {
    $javaCommand = Join-Path $javaHome "bin\java"
}

$mavenCommand = $null
if (Test-Path $localMaven) {
    $mavenCommand = $localMaven
} else {
    $mavenOnPath = Get-Command mvn.cmd -ErrorAction SilentlyContinue
    if (-not $mavenOnPath) {
        $mavenOnPath = Get-Command mvn -ErrorAction SilentlyContinue
    }
    if ($mavenOnPath) {
        $mavenCommand = $mavenOnPath.Source
    }
}

if (-not $mavenCommand) {
    Write-Host "Maven not found. Expected local Maven at $localMaven or mvn on PATH." -ForegroundColor Red
    exit 1
}

$env:JAVA_HOME = $javaHome
$env:Path = "$javaHome\bin;$env:Path"

if (-not $SkipRedisStart) {
    $redisRunning = $false
    try {
        $redisTest = Test-NetConnection -ComputerName $RedisHost -Port $RedisPort -WarningAction SilentlyContinue
        $redisRunning = [bool]$redisTest.TcpTestSucceeded
    } catch {
        $redisRunning = $false
    }

    if (-not $redisRunning -and (Test-Path $localRedisServer)) {
        Write-Host "Starting local Redis server..." -ForegroundColor Cyan
        Start-Process -FilePath $localRedisServer -ArgumentList "redis.conf" -WorkingDirectory $localRedisDir -WindowStyle Hidden | Out-Null
        Start-Sleep -Seconds 3
        try {
            $redisTest = Test-NetConnection -ComputerName $RedisHost -Port $RedisPort -WarningAction SilentlyContinue
            $redisRunning = [bool]$redisTest.TcpTestSucceeded
        } catch {
            $redisRunning = $false
        }
    }

    if ($redisRunning) {
        Write-Host "Redis connected on ${RedisHost}:${RedisPort}" -ForegroundColor Green
    } else {
        Write-Host "Redis not available, caching and SMS features will not work." -ForegroundColor Yellow
    }
}

& (Join-Path $scriptDir "init-user-db.ps1") -DbHost $DbHost -DbPort $DbPort -DbName $DbName -DbUser $DbUser -DbPassword $DbPassword
if ($LASTEXITCODE -ne 0) {
    exit $LASTEXITCODE
}

if (-not $SkipBuild) {
    Write-Host "Packaging user backend..." -ForegroundColor Cyan
    Set-Location $serverDir
    & $mavenCommand -q -DskipTests package
    if ($LASTEXITCODE -ne 0) {
        Write-Host "Build failed. Please fix the compilation errors above." -ForegroundColor Red
        exit $LASTEXITCODE
    }
}

$jarPath = Join-Path $serverDir "target\xiaoyangtuo-o2o-user-server-1.0.0.jar"
if (-not (Test-Path $jarPath)) {
    Write-Host "Backend jar not found: $jarPath" -ForegroundColor Red
    exit 1
}

Write-Host "Starting user backend at http://localhost:$ServerPort ..." -ForegroundColor Green
Set-Location $projectRoot
if ([string]::IsNullOrWhiteSpace($DbPassword)) {
    $env:DB_PASSWORD = ""
} else {
    $env:DB_PASSWORD = $DbPassword
}
$env:DB_HOST = $DbHost
$env:DB_PORT = "$DbPort"
$env:DB_NAME = $DbName
$env:DB_USERNAME = $DbUser
$env:REDIS_HOST = $RedisHost
$env:REDIS_PORT = "$RedisPort"
$env:SERVER_PORT = "$ServerPort"
$env:SPRING_SQL_INIT_MODE = "never"
& $javaCommand `
    -jar $jarPath
