# Student Management System Runner
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "   Student Management System" -ForegroundColor Yellow
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

Write-Host "Compiling project..." -ForegroundColor Green
mvn clean compile
if ($LASTEXITCODE -ne 0) {
    Write-Host ""
    Write-Host "❌ Compilation failed!" -ForegroundColor Red
    Read-Host "Press Enter to exit"
    exit 1
}

Write-Host ""
Write-Host "✅ Compilation successful!" -ForegroundColor Green
Write-Host ""
Write-Host "Starting application..." -ForegroundColor Green
Write-Host ""

mvn exec:java -Dexec.mainClass="com.studentmgmt.Main"

Write-Host ""
Write-Host "Application finished." -ForegroundColor Yellow
Read-Host "Press Enter to exit"