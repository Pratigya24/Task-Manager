package models;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Task {
    private int id;
    private String title;
    private String description;
    private LocalDate deadline;
    private Priority priority;
    private Status status;
    private LocalDate createdAt;

    public enum Priority {
        LOW, MEDIUM, HIGH, URGENT
    }

    public enum Status {
        PENDING, IN_PROGRESS, COMPLETED
    }

    // Constructor
    public Task(int id, String title, String description, LocalDate deadline, Priority priority) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.deadline = deadline;
        this.priority = priority;
        this.status = Status.PENDING;
        this.createdAt = LocalDate.now();
    }

    // Overloaded constructor for loading from file
    public Task(int id, String title, String description, LocalDate deadline, 
                Priority priority, Status status, LocalDate createdAt) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.deadline = deadline;
        this.priority = priority;
        this.status = status;
        this.createdAt = createdAt;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDate getDeadline() { return deadline; }
    public void setDeadline(LocalDate deadline) { this.deadline = deadline; }

    public Priority getPriority() { return priority; }
    public void setPriority(Priority priority) { this.priority = priority; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public LocalDate getCreatedAt() { return createdAt; }

    // Convert task to file format (CSV-like)
    public String toFileFormat() {
        DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE;
        return String.format("%d|%s|%s|%s|%s|%s|%s",
                id, title, description,
                deadline.format(formatter),
                priority.name(),
                status.name(),
                createdAt.format(formatter));
    }

    // Parse task from file format
    public static Task fromFileFormat(String line) {
        String[] parts = line.split("\\|");
        DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE;
        
        return new Task(
                Integer.parseInt(parts[0]),
                parts[1],
                parts[2],
                LocalDate.parse(parts[3], formatter),
                Priority.valueOf(parts[4]),
                Status.valueOf(parts[5]),
                LocalDate.parse(parts[6], formatter)
        );
    }

    // Check if task is overdue
    public boolean isOverdue() {
        return LocalDate.now().isAfter(deadline) && status != Status.COMPLETED;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String overdueMarker = isOverdue() ? " [OVERDUE]" : "";
        
        return String.format(
                "\n┌─────────────────────────────────────────\n" +
                "│ ID: %d\n" +
                "│ Title: %s%s\n" +
                "│ Description: %s\n" +
                "│ Deadline: %s\n" +
                "│ Priority: %s\n" +
                "│ Status: %s\n" +
                "│ Created: %s\n" +
                "└─────────────────────────────────────────",
                id, title, overdueMarker, description,
                deadline.format(formatter),
                priority, status, createdAt.format(formatter)
        );
    }
}
