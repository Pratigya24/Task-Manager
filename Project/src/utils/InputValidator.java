package utils;

import models.Task.Priority;
import models.Task.Status;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class InputValidator {
    
    public static boolean isNotEmpty(String input) {
        return input != null && !input.trim().isEmpty();
    }

    public static LocalDate parseDate(String dateStr) throws DateTimeParseException {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        LocalDate date = LocalDate.parse(dateStr, formatter);
        
        if (date.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Date cannot be in the past");
        }
        
        return date;
    }

    public static Priority parsePriority(String priorityStr) throws IllegalArgumentException {
        try {
            return Priority.valueOf(priorityStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                "Invalid priority. Valid options: LOW, MEDIUM, HIGH, URGENT"
            );
        }
    }

    public static Status parseStatus(String statusStr) throws IllegalArgumentException {
        try {
            return Status.valueOf(statusStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                "Invalid status. Valid options: PENDING, IN_PROGRESS, COMPLETED"
            );
        }
    }

    public static int parseInteger(String input) throws NumberFormatException {
        int value = Integer.parseInt(input);
        if (value <= 0) {
            throw new IllegalArgumentException("Value must be positive");
        }
        return value;
    }

    public static boolean isValidTitle(String title) {
        return title != null && title.length() >= 3 && title.length() <= 100;
    }

    public static boolean isValidDescription(String description) {
        return description != null && description.length() <= 500;
    }

    public static String formatError(String fieldName, String requirement) {
        return String.format("Invalid %s: %s", fieldName, requirement);
    }
}