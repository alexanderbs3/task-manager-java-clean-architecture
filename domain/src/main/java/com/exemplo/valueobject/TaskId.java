package com.exemplo.valueobject;

import java.util.Objects;
import java.util.UUID;

public final class TaskId {
    private final String value;

    private TaskId(String value) {
        this.value = Objects.requireNonNull(value, "TaskId cannot be null");
    }

    public static TaskId generate() {
        return new TaskId(UUID.randomUUID().toString());
    }

    public static TaskId of(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("TaskId cannot be empty");
        }
        return new TaskId(value.trim());
    }

    public String value() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TaskId taskId = (TaskId) o;
        return Objects.equals(value, taskId.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return value;
    }
}