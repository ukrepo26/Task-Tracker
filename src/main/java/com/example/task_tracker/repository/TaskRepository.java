package com.example.task_tracker.repository;

import com.example.task_tracker.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByUsername(String username);
    List<Task> findByUsernameAndPriority(String username, String priority);

}
