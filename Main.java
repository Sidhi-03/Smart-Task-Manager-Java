import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

// Main class: Console interface for Smart Task Management
public class Main {

    // Scanner to read user input
    private static Scanner scanner = new Scanner(System.in);

    // TaskManager instance to manage tasks
    private static TaskManager taskManager = new TaskManager();

    // Date format for input
    private static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static void main(String[] args) {
        System.out.println("==== Welcome to Smart Task Management System ====");
        boolean exit = false;

        while (!exit) {
            // Display menu
            System.out.println("\nSelect an option:");
            System.out.println("1. Add Task");
            System.out.println("2. View All Tasks");
            System.out.println("3. Update Task");
            System.out.println("4. Remove Task");
            System.out.println("5. Mark Task as Complete");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addTask();
                    break;
                case 2:
                    taskManager.displayTasks();
                    break;
                case 3:
                    updateTask();
                    break;
                case 4:
                    removeTask();
                    break;
                case 5:
                    markTaskComplete();
                    break;
                case 6:
                    exit = true;
                    System.out.println("Exiting... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    // ---------------- Add a new task ----------------
    private static void addTask() {
        System.out.print("Enter Task ID: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // consume newline

        System.out.print("Enter Task Title: ");
        String title = scanner.nextLine();

        System.out.print("Enter Task Description: ");
        String description = scanner.nextLine();

        System.out.print("Enter Deadline (yyyy-MM-dd): ");
        LocalDate deadline = LocalDate.parse(scanner.nextLine(), formatter);

        System.out.print("Enter Importance (1=Low, 2=Medium, 3=High): ");
        int importance = scanner.nextInt();

        Task task = new Task(id, title, description, deadline, importance);
        taskManager.addTask(task);
    }

    // ---------------- Update an existing task ----------------
    private static void updateTask() {
        System.out.print("Enter Task ID to update: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // consume newline

        System.out.print("Enter New Title: ");
        String title = scanner.nextLine();

        System.out.print("Enter New Description: ");
        String description = scanner.nextLine();

        System.out.print("Enter New Deadline (yyyy-MM-dd): ");
        LocalDate deadline = LocalDate.parse(scanner.nextLine(), formatter);

        System.out.print("Enter New Importance (1=Low, 2=Medium, 3=High): ");
        int importance = scanner.nextInt();

        taskManager.updateTask(id, title, description, importance, deadline);
    }

    // ---------------- Remove a task ----------------
    private static void removeTask() {
        System.out.print("Enter Task ID to remove: ");
        int id = scanner.nextInt();
        taskManager.removeTask(id);
    }

    // ---------------- Mark a task as complete ----------------
    private static void markTaskComplete() {
        System.out.print("Enter Task ID to mark as complete: ");
        int id = scanner.nextInt();
        taskManager.markTaskComplete(id);
    }
}
