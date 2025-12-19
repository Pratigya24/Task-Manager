package services;

import models.Task;
import models.Task.Priority;
import models.Task.Status;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class TaskService {
    private List<Task> tasks;
    private FileService fileService;
    private int nextId;

    public TaskService() {
        this.fileService = new FileService();
        this.tasks = new ArrayList<>();
        loadTasksFromFile();
        this.nextId = tasks.isEmpty() ? 1 : tasks.stream()
                .mapToInt(Task::getId)
                .max()
                .orElse(0) + 1;
    }

    private void loadTasksFromFile() {
        tasks = fileService.loadTasks();
        System.out.println("Loaded " + tasks.size() + " tasks from file");
    }

    private boolean saveTasksToFile() {
        return fileService.saveTasks(tasks);
    }

    public boolean addTask(String title, String description, LocalDate deadline, Priority priority) {
        Task task = new Task(nextId++, title, description, deadline, priority);
        tasks.add(task);
        
        if (saveTasksToFile()) {
            System.out.println("Task added successfully (ID: " + task.getId() + ")");
            return true;
        }
        
        tasks.remove(task);
        nextId--;
        System.out.println("Failed to save task");
        return false;
    }

    public boolean deleteTask(int id) {
        Task task = findTaskById(id);
        if (task == null) {
            System.out.println("Task not found");
            return false;
        }

        tasks.remove(task);
        if (saveTasksToFile()) {
            System.out.println("Task deleted successfully");
            return true;
        }
        
        tasks.add(task);
        System.out.println("Failed to delete task");
        return false;
    }

    public boolean updateTask(int id, String title, String description, 
                             LocalDate deadline, Priority priority, Status status) {
        Task task = findTaskById(id);
        if (task == null) {
            System.out.println("Task not found");
            return false;
        }

        String oldTitle = task.getTitle();
        String oldDesc = task.getDescription();
        LocalDate oldDeadline = task.getDeadline();
        Priority oldPriority = task.getPriority();
        Status oldStatus = task.getStatus();

        if (title != null) task.setTitle(title);
        if (description != null) task.setDescription(description);
        if (deadline != null) task.setDeadline(deadline);
        if (priority != null) task.setPriority(priority);
        if (status != null) task.setStatus(status);

        if (saveTasksToFile()) {
            System.out.println("Task updated successfully");
            return true;
        }

        task.setTitle(oldTitle);
        task.setDescription(oldDesc);
        task.setDeadline(oldDeadline);
        task.setPriority(oldPriority);
        task.setStatus(oldStatus);
        System.out.println("Failed to update task");
        return false;
    }

    public boolean markComplete(int id) {
        Task task = findTaskById(id);
        if (task == null) {
            System.out.println("Task not found");
            return false;
        }

        task.setStatus(Status.COMPLETED);
        if (saveTasksToFile()) {
            System.out.println("Task marked as complete");
            return true;
        }
        
        task.setStatus(Status.PENDING);
        System.out.println("Failed to update task");
        return false;
    }

    public Task findTaskById(int id) {
        return tasks.stream()
                .filter(t -> t.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks);
    }

    public List<Task> getTasksByStatus(Status status) {
        return tasks.stream()
                .filter(t -> t.getStatus() == status)
                .collect(Collectors.toList());
    }

    public List<Task> getTasksByPriority(Priority priority) {
        return tasks.stream()
                .filter(t -> t.getPriority() == priority)
                .collect(Collectors.toList());
    }

    public List<Task> getOverdueTasks() {
        return tasks.stream()
                .filter(Task::isOverdue)
                .collect(Collectors.toList());
    }

    public List<Task> getTasksSortedByDeadline() {
        return tasks.stream()
                .sorted(Comparator.comparing(Task::getDeadline))
                .collect(Collectors.toList());
    }

    public List<Task> getTasksSortedByPriority() {
        return tasks.stream()
                .sorted(Comparator.comparing(Task::getPriority).reversed())
                .collect(Collectors.toList());
    }

    public List<Task> searchTasks(String keyword) {
        return tasks.stream()
                .filter(t -> t.getTitle().toLowerCase().contains(keyword.toLowerCase()) ||
                           t.getDescription().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

    public void displayStatistics() {
        int total = tasks.size();
        long pending = tasks.stream().filter(t -> t.getStatus() == Status.PENDING).count();
        long inProgress = tasks.stream().filter(t -> t.getStatus() == Status.IN_PROGRESS).count();
        long completed = tasks.stream().filter(t -> t.getStatus() == Status.COMPLETED).count();
        long overdue = tasks.stream().filter(Task::isOverdue).count();

        System.out.println("\n========================================");
        System.out.println("         TASK STATISTICS");
        System.out.println("========================================");
        System.out.println(" Total Tasks:        " + total);
        System.out.println(" Pending:            " + pending);
        System.out.println(" In Progress:        " + inProgress);
        System.out.println(" Completed:          " + completed);
        System.out.println(" Overdue:            " + overdue);
        System.out.println("========================================\n");
    }

    public boolean createBackup() {
        return fileService.createBackup();
    }

    public int getTaskCount() {
        return tasks.size();
    }
}