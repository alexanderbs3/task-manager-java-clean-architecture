package com.exemplo.entity;

import com.exemplo.exception.DomainException;
import com.exemplo.valueobject.TaskId;
import com.exemplo.valueobject.TaskStatus;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

class TaskTest {

    @Test
    @DisplayName("Should create task with valid data")
    void shouldCreateTaskWithValidData() {
        // Given
        TaskId taskId = TaskId.generate();
        String title = "Test Task";
        String description = "Test Description";

        // When
        Task task = new Task(taskId, title, description);

        // Then
        assertAll(
            () -> assertEquals(taskId, task.getId()),
            () -> assertEquals(title, task.getTitle()),
            () -> assertEquals(description, task.getDescription()),
            () -> assertEquals(TaskStatus.PENDING, task.getStatus()),
            () -> assertNotNull(task.getCreatedAt()),
            () -> assertNotNull(task.getUpdatedAt())
        );
    }

    @Test
    @DisplayName("Should throw exception when task ID is null")
    void shouldThrowExceptionWhenTaskIdIsNull() {
        assertThrows(NullPointerException.class, () -> {
            new Task(null, "Title", "Description");
        });
    }

    @Test
    @DisplayName("Should throw exception when title is empty")
    void shouldThrowExceptionWhenTitleIsEmpty() {
        TaskId taskId = TaskId.generate();
        assertThrows(DomainException.class, () -> {
            new Task(taskId, "", "Description");
        });
    }

    @Test
    @DisplayName("Should complete task successfully")
    void shouldCompleteTaskSuccessfully() {
        Task task = new Task(TaskId.generate(), "Test Task", "Description");
        task.complete();
        assertEquals(TaskStatus.COMPLETED, task.getStatus());
    }

    @Test
    @DisplayName("Should throw exception when completing already completed task")
    void shouldThrowExceptionWhenCompletingAlreadyCompletedTask() {
        Task task = new Task(TaskId.generate(), "Test Task", "Description");
        task.complete();
        assertThrows(DomainException.class, () -> task.complete());
    }

    @Test
    @DisplayName("Should be equal when same ID")
    void shouldBeEqualWhenSameId() {
        TaskId taskId = TaskId.generate();
        Task task1 = new Task(taskId, "Title 1", "Description 1");
        Task task2 = new Task(taskId, "Title 2", "Description 2");
        assertEquals(task1, task2);
        assertEquals(task1.hashCode(), task2.hashCode());
    }
}
