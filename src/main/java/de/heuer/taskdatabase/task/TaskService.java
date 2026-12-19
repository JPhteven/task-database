package de.heuer.taskdatabase.task;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;


    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }


    @Transactional(readOnly = true)
    public List<Task> getAllProjectTasks(String project) {
        return taskRepository.findByProjekt(project);
    }


    @Transactional(readOnly = true)
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }


    @Transactional(readOnly = true)
    public Task getTaskByIdentifier(String project, String identifier) {
        return taskRepository.findByProjektAndKennung(project, identifier)
                .orElseThrow(() -> new TaskNotFoundException(project, identifier));
    }


    private String createTaskIdentifier(String project) {
        long nextTaskIdentifierNumber = taskRepository.countByProjekt(project) + 1;
        return "T-%04d".formatted(nextTaskIdentifierNumber);
    }


    @Transactional
    public Task createNewTask(String project, String title, String description, Short priority) {
        Task task = new Task(project, createTaskIdentifier(project), description);

        task.setTitel(title);
        if (priority != null){
            task.setPrioritaet(priority);
        }

        return taskRepository.save(task);
    }


    @Transactional
    public Task setState(String project, String identifier, Status status) {
        Task task = getTaskByIdentifier(project, identifier);
        task.setStatus(status);

        return task;
    }

}
