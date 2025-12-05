package domain.usecase;

import domain.entity.Task;
import domain.repository.TaskRepository;

public class AddTaskUseCase {

    private TaskRepository repository;

    public AddTaskUseCase(TaskRepository repository){
        this.repository = repository;
    }

    public void execute(Task task){
        repository.add(task);
    }
}
