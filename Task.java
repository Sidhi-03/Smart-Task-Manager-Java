import java.time.LocalDate;               // Represents dates without time
import java.time.temporal.ChronoUnit;    // For calculating days between dates

// Task class represents a single task in the system
// Implements Comparable to allow sorting tasks by priority
public class Task implements Comparable<Task> {

    // ---------------- Fields ----------------
    private final int id;       // Unique identifier for the task, cannot be changed
    private String title;       // Task name/title
    private String description; // Detailed description
    private LocalDate deadline; // Task deadline
    private int importance;     // Importance level (1 = Low, 2 = Medium, 3 = High)
    private double priorityScore; // Calculated score used to sort tasks by urgency/importance

    // ---------------- Constructor ----------------
    public Task(int id, String title, String description, LocalDate deadline, int importance) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.deadline = deadline;
        // Validate importance input, default to 1 if invalid
        this.importance = (importance < 1 || importance > 3) ? 1 : importance;
        calculatePriority(); // Calculate priority when the task is created
    }

    // ---------------- Getters ----------------
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public LocalDate getDeadline() { return deadline; }
    public int getImportance() { return importance; }
    public double getPriorityScore() { return priorityScore; }

    // ---------------- Setters ----------------
    // Update title
    public void setTitle(String title) { this.title = title; }
    // Update description
    public void setDescription(String description) { this.description = description; }
    // Update deadline and recalculate priority
    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
        calculatePriority();
    }
    // Update importance and recalculate priority
    public void setImportance(int importance) {
        this.importance = importance;
        calculatePriority();
    }

    // ---------------- Methods ----------------
    // Calculates priority score based on importance and deadline
    public void calculatePriority() {
        // Days left until deadline
        long daysLeft = ChronoUnit.DAYS.between(LocalDate.now(), deadline);
        if(daysLeft < 0) daysLeft = 0; // If overdue, treat as 0 days left
        // Formula: Higher importance + closer deadline = higher priority
        // importance * 10 ensures importance weighs more than deadline
        // 1/(daysLeft+1) increases score as deadline approaches
        this.priorityScore = importance * 10.0 / (daysLeft + 1);
    }

    // Provides a readable string representation of the task
    @Override
    public String toString() {
        return "ID: " + id +
                ", Title: " + title +
                ", Importance: " + importance +
                ", Deadline: " + deadline +
                ", Priority: " + String.format("%.2f", priorityScore);
    }

    // For sorting tasks by priorityScore in descending order
    @Override
    public int compareTo(Task other) {
        return Double.compare(other.priorityScore, this.priorityScore); // higher score first
    }
}
