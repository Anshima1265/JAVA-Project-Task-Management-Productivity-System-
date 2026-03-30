# Compilation and Execution Guide

## Prerequisites
- Java Development Kit (JDK) 11 or higher
- Command-line terminal (CMD, PowerShell, or Bash)

## Quick Start

### On Windows
1. Navigate to the project directory:
   ```
   cd c:\Users\anshi\OneDrive\Desktop\cppsetup\javame
   ```

2. Compile the project using the build script:
   ```
   build.bat
   ```

3. Navigate to src directory and run:
   ```
   cd src
   java TaskManagementApp
   ```

### On Linux/macOS
1. Navigate to the project directory:
   ```
   cd /path/to/javame
   ```

2. Make the script executable:
   ```
   chmod +x build.sh
   ```

3. Compile the project:
   ```
   ./build.sh
   ```

4. Navigate to src directory and run:
   ```
   cd src
   java TaskManagementApp
   ```

## Manual Compilation

If the build scripts don't work, compile manually:

```bash
cd src
javac Task.java TaskManager.java TaskManagementApp.java
java TaskManagementApp
```

## Troubleshooting

### "javac: command not found"
- Java is not installed or not in PATH
- Install JDK from https://www.oracle.com/java/technologies/downloads/

### "Error: Main class not found"
- Make sure you're in the `src` directory
- Check that all .java files compiled successfully (look for .class files)

### "ClassNotFoundException: Task"
- Ensure all three .java files are compiled in the same directory
- All .class files must be in the same folder to run

## Project Structure
```
javame/
├── src/
│   ├── Task.java                # Model class (compile first)
│   ├── TaskManager.java         # Controller class
│   ├── TaskManagementApp.java   # Main/View class (run this)
│   ├── Task.class               # Compiled bytecode (auto-generated)
│   ├── TaskManager.class        # Compiled bytecode (auto-generated)
│   └── TaskManagementApp.class  # Compiled bytecode (auto-generated)
├── docs/
│   └── PROJECT_REPORT.md        # Project analysis and reflection
├── README.md                    # User guide
├── COMPILE_INSTRUCTIONS.md      # This file
├── build.bat                    # Windows build script
├── build.sh                     # Linux/macOS build script
└── tasks.dat                    # Data file (auto-created on first run)
```

## Running the Application

### Start the Application
```bash
cd src
java TaskManagementApp
```

### Using the Application
1. See main menu with 11 options
2. Enter option number (1-11) and press Enter
3. Follow prompts to manage tasks
4. Data is automatically saved to disk

## Tips
- All dates must be in format: YYYY-MM-DD (e.g., 2026-03-31)
- Tasks are saved automatically after each operation
- Data persists between application restarts
- Delete the `tasks.dat` file to reset all data

## IDE Setup

### IntelliJ IDEA
1. Open the project folder
2. Right-click src folder → Mark Directory as → Sources Root
3. Click Run or press Shift+F10

### Eclipse
1. Create new Java project
2. Copy src files into project src folder
3. Right-click project → Build Project
4. Run TaskManagementApp.java

### Visual Studio Code
1. Install Extension Pack for Java
2. Open folder in VS Code
3. Click Run button or use Terminal to compile and run

## Class Compilation Order
The classes have dependencies. Best practice compilation order:
1. Task.java (no dependencies)
2. TaskManager.java (depends on Task)
3. TaskManagementApp.java (depends on both Task and TaskManager)

Running `javac *.java` handles this automatically.
