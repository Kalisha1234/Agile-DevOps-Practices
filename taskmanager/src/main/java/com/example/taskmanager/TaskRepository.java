package com.example.taskmanager;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    // Finds all tasks matching a given status (used for US-08 filter feature)
    List<Task> findByStatus(Task.TaskStatus status);
}
