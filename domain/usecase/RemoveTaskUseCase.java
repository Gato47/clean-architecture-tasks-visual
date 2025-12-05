package domain.usecase;

import domain.repository.TaskRepository;

public class RemoveTaskUseCase {

    private TaskRepository repository;

    public RemoveTaskUseCase(TaskRepository repository){
        this.repository = repository;
    }

    public void execute(String id){
        repository.remove(id);
    }
}
