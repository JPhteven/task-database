package de.heuer.taskdatabase.task;

import java.time.Instant;

public record TaskResponseDTO(String projekt, String kennung, String titel, String beschreibung, Short prioritaet, Status status, Instant erstelltAm) {

    static TaskResponseDTO fromTask(Task task) {
        return new TaskResponseDTO(task.getProjekt(), task.getKennung(), task.getTitel(), task.getBeschreibung(), task.getPrioritaet(), task.getStatus(), task.getErstelltAm());
    }
}
