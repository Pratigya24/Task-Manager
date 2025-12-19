Task Manager Pro

A production-grade command-line task management system built with Java SE, demonstrating enterprise-level coding practices and modern software architecture
🎯 Project Overview
Task Manager Pro is a comprehensive CLI-based task management application that showcases professional Java development skills. Built with a modular, MVC-inspired architecture, it features persistent file-based storage, advanced filtering capabilities, and a clean, intuitive user interface.
🌟 Why This Project?

Enterprise Architecture: Demonstrates layered design with clear separation of concerns
Production-Ready Code: Includes error handling, data validation, and transaction-like behavior
Modern Java: Leverages Java 8+ features (Stream API, Lambda, Optional)
Scalable Design: Ready for database migration and GUI implementation


✨ Key Features
Core Functionality

✅ Full CRUD Operations - Create, Read, Update, Delete tasks
💾 Persistent Storage - File-based data persistence with auto-save
🔄 Backup System - One-click backup creation
📊 Analytics Dashboard - Real-time task statistics

Advanced Capabilities

🔍 Multi-Criteria Filtering - Filter by status, priority, or overdue status
🔎 Smart Search - Search tasks by title or description
📅 Deadline Management - Automatic overdue detection with visual indicators
⚡ Intelligent Sorting - Sort by deadline or priority
✔️ Input Validation - Comprehensive validation with helpful error messages

🛠️ Tech Stack
CategoryTechnologyLanguageJava SE 8+ArchitectureMVC-inspired (Model-Service-Utility)Data StorageFile I/O (CSV-like format)Build ToolNative Java Compiler (javac)Design PatternsService Layer, DAO, Validator
Java Features Used

Stream API for data processing
Lambda Expressions for functional operations
Optional for null-safety
LocalDate API for date handling
Enums for type safety
Collections Framework (ArrayList, Collectors)

💻 Usage
Main Menu Options
-----------------------------------------
              MAIN MENU
-----------------------------------------
  1. Add New Task
  2. View All Tasks
  3. Filter Tasks
  4. Update Task
  5. Mark Task Complete
  6. Delete Task
  7. Search Tasks
  8. View Statistics
  9. Create Backup
  0. Exit
-----------------------------------------
Example Workflow

Add a Task

Enter title (3-100 characters)
Provide description (max 500 characters)
Set deadline (format: dd-MM-yyyy)
Choose priority (LOW/MEDIUM/HIGH/URGENT)


View & Filter

View all tasks with sorting options
Filter by status or priority
Check overdue tasks


Search & Manage

Search tasks by keyword
Update task details
Mark tasks complete
Delete unwanted tasks



![menu - 7](image.png)
![8](image-1.png)