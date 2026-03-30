# Task Management & Productivity System

## Overview
A comprehensive Java-based task management application designed to help students and professionals organize their work, track deadlines, and maintain productivity. The system allows users to create, manage, and monitor tasks with priorities, deadlines, and completion tracking.

## Problem Statement
**Real-World Problem:** Students and professionals often struggle to manage multiple tasks, deadlines, and priorities effectively. Common issues include:
- Forgotten or missed deadlines
- Difficulty prioritizing work
- Lack of visibility into task status (pending vs. completed)
- No centralized location to track tasks across multiple projects/courses
- Inability to identify overdue work quickly

**Solution:** This application provides an intuitive command-line interface to manage tasks with persistence, priority levels, deadline tracking, and productivity analytics.

## Features

### Core Functionality
- **Add Tasks**: Create new tasks with title, description, priority, and deadline
- **View Tasks**: Display all tasks, pending tasks, completed tasks, or filter by various criteria
- **Update Tasks**: Modify task details including title, description, priority, and deadline
- **Complete Tasks**: Mark tasks as complete to track progress
- **Delete Tasks**: Remove tasks from the system
- **Persistent Storage**: All tasks are automatically saved to disk and loaded on startup

### Advanced Features
- **Priority Levels**: Organize tasks by LOW, MEDIUM, or HIGH priority
- **Deadline Tracking**: Set and monitor task deadlines with automatic deadline checking
- **Overdue Detection**: Automatic identification of overdue tasks with visual warnings
- **Upcoming Tasks**: View tasks due within the next 7 days for advance planning
- **Statistics Dashboard**: View productivity metrics including completion rate, overdue count, and high-priority task count
- **Data Persistence**: Serialized storage ensures data survives application restarts

## Technical Architecture

### Classes

#### **Task.java**
- Represents individual tasks with immutable ID and metadata
- Implements `Serializable` for file persistence
- Contains nested `Priority` enum (LOW, MEDIUM, HIGH)
- Key methods:
  - `isOverdue()`: Checks if deadline has passed
  - `toString()`: Formatted display with status indicators
- Properties: id, title, description, priority, deadline, completed status, created date

#### **TaskManager.java**
- Core business logic layer
- Manages task collection with full CRUD operations
- Implements persistence layer with file serialization
- Key methods:
  - `addTask()`: Create new tasks
  - `getTask()`, `getAllTasks()`: Retrieve tasks
  - `updateTask()`: Modify existing tasks
  - `completeTask()`: Mark tasks complete
  - `deleteTask()`: Remove tasks
  - `getPendingTasks()`: Filter incomplete tasks
  - `getOverdueTasks()`: Filter overdue tasks
  - `getTasksByPriority()`: Filter by priority level
  - `getTasksDueWithinDays()`: Get upcoming tasks
  - `getStatistics()`: Generate productivity metrics
  - `saveTasksToFile()`, `loadTasksFromFile()`: Persistence methods

#### **TaskManagementApp.java**
- Main user interface layer (command-line)
- Interactive menu-driven interface
- Handles user input validation and error management
- Key features:
  - Menu system with 11 options
  - Input validation for dates and priorities
  - User-friendly formatting with ASCII art
  - Confirmation prompts for destructive operations

## System Design Concepts Applied

### Object-Oriented Programming
- **Encapsulation**: Task data is private with controlled access via getters/setters
- **Abstraction**: TaskManager provides simple interface hiding complexity
- **Polymorphism**: Enum Pattern for Priority levels with custom display names

### Data Structures
- `ArrayList<Task>`: Dynamic task collection management
- `Stream API`: Functional filtering and sorting of tasks

### File I/O
- `ObjectOutputStream/ObjectInputStream`: Binary serialization for persistence
- Automatic save after modifications
- Graceful error handling with try-catch blocks

### Design Patterns
- **MVC Pattern**: Separation of Model (Task), Controller (TaskManager), View (TaskManagementApp)
- **Singleton-like behavior**: TaskManager maintains single task collection
- **Factory Pattern**: Task creation through TaskManager

## How to Use

### Compilation
```bash
cd src
javac *.java
```

### Running the Application
```bash
java TaskManagementApp
```

### Example Workflow

1. **Start the application**
   ```
   java TaskManagementApp
   ```

2. **Add a new task** (Option 1)
   - Title: "Complete Java Project"
   - Description: "Finish BYOP project for course"
   - Priority: HIGH
   - Deadline: 2026-03-31

3. **View pending tasks** (Option 3)
   - See all incomplete tasks

4. **Check overdue tasks** (Option 4)
   - Identify any tasks past their deadline

5. **View statistics** (Option 10)
   - Monitor productivity metrics

6. **Mark task complete** (Option 5)
   - Update task status when finished

## Date Format
All dates must be entered in: **YYYY-MM-DD** format
- Example: 2026-03-31

## Requirements
- Java 11 or higher (uses LocalDate, Stream API, var, enhanced for loops)

## File Structure
```
javame/
├── src/
│   ├── Task.java              # Task model class
│   ├── TaskManager.java       # Business logic and persistence
│   └── TaskManagementApp.java # Main application/UI
├── docs/
│   └── PROJECT_REPORT.md      # Project reflection document
└── README.md                   # This file
```

## Data Persistence
- Tasks are automatically saved to `tasks.dat` file in the current directory
- Data is loaded automatically when application starts
- Binary format ensures data integrity

## Potential Enhancements
- Multi-user support with authentication
- Task categories/projects
- Task dependencies and subtasks
- GUI interface with JavaFX/Swing
- Cloud synchronization
- Task notifications/reminders
- Analytics and reporting features
- Import/export to CSV/JSON formats

## Learning Outcomes
This project demonstrates mastery of:
- Object-oriented design principles
- File I/O and serialization
- Collection framework usage
- Stream API and functional programming
- User input validation and error handling
- Design patterns in practice
- Professional code documentation
- Real-world problem solving

## Author
Created as a Bring Your Own Project (BYOP) for Programming in Java Course

## License
Educational Use Only
