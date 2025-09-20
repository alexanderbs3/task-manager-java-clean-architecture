package com.exemplo.dto;

public record TaskRequest(String title,String description) {
    public TaskRequest{
        if (title == null || title.trim().isEmpty() ){
            throw new IllegalArgumentException("Title cannot be empty");
        }
    }
}
