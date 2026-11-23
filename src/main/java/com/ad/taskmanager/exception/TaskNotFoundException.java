package com.ad.taskmanager.exception;

public class TaskNotFoundException extends TaskException {
    public TaskNotFoundException(Long taskId) {
        super("The task " + taskId + " has not been found");
    }

}
