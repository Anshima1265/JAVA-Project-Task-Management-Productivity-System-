import java.io.Serializable;
import java.time.LocalDate;

/**
 * Represents a single task in the task management system.
 * This class encapsulates task data including title, description, priority, deadline, and status.
 */
public class Task implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String id;
    private String title;
    private String description;
    private Priority priority;
    private LocalDate deadline;
    private boolean completed;
    private LocalDate createdDate;
    
    /**
     * Enumeration for task priority levels
     */
    public enum Priority {
        LOW("Low"),
        MEDIUM("Medium"),
        HIGH("High");
        
        private final String displayName;
        
        Priority(String displayName) {
            this.displayName = displayName;
        }
        
        public String getDisplayName() {
            return displayName;
        }
    }
    
    /**
     * Constructor for creating a new task
     * @param id Unique identifier for the task
     * @param title The task title
     * @param description Task description
     * @param priority Priority level of the task
     * @param deadline Due date for the task
     */
    public Task(String id, String title, String description, Priority priority, LocalDate deadline) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.deadline = deadline;
        this.completed = false;
        this.createdDate = LocalDate.now();
    }
    
    // Getters and Setters
    public String getId() {
        return id;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public Priority getPriority() {
        return priority;
    }
    
    public void setPriority(Priority priority) {
        this.priority = priority;
    }
    
    public LocalDate getDeadline() {
        return deadline;
    }
    
    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }
    
    public boolean isCompleted() {
        return completed;
    }
    
    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
    
    public LocalDate getCreatedDate() {
        return createdDate;
    }
    
    /**
     * Checks if the task is overdue
     * @return true if deadline has passed and task is not completed
     */
    public boolean isOverdue() {
        if (completed) {
            return false;
        }
        return LocalDate.now().isAfter(deadline);
    }
    
    /**
     * Returns a formatted string representation of the task
     */
    @Override
    public String toString() {
        String status = completed ? "✓ COMPLETED" : "⚬ PENDING";
        String overduewarning = isOverdue() ? " [OVERDUE!]" : "";
        return String.format(
            "[%s] %s - Priority: %s | Deadline: %s %s\n    Description: %s",
            status,
            title,
            priority.getDisplayName(),
            deadline,
            overduewarning,
            description
        );
    }
}
