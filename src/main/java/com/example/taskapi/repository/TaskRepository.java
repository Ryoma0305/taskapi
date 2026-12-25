package com.example.taskapi.repository;

import com.example.taskapi.entity.Task;
import org.springframework.data.repository.ListCrudRepository;

public interface TaskRepository extends ListCrudRepository<Task, Long> {

}