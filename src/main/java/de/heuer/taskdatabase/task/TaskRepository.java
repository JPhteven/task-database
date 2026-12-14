package de.heuer.taskdatabase.task;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByProjekt(String projekt);

    Optional<Task> findByProjektAndKennung(String projekt, String kennung);

    long countByProjekt(String projekt);
}
