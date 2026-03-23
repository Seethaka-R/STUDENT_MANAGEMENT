@echo off
echo ========================================
echo   Student Management System
echo ========================================
echo.
echo Compiling project...
mvn clean compile
if %errorlevel% neq 0 (
    echo.
    echo ❌ Compilation failed!
    pause
    exit /b 1
)

echo.
echo ✅ Compilation successful!
echo.
echo Starting application...
echo.
mvn exec:java -Dexec.mainClass="com.studentmgmt.Main"
echo.
echo Application finished.
pause