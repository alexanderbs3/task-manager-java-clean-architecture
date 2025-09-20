package com.exemplo.dto;

import com.exemplo.valueobject.TaskStatus;

import java.time.LocalDateTime;

public record TaskResponse(String id,
                           String title,
                           String description,
                           TaskStatus status, // ADICIONADO: estava faltando
                           LocalDateTime createdAt,
                           LocalDateTime updatedAt // CORRIGIDO: era "updateAt"
) {}