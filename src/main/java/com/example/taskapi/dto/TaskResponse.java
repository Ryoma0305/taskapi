package com.example.taskapi.dto;

import com.example.taskapi.entity.Task;
import com.example.taskapi.entity.TaskStatus;
import java.time.LocalDateTime;

public record TaskResponse(
        Long id,
        String content,
        TaskStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {

    public static TaskResponse from(Task task) {
        return new TaskResponse(
                task.id(),
                task.content(),
                task.status(),
                task.createdAt(),
                task.updatedAt()
        );
    }
}
