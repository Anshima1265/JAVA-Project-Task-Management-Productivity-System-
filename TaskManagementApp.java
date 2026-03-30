import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

/**
 * Main application class for the Task Management and Productivity System.
 * This is an interactive command-line application that allows users to manage their tasks.
 * 
 * Features:
 * - Add, view, update, and delete tasks
 * - Set task priorities and deadlines
 * - Track task completion status
 * - View overdue tasks
 * - Get productivity statistics
 * - Persist data to disk
 */
public class TaskManagementApp {
    private TaskManager taskManager;
    private Scanner scanner;
    private DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    
    /**
     * Constructor initializing the application
     */
    public TaskManagementApp() {
        this.taskManager = new TaskManager();
        this.scanner = new Scanner(System.in);
    }
    
    /**
     * Main method to run the application
     */
    public static void main(String[] args) {
        TaskManagementApp app = new TaskManagementApp();
        app.run();
    }
    
    /**
     * Main application loop
     */
    public void run() {
        System.out.println("╔════════════════════════════════════════════════╗");
        System.out.println("║   Task Management & Productivity System v1.0   ║");
        System.out.println("╚════════════════════════════════════════════════╝");
        
        boolean running = true;
        while (running) {
            displayMenu();
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1" -> addNewTask();
                case "2" -> viewAllTasks();
                case "3" -> viewPendingTasks();
                case "4" -> viewOverdueTasks();
                case "5" -> markTaskComplete();
                case "6" -> updateTask();
                case "7" -> deleteTask();
                case "8" -> viewUpcomingTasks();
                case "9" -> viewHighPriorityTasks();
                case "10" -> displayStatistics();
                case "11" -> {
                    System.out.println("Thank you for using Task Management System. Goodbye!");
                    running = false;
                }
                default -> System.out.println("❌ Invalid option. Please try again.");
            }
        }
        
