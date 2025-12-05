package domain.repository;

import java.util.List;
import domain.entity.Task;

public interface TaskRepository {
    void add(Task task);
    void remove(String id);
    List<Task> getAll();
}
