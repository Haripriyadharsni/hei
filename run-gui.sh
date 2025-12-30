#!/bin/bash
# College Event Management System - JavaFX GUI Launcher
# For Linux/Mac

echo ""
echo "╔════════════════════════════════════════════════════╗"
echo "║  College Event Management System - GUI Version    ║"
echo "╚════════════════════════════════════════════════════╝"
echo ""

# Set paths
SOURCE_PATH="src/main/java"
MAIN_CLASS="com.collegeems.ui.MainApplication"

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "✗ Error: Java is not installed or not in PATH"
    echo "Please install Java Development Kit (JDK) 11+"
    exit 1
fi

echo "✓ Java found"
echo ""

# Compile the project
echo "Compiling Java files..."
echo "─────────────────────────────────────────────────────"
echo ""

cd "$SOURCE_PATH"
javac com/collegeems/*.java com/collegeems/ui/*.java com/collegeems/model/*.java 2>&1
COMPILE_STATUS=$?
cd ../../..

if [ $COMPILE_STATUS -ne 0 ]; then
    echo ""
    echo "✗ Compilation failed!"
    exit 1
fi

echo "✓ Compilation successful!"
echo ""

# Run the GUI application
echo "Launching the application..."
echo "─────────────────────────────────────────────────────"
echo ""

java -cp "$SOURCE_PATH" "$MAIN_CLASS"

echo ""
echo "✓ Application closed"
