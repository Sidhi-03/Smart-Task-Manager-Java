import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.time.LocalDate;

// TaskManager class handles a list of tasks and provides CRUD + sorting functionality
public class TaskManager {

    // List to store all tasks
    private List<Task> tasks;

    // Constructor initializes the task list
    public TaskManager() {
        tasks = new ArrayList<>();
    }

    // ---------------- Add a task ----------------
    public void addTask(Task task) {
        tasks.add(task);
        System.out.println("Task added: " + task.getTitle());
    }

    // ---------------- Remove a task by ID ----------------
    public boolean removeTask(int id) {
        Optional<Task> taskToRemove = tasks.stream()
                .filter(task -> task.getId() == id)
                .findFirst();
        if(taskToRemove.isPresent()) {
            tasks.remove(taskToRemove.get());
            System.out.println("Task removed: " + taskToRemove.get().getTitle());
            return true;
        } else {
            System.out.println("Task with ID " + id + " not found.");
            return false;
        }
    }

    // ---------------- Update task details ----------------
    public boolean updateTask(int id, String title, String description,
                              int importance, LocalDate deadline) {
        Optional<Task> taskToUpdate = tasks.stream()
                .filter(task -> task.getId() == id)
                .findFirst();
        if(taskToUpdate.isPresent()) {
            Task task = taskToUpdate.get();
            task.setTitle(title);
            task.setDescription(description);
            task.setImportance(importance);
            task.setDeadline(deadline); // recalculates priority automatically
            System.out.println("Task updated: " + task.getTitle());
            return true;
        } else {
            System.out.println("Task with ID " + id + " not found.");
            return false;
        }
    }

    // ---------------- Get all tasks sorted by priority ----------------
    public List<Task> getAllTasks() {
        // Sort using Task.compareTo() (higher priority first)
        Collections.sort(tasks);
        return tasks;
    }

    // ---------------- Mark task as completed ----------------
    public boolean markTaskComplete(int id) {
        Optional<Task> taskToComplete = tasks.stream()
                .filter(task -> task.getId() == id)
                .findFirst();
        if(taskToComplete.isPresent()) {
            tasks.remove(taskToComplete.get());
            System.out.println("Task completed and removed: " + taskToComplete.get().getTitle());
            return true;
        } else {
            System.out.println("Task with ID " + id + " not found.");
            return false;
        }
    }

    // ---------------- Display all tasks ----------------
    public void displayTasks() {
        if(tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }
        System.out.println("------ Task List (sorted by priority) ------");
        getAllTasks().forEach(System.out::println);
    }
}
