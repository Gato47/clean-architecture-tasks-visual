package data;

import java.util.ArrayList;
import java.util.List;
import domain.entity.Task;
import domain.repository.TaskRepository;

public class InMemoryTaskRepository implements TaskRepository {

    private List<Task> tasks = new ArrayList<>();

    @Override
    public void add(Task task){
        tasks.add(task);
    }

    @Override
    public void remove(String id){
        tasks.removeIf(t -> t.getId().equals(id));
    }

    @Override
    public List<Task> getAll(){
        return tasks;
    }
}
