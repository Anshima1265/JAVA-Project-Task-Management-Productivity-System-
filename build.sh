#!/bin/bash
# Build script for Task Management & Productivity System
# Compiles all Java source files

echo "Compiling Task Management System..."
cd src

javac Task.java TaskManager.java TaskManagementApp.java

if [ $? -eq 0 ]; then
    echo ""
    echo "============================================"
    echo "Compilation successful!"
    echo ""
    echo "To run the application, use:"
    echo "  java TaskManagementApp"
    echo "============================================"
else
    echo ""
    echo "!!!!! Compilation failed !!!!!"
    echo "Please check the errors above."
fi
