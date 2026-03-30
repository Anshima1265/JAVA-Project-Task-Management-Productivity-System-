import java.io.*;
import java.time.LocalDate;
import java.util.*;

/**
 * Manages a collection of tasks with file persistence.
 * Provides functionality to create, read, update, delete, and filter tasks.
 * Data is persisted to a file for durability across sessions.
 */
public class TaskManager {
    private List<Task> tasks;
    private static final String DATA_FILE = "tasks.dat";
    private int nextId = 1;
    
    /**
     * Constructor that initializes the task manager and loads tasks from file
     */
    public TaskManager() {
        this.tasks = new ArrayList<>();
        loadTasksFromFile();
    }
    
    /**
     * Adds a new task to the manager
     * @param title Task title
     * @param description Task description
     * @param priority Priority level
     * @param deadline Deadline date
     * @return The created task
     */
    public Task addTask(String title, String description, Task.Priority priority, LocalDate deadline) {
        String id = "TASK_" + nextId++;
        Task task = new Task(id, title, description, priority, deadline);
        tasks.add(task);
        saveTasksToFile();
        return task;
    }
    
    /**
     * Retrieves a task by its ID
     * @param id The task ID
     * @return The task if found, null otherwise
     */
    public Task getTask(String id) {
        return tasks.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
    
    /**
     * Updates an existing task
     * @param id Task ID
     * @param title New title
     * @param description New description
     * @param priority New priority
     * @param deadline New deadline
     * @return true if update was successful
     */
    public boolean updateTask(String id, String title, String description, 
                              Task.Priority priority, LocalDate deadline) {
        Task task = getTask(id);
        if (task != null) {
            task.setTitle(title);
            task.setDescription(description);
            task.setPriority(priority);
            task.setDeadline(deadline);
            saveTasksToFile();
            return true;
        }
        return false;
    }
    
    /**
     * Marks a task as completed
     * @param id Task ID
     * @return true if successful
     */
    public boolean completeTask(String id) {
        Task task = getTask(id);
        if (task != null) {
            task.setCompleted(true);
            saveTasksToFile();
            return true;
        }
        return false;
    }
    
    /**
     * Deletes a task
     * @param id Task ID
     * @return true if deletion was successful
     */
    public boolean deleteTask(String id) {
        boolean removed = tasks.removeIf(t -> t.getId().equals(id));
        if (removed) {
            saveTasksToFile();
        }
        return removed;
    }
    
    /**
     * Gets all tasks
     * @return List of all tasks
     */
    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks);
    }
    
    /**
     * Gets all pending (not completed) tasks
     * @return List of pending tasks
     */
    public List<Task> getPendingTasks() {
        return tasks.stream()
                .filter(t -> !t.isCompleted())
                .toList();
    }
    
    /**
     * Gets all overdue tasks
     * @return List of overdue tasks
     */
    public List<Task> getOverdueTasks() {
        return tasks.stream()
                .filter(Task::isOverdue)
                .toList();
    }
    
    /**
     * Gets tasks filtered by priority
     * @param priority The priority level to filter by
     * @return List of tasks with the specified priority
     */
    public List<Task> getTasksByPriority(Task.Priority priority) {
        return tasks.stream()
                .filter(t -> t.getPriority() == priority)
                .toList();
    }
    
    /**
     * Gets tasks due within a specified number of days
     * @param days Number of days from today
     * @return List of tasks due within the specified period
     */
    public List<Task> getTasksDueWithinDays(int days) {
        LocalDate cutoffDate = LocalDate.now().plusDays(days);
        return tasks.stream()
                .filter(t -> !t.isCompleted() && t.getDeadline().isBefore(cutoffDate) && 
                           t.getDeadline().isAfter(LocalDate.now().minusDays(1)))
                .sorted(Comparator.comparing(Task::getDeadline))
                .toList();
    }
    
    /**
     * Gets statistics about tasks
     * @return Statistics as a formatted string
     */
    public String getStatistics() {
        long totalTasks = tasks.size();
        long completedTasks = tasks.stream().filter(Task::isCompleted).count();
        long pendingTasks = totalTasks - completedTasks;
        long overdueTasks = getOverdueTasks().size();
        long highPriorityTasks = tasks.stream()
                .filter(t -> t.getPriority() == Task.Priority.HIGH && !t.isCompleted())
                .count();
        
        return String.format(
            "--- TASK STATISTICS ---\n" +
            "Total Tasks: %d\n" +
            "Completed: %d (%.1f%%)\n" +
            "Pending: %d\n" +
            "Overdue: %d\n" +
            "High Priority (Pending): %d",
            totalTasks,
            completedTasks,
            totalTasks > 0 ? (completedTasks * 100.0 / totalTasks) : 0,
            pendingTasks,
            overdueTasks,
            highPriorityTasks
        );
    }
    
    /**
     * Saves all tasks to a file
     */
    private void saveTasksToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(tasks);
            oos.writeInt(nextId);
        } catch (IOException e) {
            System.err.println("Error saving tasks: " + e.getMessage());
        }
    }
    
    /**
     * Loads tasks from file
     */
    @SuppressWarnings("unchecked")
    private void loadTasksFromFile() {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            return;
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
            tasks = (List<Task>) ois.readObject();
            nextId = ois.readInt();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading tasks: " + e.getMessage());
            tasks = new ArrayList<>();
        }
    }
}
