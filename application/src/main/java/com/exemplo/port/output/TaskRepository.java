    package com.exemplo.port.output;

    import com.exemplo.entity.Task;
    import com.exemplo.valueobject.TaskId;

    import java.util.List;
    import java.util.Optional;

    public interface TaskRepository {
        Task save(Task task);
        Optional<Task>findById(TaskId id);
        List<Task>findAll();
        void deleteById(TaskId id);
        boolean existsById(TaskId id);
    }
