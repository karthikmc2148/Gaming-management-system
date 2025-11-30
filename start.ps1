# Gaming Application - Quick Start Script

Write-Host "==================================" -ForegroundColor Cyan
Write-Host "Gaming Application Setup" -ForegroundColor Cyan
Write-Host "==================================" -ForegroundColor Cyan
Write-Host ""

# Check if Java is installed
Write-Host "Checking Java installation..." -ForegroundColor Yellow
try {
    $javaVersion = java -version 2>&1 | Select-Object -First 1
    Write-Host "✓ Java is installed: $javaVersion" -ForegroundColor Green
} catch {
    Write-Host "✗ Java is not installed. Please install Java 17 or higher." -ForegroundColor Red
    exit 1
}

# Check if Maven is installed
Write-Host "Checking Maven installation..." -ForegroundColor Yellow
try {
    $mavenVersion = mvn -version 2>&1 | Select-Object -First 1
    Write-Host "✓ Maven is installed: $mavenVersion" -ForegroundColor Green
} catch {
    Write-Host "✗ Maven is not installed. Please install Maven 3.6 or higher." -ForegroundColor Red
    exit 1
}

# Check if Node.js is installed
Write-Host "Checking Node.js installation..." -ForegroundColor Yellow
try {
    $nodeVersion = node --version
    Write-Host "✓ Node.js is installed: $nodeVersion" -ForegroundColor Green
} catch {
    Write-Host "✗ Node.js is not installed. Please install Node.js 16 or higher." -ForegroundColor Red
    exit 1
}

Write-Host ""
Write-Host "==================================" -ForegroundColor Cyan
Write-Host "Starting Backend Service" -ForegroundColor Cyan
Write-Host "==================================" -ForegroundColor Cyan
Write-Host ""

# Start backend in a new window
Write-Host "Building and starting Spring Boot backend..." -ForegroundColor Yellow
$backendPath = Join-Path $PSScriptRoot "backend\game-service"

Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd '$backendPath'; Write-Host 'Building backend...' -ForegroundColor Cyan; mvn clean install; Write-Host 'Starting backend on http://localhost:8080' -ForegroundColor Green; mvn spring-boot:run"

Write-Host "✓ Backend started in new window" -ForegroundColor Green
Write-Host "  URL: http://localhost:8080" -ForegroundColor Cyan
Write-Host "  H2 Console: http://localhost:8080/h2-console" -ForegroundColor Cyan

Write-Host ""
Write-Host "Waiting 15 seconds for backend to initialize..." -ForegroundColor Yellow
Start-Sleep -Seconds 15

Write-Host ""
Write-Host "==================================" -ForegroundColor Cyan
Write-Host "Starting Frontend Service" -ForegroundColor Cyan
Write-Host "==================================" -ForegroundColor Cyan
Write-Host ""

# Start frontend in a new window
Write-Host "Installing dependencies and starting React frontend..." -ForegroundColor Yellow
$frontendPath = Join-Path $PSScriptRoot "frontend"

Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd '$frontendPath'; Write-Host 'Installing dependencies...' -ForegroundColor Cyan; npm install; Write-Host 'Starting frontend on http://localhost:3000' -ForegroundColor Green; npm run dev"

Write-Host "✓ Frontend started in new window" -ForegroundColor Green
Write-Host "  URL: http://localhost:3000" -ForegroundColor Cyan

Write-Host ""
Write-Host "==================================" -ForegroundColor Green
Write-Host "Application Started Successfully!" -ForegroundColor Green
Write-Host "==================================" -ForegroundColor Green
Write-Host ""
Write-Host "Frontend: http://localhost:3000" -ForegroundColor Cyan
Write-Host "Backend API: http://localhost:8080/api" -ForegroundColor Cyan
Write-Host "H2 Database Console: http://localhost:8080/h2-console" -ForegroundColor Cyan
Write-Host ""
Write-Host "Press any key to exit..." -ForegroundColor Yellow
$null = $Host.UI.RawUI.ReadKey("NoEcho,IncludeKeyDown")
