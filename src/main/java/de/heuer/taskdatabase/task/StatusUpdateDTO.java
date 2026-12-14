package de.heuer.taskdatabase.task;

import jakarta.validation.constraints.NotBlank;

public record StatusUpdateDTO(@NotBlank  Status status) {

}
