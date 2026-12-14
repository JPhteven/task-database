package de.heuer.taskdatabase;

import de.heuer.taskdatabase.task.Task;
import de.heuer.taskdatabase.task.TaskRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Optional;

@SpringBootApplication
public class TaskDatabaseApplication {

    public static void main(String[] args) {
        SpringApplication.run(TaskDatabaseApplication.class, args);
    }

    @Bean
    public CommandLineRunner test(TaskRepository taskRepository){
        return _ -> {
            Optional<Task> task = taskRepository.findByProjektAndKennung("TEST", "T-0001");
            task.orElseGet(() -> taskRepository.save(new Task("TEST", "T-0001", "Test-Task")));
        };
    }
}
