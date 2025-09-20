package com.exemplo.taskmanager.launcher.config;

import com.exemplo.controller.TaskController;
import com.exemplo.port.input.TaskUseCase;
import com.exemplo.port.output.TaskRepository;
import com.exemplo.usecase.TaskUseCaseImpl;
import com.exemplo.repository.InMemoryTaskRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

public final class DependencyInjection {
    
    private static DependencyInjection instance;
    
    private final TaskRepository taskRepository;
    private final TaskUseCase taskUseCase;
    private final TaskController taskController;
    private final ObjectMapper objectMapper;
    
    private DependencyInjection() {
        this.objectMapper = createObjectMapper();
        this.taskRepository = new InMemoryTaskRepository();
        this.taskUseCase = new TaskUseCaseImpl(taskRepository);
        this.taskController = new TaskController(taskUseCase, objectMapper);
    }
    
    public static DependencyInjection getInstance() {
        if (instance == null) {
            instance = new DependencyInjection();
        }
        return instance;
    }
    
    public TaskController getTaskController() {
        return taskController;
    }
    
    public TaskUseCase getTaskUseCase() {
        return taskUseCase;
    }
    
    private ObjectMapper createObjectMapper() {
        ObjectMapper mapper = new ObjectMapper();
        
        // Registrar JavaTimeModule para suporte a LocalDateTime
        mapper.registerModule(new JavaTimeModule());
        
        // Desabilitar escrita de datas como timestamps
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        
        return mapper;
    }
}
