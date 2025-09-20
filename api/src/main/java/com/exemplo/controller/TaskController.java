package com.exemplo.controller;

import com.exemplo.dto.TaskRequest;
import com.exemplo.dto.TaskResponse;
import com.exemplo.exception.DomainException;
import com.exemplo.port.input.TaskUseCase;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Optional;

public final class TaskController {
    private final TaskUseCase taskUseCase;
    private final ObjectMapper objectMapper;

    public TaskController(TaskUseCase taskUseCase, ObjectMapper objectMapper) {
        this.taskUseCase = taskUseCase;
        this.objectMapper = objectMapper;
    }

    public String createTask(String jsonRequest) {
        try {
            System.out.println("[DEBUG] 1. JSON recebido: " + jsonRequest);
            
            // Testar deserialização JSON
            TaskRequest request = objectMapper.readValue(jsonRequest, TaskRequest.class);
            System.out.println("[DEBUG] 2. TaskRequest criado: " + request);
            
            // Testar use case
            TaskResponse response = taskUseCase.createTask(request);
            System.out.println("[DEBUG] 3. TaskResponse criado: " + response);
            
            // Testar serialização de resposta
            String jsonResponse = objectMapper.writeValueAsString(response);
            System.out.println("[DEBUG] 4. JSON response: " + jsonResponse);
            
            return jsonResponse;
            
        } catch (DomainException e) {
            System.out.println("[ERROR] DomainException: " + e.getMessage());
            e.printStackTrace();
            return createErrorResponse("DOMAIN_ERROR", e.getMessage());
        } catch (com.fasterxml.jackson.core.JsonProcessingException e) {
            System.out.println("[ERROR] JSON Error: " + e.getMessage());
            e.printStackTrace();
            return createErrorResponse("JSON_ERROR", e.getMessage());
        } catch (Exception e) {
            System.out.println("[ERROR] Exception geral: " + e.getClass().getSimpleName());
            System.out.println("[ERROR] Mensagem: " + e.getMessage());
            e.printStackTrace();
            return createErrorResponse("INTERNAL_ERROR", "Failed to create task: " + e.getMessage());
        }
    }

    public String getTask(String taskId) {
        try {
            Optional<TaskResponse> task = taskUseCase.getTask(taskId);
            if (task.isPresent()) {
                return objectMapper.writeValueAsString(task.get());
            } else {
                return createErrorResponse("NOT_FOUND", "Task not found");
            }
        } catch (Exception e) {
            return createErrorResponse("INTERNAL_ERROR", "Failed to get task");
        }
    }

    public String getAllTasks() {
        try {
            List<TaskResponse> tasks = taskUseCase.getAllTasks();
            return objectMapper.writeValueAsString(tasks);
        } catch (Exception e) {
            return createErrorResponse("INTERNAL_ERROR", "Failed to get tasks");
        }
    }

    public String completeTask(String taskId) {
        try {
            taskUseCase.completeTask(taskId);
            return "{\"message\":\"Task completed successfully\"}";
        } catch (DomainException e) {
            return createErrorResponse("DOMAIN_ERROR", e.getMessage());
        } catch (Exception e) {
            return createErrorResponse("INTERNAL_ERROR", "Failed to complete task");
        }
    }

    public String deleteTask(String taskId) {
        try {
            taskUseCase.deleteTask(taskId);
            return "{\"message\":\"Task deleted successfully\"}";
        } catch (DomainException e) {
            return createErrorResponse("DOMAIN_ERROR", e.getMessage());
        } catch (Exception e) {
            return createErrorResponse("INTERNAL_ERROR", "Failed to delete task");
        }
    }

    private String createErrorResponse(String errorCode, String message) {
        return String.format("{\"error\":\"%s\",\"message\":\"%s\"}", errorCode, message);
    }
}
