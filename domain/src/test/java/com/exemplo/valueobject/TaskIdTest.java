package com.exemplo.valueobject;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

class TaskIdTest {

    @Test
    @DisplayName("Should generate valid TaskId")
    void shouldGenerateValidTaskId() {
        TaskId taskId = TaskId.generate();
        assertAll(
            () -> assertNotNull(taskId),
            () -> assertNotNull(taskId.value()),
            () -> assertFalse(taskId.value().isEmpty())
        );
    }

    @Test
    @DisplayName("Should create TaskId from string")
    void shouldCreateTaskIdFromString() {
        String value = "test-task-id";
        TaskId taskId = TaskId.of(value);
        assertEquals(value, taskId.value());
    }

    @Test
    @DisplayName("Should throw exception for null value")
    void shouldThrowExceptionForNullValue() {
        assertThrows(IllegalArgumentException.class, () -> TaskId.of(null));
    }

    @Test
    @DisplayName("Should throw exception for empty value")
    void shouldThrowExceptionForEmptyValue() {
        assertThrows(IllegalArgumentException.class, () -> TaskId.of(""));
    }

    @Test
    @DisplayName("Should be equal when same value")  
    void shouldBeEqualWhenSameValue() {
        String value = "same-id";
        TaskId taskId1 = TaskId.of(value);
        TaskId taskId2 = TaskId.of(value);
        assertEquals(taskId1, taskId2);
        assertEquals(taskId1.hashCode(), taskId2.hashCode());
    }
}
