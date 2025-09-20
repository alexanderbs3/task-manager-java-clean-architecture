package com.exemplo.port.input;

import com.exemplo.dto.TaskRequest;
import com.exemplo.dto.TaskResponse;
import com.exemplo.entity.Task;

import java.util.List;
import java.util.Optional;

public interface TaskUseCase {
    TaskResponse createTask(TaskRequest request);
    Optional<TaskResponse> getTask(String taskId);
    List<TaskResponse> getAllTasks();
    void completeTask(String taskId);
    void deleteTask(String taskId);

}
