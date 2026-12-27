package com.example.taskapi.entity;

public enum TaskStatus {
    TODO,
    IN_PROGRESS,
    DONE;

    public static TaskStatus from(String value) {
        return valueOf(value);
    }
}
