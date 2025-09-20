package com.exemplo.repository;

import com.exemplo.entity.Task;
import com.exemplo.port.output.TaskRepository;
import com.exemplo.valueobject.TaskId;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public final class InMemoryTaskRepository implements TaskRepository {

    private final ConcurrentMap<TaskId, Task> tasks = new ConcurrentHashMap<>();

    @Override
    public Task save(Task task) {
        tasks.put(task.getId(), task);
        return task;
    }

    @Override
    public Optional<Task> findById(TaskId id) {
        return Optional.ofNullable(tasks.get(id));
    }

    @Override
    public List<Task> findAll() {
        return List.copyOf(tasks.values());
    }

    @Override
    public void deleteById(TaskId id) {
        tasks.remove(id);
    }

    @Override
    public boolean existsById(TaskId id) {
        return tasks.containsKey(id);
    }
}