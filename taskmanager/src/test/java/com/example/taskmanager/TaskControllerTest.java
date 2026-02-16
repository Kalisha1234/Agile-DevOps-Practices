package com.example.taskmanager;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        // Clean database before each test for isolation
        taskRepository.deleteAll();
    }


    @Test
    @DisplayName("US-01: POST /tasks — should create task and return 201")
    void shouldCreateTask() throws Exception {
        Task task = new Task("Buy groceries", "Milk, eggs, bread");

        mockMvc.perform(post("/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(task)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.title").value("Buy groceries"))
                .andExpect(jsonPath("$.description").value("Milk, eggs, bread"))
                .andExpect(jsonPath("$.status").value("Wrong")); //This will fail, should be "TODO" but we want to see the logging of the error in the interceptor
    }

    @Test
    @DisplayName("US-01: POST /tasks — should return 400 when title is blank")
    void shouldReturn400WhenTitleIsBlank() throws Exception {
        Task task = new Task();
        task.setTitle("");

        mockMvc.perform(post("/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(task)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("US-01: POST /tasks — should create task with only title (no description)")
    void shouldCreateTaskWithTitleOnly() throws Exception {
        Task task = new Task();
        task.setTitle("Minimal task");

        mockMvc.perform(post("/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(task)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("Minimal task"))
                .andExpect(jsonPath("$.description").isEmpty());
    }


    @Test
    @DisplayName("US-02: GET /tasks — should return empty list when no tasks exist")
    void shouldReturnEmptyListWhenNoTasks() throws Exception {
        mockMvc.perform(get("/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));
    }

    @Test
    @DisplayName("US-02: GET /tasks — should return all tasks")
    void shouldReturnAllTasks() throws Exception {
        taskRepository.save(new Task("Task One", "First task"));
        taskRepository.save(new Task("Task Two", "Second task"));

        mockMvc.perform(get("/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].title").value("Task One"))
                .andExpect(jsonPath("$[1].title").value("Task Two"));
    }


    @Test
    @DisplayName("US-03: GET /tasks/{id} — should return task when found")
    void shouldReturnTaskById() throws Exception {
        Task saved = taskRepository.save(new Task("Find this task", "Test description"));

        mockMvc.perform(get("/tasks/" + saved.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(saved.getId()))
                .andExpect(jsonPath("$.title").value("Find this task"));
    }

    @Test
    @DisplayName("US-03: GET /tasks/{id} — should return 404 when task not found")
    void shouldReturn404WhenTaskNotFound() throws Exception {
        mockMvc.perform(get("/tasks/9999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value(containsString("not found")));
    }


    @Test
    @DisplayName("US-04: PUT /tasks/{id} — should update task title and status")
    void shouldUpdateTask() throws Exception {
        Task saved = taskRepository.save(new Task("Old title", "Old description"));

        Task update = new Task();
        update.setTitle("New title");
        update.setStatus(Task.TaskStatus.IN_PROGRESS);

        mockMvc.perform(put("/tasks/" + saved.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(update)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("New title"))
                .andExpect(jsonPath("$.status").value("IN_PROGRESS"));
    }

    @Test
    @DisplayName("US-04: PUT /tasks/{id} — should return 404 for non-existent task")
    void shouldReturn404OnUpdateWhenTaskNotFound() throws Exception {
        Task update = new Task();
        update.setTitle("Updated title");

        mockMvc.perform(put("/tasks/9999")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(update)))
                .andExpect(status().isNotFound());
    }


    @Test
    @DisplayName("US-05: DELETE /tasks/{id} — should delete task and return 204")
    void shouldDeleteTask() throws Exception {
        Task saved = taskRepository.save(new Task("Task to delete", null));

        mockMvc.perform(delete("/tasks/" + saved.getId()))
                .andExpect(status().isNoContent());

        // Verify it's gone
        mockMvc.perform(get("/tasks/" + saved.getId()))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("US-05: DELETE /tasks/{id} — should return 404 for non-existent task")
    void shouldReturn404OnDeleteWhenTaskNotFound() throws Exception {
        mockMvc.perform(delete("/tasks/9999"))
                .andExpect(status().isNotFound());
    }


    @Test
    @DisplayName("US-06: GET /health — should return status UP")
    void shouldReturnHealthUp() throws Exception {
        mockMvc.perform(get("/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"))
                .andExpect(jsonPath("$.service").value("Task Manager API"));
    }
}
