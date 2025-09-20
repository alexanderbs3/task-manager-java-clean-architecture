package com.exemplo.usecase;

import com.exemplo.dto.TaskRequest;
import com.exemplo.dto.TaskResponse;
import com.exemplo.entity.Task;
import com.exemplo.exception.DomainException;
import com.exemplo.port.input.TaskUseCase;
import com.exemplo.port.output.TaskRepository;
import com.exemplo.valueobject.TaskId;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

public final class TaskUseCaseImpl implements TaskUseCase {
    private final TaskRepository taskRepository;

    public TaskUseCaseImpl(TaskRepository taskRepository) {
        this.taskRepository = Objects.requireNonNull(taskRepository, "TaskRepository cannot be null");
    }

    @Override
    public TaskResponse createTask(TaskRequest request) {
        var taskId = TaskId.generate();
        var task = new Task(taskId, request.title(), request.description());
        var savedTask = taskRepository.save(task);

        return mapToResponse(savedTask);
    }

    @Override
    public Optional<TaskResponse> getTask(String taskId) {
        return taskRepository.findById(TaskId.of(taskId))
                .map(this::mapToResponse);
    }

    @Override
    public List<TaskResponse> getAllTasks() { // CORRIGIDO: removido método duplicado
        return taskRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public void completeTask(String taskId) {
        var id = TaskId.of(taskId);
        var task = taskRepository.findById(id)
                .orElseThrow(() -> new DomainException("Task not found: " + taskId));

        task.complete();
        taskRepository.save(task);
    }

    @Override
    public void deleteTask(String taskId) {
        var id = TaskId.of(taskId);
        if (!taskRepository.existsById(id)) {
            throw new DomainException("Task not found: " + taskId);
        }
        taskRepository.deleteById(id);
    }

    private TaskResponse mapToResponse(Task task) {
        return new TaskResponse(
                task.getId().value(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getCreatedAt(),
                task.getUpdatedAt()
        );
    }
}
