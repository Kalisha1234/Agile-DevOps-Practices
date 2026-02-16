package com.example.taskmanager;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private static final Logger logger = LoggerFactory.getLogger(TaskController.class);

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public ResponseEntity<Task> createTask(@Valid @RequestBody Task task) {
        logger.info("POST /tasks — Creating task");
        Task created = taskService.createTask(task);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // Also supports ?status=TODO filtering (US-08)
    @GetMapping
    public ResponseEntity<?> getAllTasks(
            @RequestParam(required = false) String status) {

        if (status != null) {
            try {
                Task.TaskStatus taskStatus = Task.TaskStatus.valueOf(status.toUpperCase());
                logger.info("GET /tasks?status={} — Filtering tasks", status);
                List<Task> filtered = taskService.getTasksByStatus(taskStatus);
                return ResponseEntity.ok(filtered);
            } catch (IllegalArgumentException e) {
                logger.warn("GET /tasks?status={} — Invalid status value", status);
                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST)
                        .body(Map.of("error", "Invalid status. Valid values: TODO, IN_PROGRESS, DONE"));
            }
        }

        logger.info("GET /tasks — Fetching all tasks");
        return ResponseEntity.ok(taskService.getAllTasks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getTaskById(@PathVariable Long id) {
        logger.info("GET /tasks/{} — Fetching task", id);
        Optional<Task> task = taskService.getTaskById(id);
        if (task.isPresent()) {
            return ResponseEntity.ok(task.get());
        }
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Task with id " + id + " not found"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateTask(
            @PathVariable Long id,
            @RequestBody Task updatedTask) {

        logger.info("PUT /tasks/{} — Updating task", id);
        Optional<Task> result = taskService.updateTask(id, updatedTask);
        if (result.isPresent()) {
            return ResponseEntity.ok(result.get());
        }
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Task with id " + id + " not found"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTask(@PathVariable Long id) {
        logger.info("DELETE /tasks/{} — Deleting task", id);
        boolean deleted = taskService.deleteTask(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Task with id " + id + " not found"));
    }
}
