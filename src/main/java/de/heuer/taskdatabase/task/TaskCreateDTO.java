package de.heuer.taskdatabase.task;

import jakarta.validation.constraints.*;

public record TaskCreateDTO(@Size(min = 1, max = 120) String titel, @NotBlank String beschreibung, @Min(1) @Max(5) Short prioritaet) {

}
