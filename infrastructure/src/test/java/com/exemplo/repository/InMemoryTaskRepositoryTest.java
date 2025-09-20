package com.exemplo.repository;

import com.exemplo.entity.Task;
import com.exemplo.valueobject.TaskId;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryTaskRepositoryTest {

    private InMemoryTaskRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryTaskRepository();
    }

    @Test
    @DisplayName("Should save and retrieve task")
    void shouldSaveAndRetrieveTask() {
        // Given
        Task task = createTestTask();

        // When
        Task savedTask = repository.save(task);
        Optional<Task> retrievedTask = repository.findById(task.getId());

        // Then
        assertEquals(task, savedTask);
        assertTrue(retrievedTask.isPresent());
        assertEquals(task, retrievedTask.get());
    }

    @Test
    @DisplayName("Should return empty when task not found")
    void shouldReturnEmptyWhenTaskNotFound() {
        TaskId nonExistentId = TaskId.generate();
        Optional<Task> result = repository.findById(nonExistentId);
        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Should return all tasks")
    void shouldReturnAllTasks() {
        Task task1 = createTestTask();
        Task task2 = createTestTask();
        repository.save(task1);
        repository.save(task2);

        List<Task> allTasks = repository.findAll();
        
        assertEquals(2, allTasks.size());
        assertTrue(allTasks.contains(task1));
        assertTrue(allTasks.contains(task2));
    }

    @Test
    @DisplayName("Should delete task by ID")
    void shouldDeleteTaskById() {
        Task task = createTestTask();
        repository.save(task);

        repository.deleteById(task.getId());

        Optional<Task> result = repository.findById(task.getId());
        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Should check if task exists")
    void shouldCheckIfTaskExists() {
        Task task = createTestTask();
        repository.save(task);

        assertTrue(repository.existsById(task.getId()));
        assertFalse(repository.existsById(TaskId.generate()));
    }

    private Task createTestTask() {
        TaskId taskId = TaskId.generate();
        return new Task(taskId, "Test Task", "Test Description");
    }
}
