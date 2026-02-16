package com.example.taskmanager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private static final Logger logger = LoggerFactory.getLogger(TaskService.class);

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Task createTask(Task task) {
        logger.info("Creating new task with title: '{}'", task.getTitle());
        Task saved = taskRepository.save(task);
        logger.info("Task created successfully with id: {}", saved.getId());
        return saved;
    }

    public List<Task> getAllTasks() {
        logger.info("Fetching all tasks");
        List<Task> tasks = taskRepository.findAll();
        logger.info("Found {} task(s)", tasks.size());
        return tasks;
    }

    public List<Task> getTasksByStatus(Task.TaskStatus status) {
        logger.info("Fetching tasks with status: {}", status);
        List<Task> tasks = taskRepository.findByStatus(status);
        logger.info("Found {} task(s) with status: {}", tasks.size(), status);
        return tasks;
    }

    public Optional<Task> getTaskById(Long id) {
        logger.info("Fetching task with id: {}", id);
        Optional<Task> task = taskRepository.findById(id);
        if (task.isEmpty()) {
            logger.warn("Task with id {} not found", id);
        }
        return task;
    }

    public Optional<Task> updateTask(Long id, Task updatedTask) {
        logger.info("Attempting to update task with id: {}", id);
        return taskRepository.findById(id).map(existing -> {
            if (updatedTask.getTitle() != null && !updatedTask.getTitle().isBlank()) {
                existing.setTitle(updatedTask.getTitle());
            }
            if (updatedTask.getDescription() != null) {
                existing.setDescription(updatedTask.getDescription());
            }
            if (updatedTask.getStatus() != null) {
                existing.setStatus(updatedTask.getStatus());
            }
            Task saved = taskRepository.save(existing);
            logger.info("Task with id {} updated successfully", id);
            return saved;
        });
    }

    public boolean deleteTask(Long id) {
        logger.info("Attempting to delete task with id: {}", id);
        if (taskRepository.existsById(id)) {
            taskRepository.deleteById(id);
            logger.info("Task with id {} deleted successfully", id);
            return true;
        }
        logger.warn("Cannot delete — task with id {} not found", id);
        return false;
    }
}
