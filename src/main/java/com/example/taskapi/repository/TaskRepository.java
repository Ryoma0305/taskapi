package com.example.taskapi.repository;

import com.example.taskapi.entity.Task;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.data.repository.ListPagingAndSortingRepository;

public interface TaskRepository extends ListCrudRepository<Task, Long>,
        ListPagingAndSortingRepository<Task, Long> {

}
