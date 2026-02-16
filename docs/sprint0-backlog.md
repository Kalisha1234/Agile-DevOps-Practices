# Sprint 0: Project Backlog & Planning

---

## Product Vision

A lightweight, RESTful Task Manager API built with Java and Spring Boot that allows users to create, read, update, and delete tasks — enabling developers to integrate task management capabilities into any frontend or client application with confidence, speed, and reliability.

---

## Definition of Done (DoD)

Every user story must meet ALL of the following before it is considered "Done":

- [ ] Code is written and pushed to the `main` branch on GitHub
- [ ] All acceptance criteria for the story are met
- [ ] Unit or integration tests are written and passing
- [ ] The CI pipeline runs successfully (green build)
- [ ] The endpoint is manually tested (via Postman or curl)
- [ ] Code is clean and follows consistent naming conventions
- [ ] No hardcoded values or sensitive data in the codebase

---

## Product Backlog

### Priority Key
- 🔴 High — Core functionality, must be delivered
- 🟡 Medium — Important but not blocking
- 🟢 Low — Nice to have / enhancement

---

### US-01 — Create a Task
**Priority:** 🔴 High | **Story Points:** 3

**User Story:**
> As a developer using the API, I want to create a new task with a title and description, so that I can track things that need to be done.

**Acceptance Criteria:**
- `POST /tasks` accepts a JSON body with `title` (required) and `description` (optional)
- Returns `201 Created` with the created task object including a generated `id`
- Returns `400 Bad Request` if `title` is missing or empty
- Task is persisted and retrievable after creation

---

### US-02 — Retrieve All Tasks
**Priority:** 🔴 High | **Story Points:** 2

**User Story:**
> As a developer using the API, I want to retrieve a list of all tasks, so that I can display or process all existing tasks.

**Acceptance Criteria:**
- `GET /tasks` returns `200 OK` with a JSON array of all tasks
- Returns an empty array `[]` (not an error) when no tasks exist
- Each task in the list includes `id`, `title`, `description`, and `status`

---

### US-03 — Retrieve a Single Task
**Priority:** 🔴 High | **Story Points:** 2

**User Story:**
> As a developer using the API, I want to retrieve a single task by its ID, so that I can view the full details of a specific task.

**Acceptance Criteria:**
- `GET /tasks/{id}` returns `200 OK` with the task object when found
- Returns `404 Not Found` with a meaningful error message when the ID does not exist
- Response includes all task fields: `id`, `title`, `description`, `status`

---

### US-04 — Update a Task
**Priority:** 🔴 High | **Story Points:** 3

**User Story:**
> As a developer using the API, I want to update an existing task's title, description, or status, so that I can reflect changes in the task's information or progress.

**Acceptance Criteria:**
- `PUT /tasks/{id}` accepts a JSON body with updated fields
- Returns `200 OK` with the updated task object
- Returns `404 Not Found` if the task ID does not exist
- Returns `400 Bad Request` if `title` is provided but empty
- Only provided fields are updated; omitted fields retain their existing values

---

### US-05 — Delete a Task
**Priority:** 🔴 High | **Story Points:** 2

**User Story:**
> As a developer using the API, I want to delete a task by its ID, so that I can remove tasks that are no longer needed.

**Acceptance Criteria:**
- `DELETE /tasks/{id}` returns `204 No Content` on successful deletion
- Returns `404 Not Found` if the task ID does not exist
- The deleted task is no longer returned by `GET /tasks` or `GET /tasks/{id}`

---

### US-06 — Health Check Endpoint
**Priority:** 🟡 Medium | **Story Points:** 1

**User Story:**
> As a DevOps engineer, I want a health check endpoint, so that I can verify the API is running and monitor its availability.

**Acceptance Criteria:**
- `GET /health` returns `200 OK` with a JSON body: `{ "status": "UP" }`
- Endpoint responds without requiring any authentication
- Response time is under 200ms

---

### US-07 — Request Logging / Monitoring
**Priority:** 🟡 Medium | **Story Points:** 2

**User Story:**
> As a developer, I want all incoming API requests to be logged, so that I can monitor usage and debug issues easily.

**Acceptance Criteria:**
- Every request logs: HTTP method, endpoint path, response status code, and timestamp
- Logs are written to the console in a consistent, readable format
- Errors (4xx, 5xx) are logged with additional detail

---

### US-08 — Filter Tasks by Status
**Priority:** 🟢 Low | **Story Points:** 3

**User Story:**
> As a developer using the API, I want to filter tasks by their status (e.g., TODO, IN_PROGRESS, DONE), so that I can retrieve only tasks at a specific stage.

**Acceptance Criteria:**
- `GET /tasks?status=TODO` returns only tasks with status `TODO`
- `GET /tasks?status=DONE` returns only completed tasks
- Returns `400 Bad Request` for an unrecognised status value
- Returns `200 OK` with an empty array if no tasks match the filter

---

## Backlog Summary Table

| Story | Title                    | Priority | Points | Sprint |
|-------|--------------------------|----------|--------|--------|
| US-01 | Create a Task            | 🔴 High  | 3      | Sprint 1 |
| US-02 | Retrieve All Tasks       | 🔴 High  | 2      | Sprint 1 |
| US-03 | Retrieve a Single Task   | 🔴 High  | 2      | Sprint 1 |
| US-04 | Update a Task            | 🔴 High  | 3      | Sprint 2 |
| US-05 | Delete a Task            | 🔴 High  | 2      | Sprint 2 |
| US-06 | Health Check Endpoint    | 🟡 Medium| 1      | Sprint 2 |
| US-07 | Request Logging          | 🟡 Medium| 2      | Sprint 2 |
| US-08 | Filter Tasks by Status   | 🟢 Low   | 3      | Backlog  |

**Total Story Points:** 18
**Sprint 1 Points:** 7
**Sprint 2 Points:** 8

---

## Sprint 1 Plan

**Goal:** Deliver the core read/write functionality of the API — users can create and retrieve tasks.

**Stories in Sprint 1:**
- US-01 — Create a Task (3 pts)
- US-02 — Retrieve All Tasks (2 pts)
- US-03 — Retrieve a Single Task (2 pts)

**Also in Sprint 1 (DevOps setup):**
- Initialize Git repository and push to GitHub
- Set up GitHub Actions CI pipeline
- Write and integrate tests for Sprint 1 stories

**Sprint 1 Total Points:** 7

---

## Sprint 2 Plan

**Goal:** Complete all CRUD operations, add monitoring/logging, and apply Sprint 1 retrospective improvements.

**Stories in Sprint 2:**
- US-04 — Update a Task (3 pts)
- US-05 — Delete a Task (2 pts)
- US-06 — Health Check Endpoint (1 pt)
- US-07 — Request Logging / Monitoring (2 pts)

**Also in Sprint 2:**
- Apply at least 2 process improvements from Sprint 1 Retrospective
- Expand test coverage to cover new endpoints
- Ensure all CI pipeline runs are green

**Sprint 2 Total Points:** 8
