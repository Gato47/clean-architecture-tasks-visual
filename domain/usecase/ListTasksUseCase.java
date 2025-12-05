package domain.usecase;

import java.util.List;
import domain.entity.Task;
import domain.repository.TaskRepository;

public class ListTasksUseCase {

    private TaskRepository repository;

    public ListTasksUseCase(TaskRepository repository){
        this.repository = repository;
    }

    public List<Task> execute(){
        return repository.getAll();
    }
}
