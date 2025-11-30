# Stop all running instances

Write-Host "Stopping Gaming Application..." -ForegroundColor Yellow
Write-Host ""

# Stop processes running on port 8080 (Backend)
Write-Host "Stopping backend service (port 8080)..." -ForegroundColor Cyan
$backend = Get-NetTCPConnection -LocalPort 8080 -ErrorAction SilentlyContinue
if ($backend) {
    $backendProcess = Get-Process -Id $backend.OwningProcess -ErrorAction SilentlyContinue
    if ($backendProcess) {
        Stop-Process -Id $backendProcess.Id -Force
        Write-Host "✓ Backend stopped" -ForegroundColor Green
    }
} else {
    Write-Host "No backend service running" -ForegroundColor Gray
}

# Stop processes running on port 3000 (Frontend)
Write-Host "Stopping frontend service (port 3000)..." -ForegroundColor Cyan
$frontend = Get-NetTCPConnection -LocalPort 3000 -ErrorAction SilentlyContinue
if ($frontend) {
    $frontendProcess = Get-Process -Id $frontend.OwningProcess -ErrorAction SilentlyContinue
    if ($frontendProcess) {
        Stop-Process -Id $frontendProcess.Id -Force
        Write-Host "✓ Frontend stopped" -ForegroundColor Green
    }
} else {
    Write-Host "No frontend service running" -ForegroundColor Gray
}

Write-Host ""
Write-Host "Application stopped successfully!" -ForegroundColor Green
