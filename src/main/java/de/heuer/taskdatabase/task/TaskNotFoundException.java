package de.heuer.taskdatabase.task;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class TaskNotFoundException extends RuntimeException{

    private final String project;
    private final String identifier;

    public TaskNotFoundException(String project, String identifier) {
        super("Task not found for project: " + project + " and identifier: " + identifier);
        this.project = project;
        this.identifier = identifier;
    }

    public String getProject() {
        return project;
    }

    public String getIdentifier() {
        return identifier;
    }
}
