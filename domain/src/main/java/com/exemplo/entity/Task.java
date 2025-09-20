package com.exemplo.entity;

import com.exemplo.exception.DomainException;
import com.exemplo.valueobject.TaskId;
import com.exemplo.valueobject.TaskStatus;

import java.time.LocalDateTime;
import java.util.Objects;

public class Task {
    private final TaskId id;
    private String title;
    private String description;
    private TaskStatus status;
    private final LocalDateTime createdAt;
    private LocalDateTime updatedAt; // CORRIGIDO: era "updateAt"

    public Task(TaskId id, String title, String description) {
        this.id = Objects.requireNonNull(id, "Task ID cannot be null");
        this.title = validateTitle(title);
        this.description = description;
        this.status = TaskStatus.PENDING;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public void updateTitle(String newTitle) {
        this.title = validateTitle(newTitle);
        this.updatedAt = LocalDateTime.now();
    }

    public void complete() {
        if (status == TaskStatus.COMPLETED) {
            throw new DomainException("Task is already completed");
        }
        this.status = TaskStatus.COMPLETED;
        this.updatedAt = LocalDateTime.now();
    }

    private String validateTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new DomainException("Task title cannot be empty");
        }
        if (title.length() > 100) {
            throw new DomainException("Task title cannot exceed 100 characters");
        }
        return title.trim();
    }

    // Getters
    public TaskId getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public TaskStatus getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Task task = (Task) o;
        return Objects.equals(id, task.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

}
