@echo off
REM College Event Management System - JavaFX GUI Launcher
REM For Windows

setlocal enabledelayedexpansion

echo.
echo ╔════════════════════════════════════════════════════╗
echo ║  College Event Management System - GUI Version    ║
echo ╚════════════════════════════════════════════════════╝
echo.

REM Set paths
set SOURCE_PATH=src\main\java
set MAIN_CLASS=com.collegeems.ui.MainApplication

REM Check if Java is installed
java -version >nul 2>&1
if errorlevel 1 (
    echo ✗ Error: Java is not installed or not in PATH
    echo Please install Java Development Kit (JDK) 11+
    pause
    exit /b 1
)

echo ✓ Java found

REM Compile the project
echo.
echo Compiling Java files...
echo ─────────────────────────────────────────────────────

cd %SOURCE_PATH%
javac com/collegeems/*.java com/collegeems/ui/*.java com/collegeems/model/*.java
cd ..\..\..

if errorlevel 1 (
    echo.
    echo ✗ Compilation failed!
    pause
    exit /b 1
)

echo ✓ Compilation successful!
echo.

REM Run the GUI application
echo Launching the application...
echo ─────────────────────────────────────────────────────
echo.

java -cp %SOURCE_PATH% %MAIN_CLASS%

echo.
echo ✓ Application closed
pause
