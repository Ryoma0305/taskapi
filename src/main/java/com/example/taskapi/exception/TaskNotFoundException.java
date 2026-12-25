package com.example.taskapi.exception;

public class TaskNotFoundException extends RuntimeException {

    public TaskNotFoundException(Long id) {
        super("指定したタスクが存在しません。id=" + id);
    }
}