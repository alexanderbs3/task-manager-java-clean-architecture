package com.exemplo.taskmanager.launcher;

import com.exemplo.taskmanager.launcher.console.ConsoleApplication;

public final class Main {
    
    public static void main(String[] args) {
        try {
            System.out.println("Starting Task Manager Application...");
            ConsoleApplication app = new ConsoleApplication();
            app.start();
        } catch (Exception e) {
            System.err.println("💥 Application failed to start: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}
