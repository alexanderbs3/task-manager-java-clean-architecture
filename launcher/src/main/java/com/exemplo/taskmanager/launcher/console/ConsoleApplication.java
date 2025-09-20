// ========== CORREÇÃO DA CONSOLEAPPLICATION ==========

// launcher/src/main/java/com/exemplo/taskmanager/launcher/console/ConsoleApplication.java
package com.exemplo.taskmanager.launcher.console;

import com.exemplo.controller.TaskController; // CORRIGIDO: import correto
import com.exemplo.taskmanager.launcher.config.DependencyInjection;

import java.util.Scanner;

public final class ConsoleApplication {

    private final TaskController taskController;
    private final Scanner scanner;

    public ConsoleApplication() {
        this.taskController = DependencyInjection.getInstance().getTaskController();
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("🚀 Task Manager Started!");
        System.out.println("============================");

        boolean running = true;
        while (running) {
            showMenu();
            String option = scanner.nextLine().trim();

            switch (option) {
                case "1" -> createTask();
                case "2" -> listTasks();
                case "3" -> getTask();
                case "4" -> completeTask();
                case "5" -> deleteTask();
                case "0" -> {
                    running = false;
                    System.out.println("👋 Goodbye!");
                }
                default -> System.out.println("❌ Invalid option!");
            }
        }

        scanner.close();
    }

    private void showMenu() {
        System.out.println("\n📋 TASK MANAGER");
        System.out.println("1. Create Task");
        System.out.println("2. List All Tasks");
        System.out.println("3. Get Task by ID");
        System.out.println("4. Complete Task");
        System.out.println("5. Delete Task");
        System.out.println("0. Exit");
        System.out.print("\nChoose an option: ");
    }

    private void createTask() {
        System.out.print("Task title: ");
        String title = scanner.nextLine().trim();

        System.out.print("Task description: ");
        String description = scanner.nextLine().trim();

        String jsonRequest = String.format(
                "{\"title\":\"%s\",\"description\":\"%s\"}",
                escapeJson(title),
                escapeJson(description)
        );

        String response = taskController.createTask(jsonRequest);
        System.out.println("✅ Response: " + response);
    }

    private void listTasks() {
        String response = taskController.getAllTasks();
        System.out.println("📝 All Tasks: " + response);
    }

    private void getTask() {
        System.out.print("Task ID: ");
        String taskId = scanner.nextLine().trim();

        String response = taskController.getTask(taskId);
        System.out.println("🔍 Task: " + response);
    }

    private void completeTask() {
        System.out.print("Task ID to complete: ");
        String taskId = scanner.nextLine().trim();

        String response = taskController.completeTask(taskId);
        System.out.println("✅ Response: " + response);
    }

    private void deleteTask() {
        System.out.print("Task ID to delete: ");
        String taskId = scanner.nextLine().trim();

        String response = taskController.deleteTask(taskId);
        System.out.println("🗑️ Response: " + response);
    }

    // Helper method para escapar JSON
    private String escapeJson(String value) {
        if (value == null) return "";
        return value.replace("\"", "\\\"")
                .replace("\\", "\\\\")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }
}