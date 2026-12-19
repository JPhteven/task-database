package de.heuer.taskdatabase.task;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@Valid
@RequestMapping("/projekte/{projekt}/tasks")
public class TaskController {


    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }


    @GetMapping("/{kennung}")
    public TaskResponseDTO getTask(@PathVariable String projekt, @PathVariable String kennung) {
        Task task = taskService.getTaskByIdentifier(projekt, kennung);
        return TaskResponseDTO.fromTask(task);
    }


    @GetMapping
    public List<TaskResponseDTO> getTasks(@PathVariable String projekt) {
        List<Task> projectTasks = taskService.getAllProjectTasks(projekt);
        return projectTasks.stream()
                .map(TaskResponseDTO::fromTask)
                .toList();
    }


    @PutMapping("/{kennung}/status")
    public TaskResponseDTO updateTaskState(@PathVariable String projekt, @PathVariable String kennung, @RequestBody StatusUpdateDTO body) {
        Task task = taskService.setState(projekt, kennung, body.status());
        return TaskResponseDTO.fromTask(task);
    }


    @PostMapping
    public ResponseEntity<TaskResponseDTO> createTask(@PathVariable String projekt, @Valid @RequestBody TaskCreateDTO body){
        Task newTask = taskService.createNewTask(projekt, body.titel(), body.beschreibung(), body.prioritaet());
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{kennung}").buildAndExpand(newTask.getKennung()).toUri();
        return ResponseEntity.created(location)
                .body(TaskResponseDTO.fromTask(newTask));
    }
}
