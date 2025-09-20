package com.exemplo.usecase;

import com.exemplo.dto.TaskRequest;
import com.exemplo.dto.TaskResponse;
import com.exemplo.entity.Task;
import com.exemplo.exception.DomainException;
import com.exemplo.port.output.TaskRepository;
import com.exemplo.valueobject.TaskId;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class TaskUseCaseImplTest {

    @Mock
    private TaskRepository taskRepository;

    private TaskUseCaseImpl taskUseCase;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        taskUseCase = new TaskUseCaseImpl(taskRepository);
    }

    @Test
    @DisplayName("Should create task successfully")
    void shouldCreateTaskSuccessfully() {
        // Given
        TaskRequest request = new TaskRequest("Test Task", "Test Description");
        Task savedTask = createTestTask();
        when(taskRepository.save(any(Task.class))).thenReturn(savedTask);

        // When
        TaskResponse response = taskUseCase.createTask(request);

        // Then
        assertNotNull(response);
        assertEquals(savedTask.getTitle(), response.title());
        verify(taskRepository, times(1)).save(any(Task.class));
    }

    @Test
    @DisplayName("Should get task by ID successfully")
    void shouldGetTaskByIdSuccessfully() {
        // Given
        TaskId taskId = TaskId.generate();
        Task task = createTestTask();
        when(taskRepository.findById(taskId)).thenReturn(Optional.of(task));

        // When
        Optional<TaskResponse> response = taskUseCase.getTask(taskId.value());

        // Then
        assertTrue(response.isPresent());
        verify(taskRepository, times(1)).findById(taskId);
    }

    @Test
    @DisplayName("Should complete task successfully")
    void shouldCompleteTaskSuccessfully() {
        // Given
        TaskId taskId = TaskId.generate();
        Task task = createTestTask();
        when(taskRepository.findById(taskId)).thenReturn(Optional.of(task));
        when(taskRepository.save(any(Task.class))).thenReturn(task);

        // When/Then
        assertDoesNotThrow(() -> taskUseCase.completeTask(taskId.value()));
        verify(taskRepository, times(1)).save(task);
    }

    @Test
    @DisplayName("Should throw exception when completing non-existent task")
    void shouldThrowExceptionWhenCompletingNonExistentTask() {
        // Given
        TaskId taskId = TaskId.generate();
        when(taskRepository.findById(taskId)).thenReturn(Optional.empty());

        // When/Then
        assertThrows(DomainException.class, () -> taskUseCase.completeTask(taskId.value()));
    }

    private Task createTestTask() {
        TaskId taskId = TaskId.generate();
        return new Task(taskId, "Test Task", "Test Description");
    }
}
