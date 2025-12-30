@echo off
REM College Event Management System - Batch Compilation Script
REM This script compiles and runs the application

setlocal enabledelayedexpansion

echo.
echo ╔════════════════════════════════════════════════════╗
echo ║  College Event Management System - Build Script   ║
echo ╚════════════════════════════════════════════════════╝
echo.

REM Set paths
set SOURCE_PATH=src\main\java
set MAIN_CLASS=com.collegeems.EventManagementSystem

REM Check if Java is installed
java -version >nul 2>&1
if errorlevel 1 (
    echo ✗ Error: Java is not installed or not in PATH
    echo Please install Java Development Kit (JDK) and add it to system PATH
    pause
    exit /b 1
)

echo ✓ Java found

REM Compile the project
echo.
echo Compiling Java files...
echo ─────────────────────────────────────────────────────

cd %SOURCE_PATH%
javac com/collegeems/*.java com/collegeems/model/*.java
cd ..\..\..

if errorlevel 1 (
    echo.
    echo ✗ Compilation failed!
    pause
    exit /b 1
)

echo ✓ Compilation successful!
echo.

REM Run the application
echo Running the application...
echo ─────────────────────────────────────────────────────
echo.

java -cp %SOURCE_PATH% %MAIN_CLASS%

echo.
echo ✓ Application closed
pause
