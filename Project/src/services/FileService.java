package services;

import models.Task;
import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class FileService {
    private static final String DATA_DIR = "data";
    private static final String FILE_PATH = DATA_DIR + "/tasks.txt";

    public FileService() {
        initializeDataDirectory();
    }

    private void initializeDataDirectory() {
        try {
            Path path = Paths.get(DATA_DIR);
            if (!Files.exists(path)) {
                Files.createDirectories(path);
                System.out.println("Data directory created");
            }
        } catch (IOException e) {
            System.err.println("Error creating data directory: " + e.getMessage());
        }
    }

    public boolean saveTasks(List<Task> tasks) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (Task task : tasks) {
                writer.write(task.toFileFormat());
                writer.newLine();
            }
            return true;
        } catch (IOException e) {
            System.err.println("Error saving tasks: " + e.getMessage());
            return false;
        }
    }

    public List<Task> loadTasks() {
        List<Task> tasks = new ArrayList<>();
        File file = new File(FILE_PATH);

        if (!file.exists()) {
            return tasks;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    try {
                        Task task = Task.fromFileFormat(line);
                        tasks.add(task);
                    } catch (Exception e) {
                        System.err.println("Error parsing task: " + line);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading tasks: " + e.getMessage());
        }

        return tasks;
    }

    public boolean createBackup() {
        try {
            Path source = Paths.get(FILE_PATH);
            if (Files.exists(source)) {
                Path backup = Paths.get(DATA_DIR + "/tasks_backup.txt");
                Files.copy(source, backup, StandardCopyOption.REPLACE_EXISTING);
                System.out.println("Backup created successfully");
                return true;
            }
            return false;
        } catch (IOException e) {
            System.err.println("Error creating backup: " + e.getMessage());
            return false;
        }
    }

    public boolean dataFileExists() {
        return new File(FILE_PATH).exists();
    }

    public String getFilePath() {
        return new File(FILE_PATH).getAbsolutePath();
    }
}