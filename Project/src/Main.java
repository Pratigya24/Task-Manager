import models.Task;
import models.Task.Priority;
import models.Task.Status;
import services.TaskService;
import utils.InputValidator;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static TaskService taskService;
    private static Scanner scanner;

    public static void main(String[] args) {
        taskService = new TaskService();
        scanner = new Scanner(System.in);

        displayWelcome();
        
        boolean running = true;
        while (running) {
            displayMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    addNewTask();
                    break;
                case "2":
                    viewAllTasks();
                    break;
                case "3":
                    viewTasksByFilter();
                    break;
                case "4":
                    updateTask();
                    break;
                case "5":
                    markTaskComplete();
                    break;
                case "6":
                    deleteTask();
                    break;
                case "7":
                    searchTasks();
                    break;
                case "8":
                    taskService.displayStatistics();
                    break;
                case "9":
                    taskService.createBackup();
                    break;
                case "0":
                    running = false;
                    System.out.println("\nThank you for using Task Manager!");
                    break;
                default:
                    System.out.println("\nInvalid option. Please try again.");
            }
        }
        
        scanner.close();
    }

    private static void displayWelcome() {
        System.out.println("\n========================================");
        System.out.println("       TASK MANAGER PRO v1.0");
        System.out.println("  Professional Task Management System");
        System.out.println("========================================\n");
    }

    private static void displayMenu() {
        System.out.println("\n-----------------------------------------");
        System.out.println("              MAIN MENU");
        System.out.println("-----------------------------------------");
        System.out.println("  1. Add New Task");
        System.out.println("  2. View All Tasks");
        System.out.println("  3. Filter Tasks");
        System.out.println("  4. Update Task");
        System.out.println("  5. Mark Task Complete");
        System.out.println("  6. Delete Task");
        System.out.println("  7. Search Tasks");
        System.out.println("  8. View Statistics");
        System.out.println("  9. Create Backup");
        System.out.println("  0. Exit");
        System.out.println("-----------------------------------------");
        System.out.print("\nEnter your choice: ");
    }

    private static void addNewTask() {
        System.out.println("\n--- ADD NEW TASK ---");
        
        try {
            System.out.print("Title (3-100 chars): ");
            String title = scanner.nextLine().trim();
            if (!InputValidator.isValidTitle(title)) {
                System.out.println(InputValidator.formatError("title", "Must be 3-100 characters"));
                return;
            }

            System.out.print("Description (max 500 chars): ");
            String description = scanner.nextLine().trim();
            if (!InputValidator.isValidDescription(description)) {
                System.out.println(InputValidator.formatError("description", "Must be max 500 characters"));
                return;
            }

            System.out.print("Deadline (dd-MM-yyyy): ");
            String deadlineStr = scanner.nextLine().trim();
            LocalDate deadline = InputValidator.parseDate(deadlineStr);

            System.out.print("Priority (LOW/MEDIUM/HIGH/URGENT): ");
            String priorityStr = scanner.nextLine().trim();
            Priority priority = InputValidator.parsePriority(priorityStr);

            taskService.addTask(title, description, deadline, priority);
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewAllTasks() {
        List<Task> tasks = taskService.getAllTasks();
        
        if (tasks.isEmpty()) {
            System.out.println("\nNo tasks found. Add your first task!");
            return;
        }

        System.out.println("\n--- ALL TASKS (" + tasks.size() + ") ---");
        
        System.out.print("\nSort by: (1) Deadline (2) Priority (3) None: ");
        String sortChoice = scanner.nextLine().trim();
        
        switch (sortChoice) {
            case "1":
                tasks = taskService.getTasksSortedByDeadline();
                break;
            case "2":
                tasks = taskService.getTasksSortedByPriority();
                break;
        }
        
        for (Task task : tasks) {
            System.out.println(task);
        }
    }

    private static void viewTasksByFilter() {
        System.out.println("\n--- FILTER OPTIONS ---");
        System.out.println("1. By Status");
        System.out.println("2. By Priority");
        System.out.println("3. Overdue Tasks");
        System.out.print("\nSelect filter: ");
        
        String choice = scanner.nextLine().trim();
        List<Task> filteredTasks;
        
        try {
            switch (choice) {
                case "1":
                    System.out.print("Status (PENDING/IN_PROGRESS/COMPLETED): ");
                    Status status = InputValidator.parseStatus(scanner.nextLine().trim());
                    filteredTasks = taskService.getTasksByStatus(status);
                    break;
                case "2":
                    System.out.print("Priority (LOW/MEDIUM/HIGH/URGENT): ");
                    Priority priority = InputValidator.parsePriority(scanner.nextLine().trim());
                    filteredTasks = taskService.getTasksByPriority(priority);
                    break;
                case "3":
                    filteredTasks = taskService.getOverdueTasks();
                    break;
                default:
                    System.out.println("Invalid option");
                    return;
            }
            
            if (filteredTasks.isEmpty()) {
                System.out.println("\nNo tasks found matching the filter");
            } else {
                System.out.println("\n--- FILTERED TASKS (" + filteredTasks.size() + ") ---");
                for (Task task : filteredTasks) {
                    System.out.println(task);
                }
            }
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void updateTask() {
        System.out.print("\nEnter Task ID to update: ");
        try {
            int id = InputValidator.parseInteger(scanner.nextLine().trim());
            Task task = taskService.findTaskById(id);
            
            if (task == null) {
                System.out.println("Task not found");
                return;
            }
            
            System.out.println("\nCurrent Task:" + task);
            System.out.println("\n(Press Enter to keep current value)");
            
            System.out.print("New Title: ");
            String title = scanner.nextLine().trim();
            title = title.isEmpty() ? null : title;
            
            System.out.print("New Description: ");
            String description = scanner.nextLine().trim();
            description = description.isEmpty() ? null : description;
            
            System.out.print("New Deadline (dd-MM-yyyy): ");
            String deadlineStr = scanner.nextLine().trim();
            LocalDate deadline = deadlineStr.isEmpty() ? null : InputValidator.parseDate(deadlineStr);
            
            System.out.print("New Priority (LOW/MEDIUM/HIGH/URGENT): ");
            String priorityStr = scanner.nextLine().trim();
            Priority priority = priorityStr.isEmpty() ? null : InputValidator.parsePriority(priorityStr);
            
            System.out.print("New Status (PENDING/IN_PROGRESS/COMPLETED): ");
            String statusStr = scanner.nextLine().trim();
            Status status = statusStr.isEmpty() ? null : InputValidator.parseStatus(statusStr);
            
            taskService.updateTask(id, title, description, deadline, priority, status);
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void markTaskComplete() {
        System.out.print("\nEnter Task ID to mark complete: ");
        try {
            int id = InputValidator.parseInteger(scanner.nextLine().trim());
            taskService.markComplete(id);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void deleteTask() {
        System.out.print("\nEnter Task ID to delete: ");
        try {
            int id = InputValidator.parseInteger(scanner.nextLine().trim());
            Task task = taskService.findTaskById(id);
            
            if (task == null) {
                System.out.println("Task not found");
                return;
            }
            
            System.out.println("\nTask to delete:" + task);
            System.out.print("\nAre you sure? (yes/no): ");
            String confirm = scanner.nextLine().trim().toLowerCase();
            
            if (confirm.equals("yes") || confirm.equals("y")) {
                taskService.deleteTask(id);
            } else {
                System.out.println("Deletion cancelled");
            }
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void searchTasks() {
        System.out.print("\nEnter search keyword: ");
        String keyword = scanner.nextLine().trim();
        
        if (!InputValidator.isNotEmpty(keyword)) {
            System.out.println("Please enter a valid keyword");
            return;
        }
        
        List<Task> results = taskService.searchTasks(keyword);
        
        if (results.isEmpty()) {
            System.out.println("\nNo tasks found matching: " + keyword);
        } else {
            System.out.println("\n--- SEARCH RESULTS (" + results.size() + ") ---");
            for (Task task : results) {
                System.out.println(task);
            }
        }
    }
}