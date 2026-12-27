package com.example.taskapi.entity;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("tasks")
public record Task(
        @Id
        Long id,
        String content,
        TaskStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {

    public static Task create(String content, TaskStatus status) {
        LocalDateTime now = now();
        return new Task(null, content, status, now, now);
    }

    public Task update(String content, TaskStatus status) {
        return new Task(this.id, content, status, this.createdAt, now());
    }

    // DBのTIMESTAMPはマイクロ秒精度なので、それに合わせて切り捨てる
    private static LocalDateTime now() {
        return LocalDateTime.now().truncatedTo(ChronoUnit.MICROS);
    }
}
