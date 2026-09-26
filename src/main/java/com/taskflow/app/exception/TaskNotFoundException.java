package com.taskflow.app.exception;

public class TaskNotFoundException extends RuntimeException {

    public TaskNotFoundException(Long id) {
        super("Задача не найдена с id: " + id);
    }
}
