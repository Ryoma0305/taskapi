package com.example.taskapi.exception;

public class TaskNotFoundException extends RuntimeException {

    public TaskNotFoundException() {
        super("指定されたタスクが見つかりません");
    }
}
