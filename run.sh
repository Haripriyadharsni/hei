#!/bin/bash
# College Event Management System - Build Script
# This script compiles and runs the application

echo ""
echo "╔════════════════════════════════════════════════════╗"
echo "║  College Event Management System - Build Script   ║"
echo "╚════════════════════════════════════════════════════╝"
echo ""

# Set paths
SOURCE_PATH="src/main/java"
MAIN_CLASS="com.collegeems.EventManagementSystem"

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "✗ Error: Java is not installed or not in PATH"
    echo "Please install Java Development Kit (JDK)"
    exit 1
fi

echo "✓ Java found"
echo ""

# Compile the project
echo "Compiling Java files..."
echo "─────────────────────────────────────────────────────"
echo ""

cd "$SOURCE_PATH"
javac com/collegeems/*.java com/collegeems/model/*.java
COMPILE_STATUS=$?
cd ../../..

if [ $COMPILE_STATUS -ne 0 ]; then
    echo ""
    echo "✗ Compilation failed!"
    exit 1
fi

echo "✓ Compilation successful!"
echo ""

# Run the application
echo "Running the application..."
echo "─────────────────────────────────────────────────────"
echo ""

java -cp "$SOURCE_PATH" "$MAIN_CLASS"

echo ""
echo "✓ Application closed"