        scanner.close();
    }
    
    /**
     * Displays the main menu options
     */
    private void displayMenu() {
        System.out.println("\n┌─ MAIN MENU ─────────────────────────────────┐");
        System.out.println("│ 1. Add New Task                              │");
        System.out.println("│ 2. View All Tasks                            │");
        System.out.println("│ 3. View Pending Tasks                        │");
        System.out.println("│ 4. View Overdue Tasks                        │");
        System.out.println("│ 5. Mark Task Complete                        │");
        System.out.println("│ 6. Update Task                               │");
        System.out.println("│ 7. Delete Task                               │");
        System.out.println("│ 8. View Upcoming Tasks (Next 7 days)         │");
        System.out.println("│ 9. View High Priority Pending Tasks          │");
        System.out.println("│ 10. View Statistics                          │");
        System.out.println("│ 11. Exit                                     │");
        System.out.println("└──────────────────────────────────────────────┘");
        System.out.print("Enter your choice (1-11): ");
    }
    
    /**
     * Prompts user to create a new task
     */
    private void addNewTask() {
        System.out.println("\n--- ADD NEW TASK ---");
        
        System.out.print("Title: ");
        String title = scanner.nextLine().trim();
        if (title.isEmpty()) {
            System.out.println("❌ Title cannot be empty.");
            return;
        }
        
        System.out.print("Description: ");
        String description = scanner.nextLine().trim();
        
        System.out.print("Priority (LOW/MEDIUM/HIGH): ");
        String priorityInput = scanner.nextLine().trim().toUpperCase();
        Task.Priority priority;
        try {
            priority = Task.Priority.valueOf(priorityInput);
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Invalid priority. Setting to MEDIUM.");
            priority = Task.Priority.MEDIUM;
        }
        
        System.out.print("Deadline (yyyy-MM-dd): ");
        String deadlineInput = scanner.nextLine().trim();
        LocalDate deadline;
        try {
            deadline = LocalDate.parse(deadlineInput, dateFormatter);
            if (deadline.isBefore(LocalDate.now())) {
                System.out.println("❌ Deadline cannot be in the past.");
                return;
            }
        } catch (DateTimeParseException e) {
            System.out.println("❌ Invalid date format.");
            return;
        }
        
        Task task = taskManager.addTask(title, description, priority, deadline);
        System.out.println("✓ Task created successfully! ID: " + task.getId());
    }
    
    /**
     * Displays all tasks
     */
    private void viewAllTasks() {
        List<Task> allTasks = taskManager.getAllTasks();
        displayTaskList("ALL TASKS", allTasks);
    }
    
    /**
     * Displays pending (incomplete) tasks
     */
    private void viewPendingTasks() {
        List<Task> pendingTasks = taskManager.getPendingTasks();
        displayTaskList("PENDING TASKS", pendingTasks);
    }
    
    /**
     * Displays overdue tasks
     */
    private void viewOverdueTasks() {
        List<Task> overdueTasks = taskManager.getOverdueTasks();
        if (overdueTasks.isEmpty()) {
            System.out.println("\n✓ No overdue tasks! Great job staying on track.");
        } else {
            System.out.println("\n⚠ WARNING: You have overdue tasks!");
            displayTaskList("OVERDUE TASKS", overdueTasks);
        }
    }
    
    /**
     * Displays tasks due within the next 7 days
     */
    private void viewUpcomingTasks() {
        List<Task> upcomingTasks = taskManager.getTasksDueWithinDays(7);
        displayTaskList("UPCOMING TASKS (Next 7 Days)", upcomingTasks);
    }
    
    /**
     * Displays high priority pending tasks
     */
    private void viewHighPriorityTasks() {
        List<Task> highPriorityTasks = taskManager.getTasksByPriority(Task.Priority.HIGH)
                .stream()
                .filter(t -> !t.isCompleted())
                .toList();
        displayTaskList("HIGH PRIORITY PENDING TASKS", highPriorityTasks);
    }
    
    /**
     * Helper method to display a list of tasks
     */
    private void displayTaskList(String title, List<Task> tasks) {
        System.out.println("\n" + title + ":");
        if (tasks.isEmpty()) {
            System.out.println("  (No tasks to display)");
        } else {
            for (int i = 0; i < tasks.size(); i++) {
                System.out.println((i + 1) + ". " + tasks.get(i));
            }
        }
    }
    
    /**
     * Marks a task as complete
     */
    private void markTaskComplete() {
        System.out.print("\nEnter Task ID to mark complete: ");
        String id = scanner.nextLine().trim();
        
        if (taskManager.completeTask(id)) {
            System.out.println("✓ Task marked as complete!");
        } else {
            System.out.println("❌ Task not found.");
        }
    }
    
    /**
     * Updates an existing task
     */
    private void updateTask() {
        System.out.print("\nEnter Task ID to update: ");
        String id = scanner.nextLine().trim();
        
        Task task = taskManager.getTask(id);
        if (task == null) {
            System.out.println("❌ Task not found.");
            return;
        }
        
        System.out.println("Current task: " + task);
        
        System.out.print("New title (press Enter to keep unchanged): ");
        String title = scanner.nextLine().trim();
        if (title.isEmpty()) title = task.getTitle();
        
        System.out.print("New description (press Enter to keep unchanged): ");
        String description = scanner.nextLine().trim();
        if (description.isEmpty()) description = task.getDescription();
        
        System.out.print("New priority [LOW/MEDIUM/HIGH] (press Enter to keep unchanged): ");
        String priorityInput = scanner.nextLine().trim().toUpperCase();
        Task.Priority priority = task.getPriority();
        if (!priorityInput.isEmpty()) {
            try {
                priority = Task.Priority.valueOf(priorityInput);
            } catch (IllegalArgumentException e) {
                System.out.println("❌ Invalid priority. Keeping current priority.");
            }
        }
        
        System.out.print("New deadline [yyyy-MM-dd] (press Enter to keep unchanged): ");
        String deadlineInput = scanner.nextLine().trim();
        LocalDate deadline = task.getDeadline();
        if (!deadlineInput.isEmpty()) {
            try {
                deadline = LocalDate.parse(deadlineInput, dateFormatter);
            } catch (DateTimeParseException e) {
                System.out.println("❌ Invalid date format. Keeping current deadline.");
            }
        }
        
        if (taskManager.updateTask(id, title, description, priority, deadline)) {
            System.out.println("✓ Task updated successfully!");
        } else {
            System.out.println("❌ Failed to update task.");
        }
    }
    
    /**
     * Deletes a task
     */
    private void deleteTask() {
        System.out.print("\nEnter Task ID to delete: ");
        String id = scanner.nextLine().trim();
        
        Task task = taskManager.getTask(id);
        if (task == null) {
            System.out.println("❌ Task not found.");
            return;
        }
        
        System.out.println("Task to delete: " + task);
        System.out.print("Are you sure? (yes/no): ");
        String confirm = scanner.nextLine().trim().toLowerCase();
        
        if (confirm.equals("yes")) {
            if (taskManager.deleteTask(id)) {
                System.out.println("✓ Task deleted successfully!");
            } else {
                System.out.println("❌ Failed to delete task.");
            }
        } else {
            System.out.println("❌ Deletion cancelled.");
        }
    }
    
    /**
     * Displays task statistics and productivity summary
     */
    private void displayStatistics() {
        System.out.println("\n" + taskManager.getStatistics());
    }
}
