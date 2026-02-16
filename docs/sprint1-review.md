# Sprint 1 Review

**Sprint Duration:** Week 1
**Sprint Goal:** Deliver core read/write API functionality and establish the DevOps pipeline.

---

## Stories Delivered

| Story | Title                  | Points | Status |
|-------|------------------------|--------|--------|
| US-01 | Create a Task          | 3      | ✅ Done |
| US-02 | Retrieve All Tasks     | 2      | ✅ Done |
| US-03 | Retrieve a Single Task | 2      | ✅ Done |

**Total Story Points Delivered:** 7 / 7 (100%)

---

## What Was Built

### Endpoints Delivered

| Method | Endpoint      | Description              | Status Code |
|--------|--------------|--------------------------|-------------|
| POST   | `/tasks`     | Create a new task        | 201 Created |
| GET    | `/tasks`     | Retrieve all tasks       | 200 OK      |
| GET    | `/tasks/{id}`| Retrieve a task by ID    | 200 / 404   |

### Technical Achievements
- Spring Boot REST API set up and running on port 8080
- H2 in-memory database configured for development
- All three endpoints fully functional and manually tested
- GitHub repository initialized with iterative commit history
- GitHub Actions CI pipeline configured and running on every push
- Integration tests written for all three Sprint 1 endpoints using MockMvc
- All tests passing in the CI pipeline (green build ✅)

---

## Demo Evidence

### Endpoint: POST /tasks
**Request:**
```bash
curl -X POST http://localhost:8080/tasks \
  -H "Content-Type: application/json" \
  -d '{"title": "Buy groceries", "description": "Milk, eggs, bread"}'
```
**Response (201 Created):**
```json
{
  "id": 1,
  "title": "Buy groceries",
  "description": "Milk, eggs, bread",
  "status": "TODO"
}
```

### Endpoint: GET /tasks
**Request:**
```bash
curl http://localhost:8080/tasks
```
**Response (200 OK):**
```json
[
  {
    "id": 1,
    "title": "Buy groceries",
    "description": "Milk, eggs, bread",
    "status": "TODO"
  }
]
```

### Endpoint: GET /tasks/{id}
**Request:**
```bash
curl http://localhost:8080/tasks/1
```
**Response (200 OK):**
```json
{
  "id": 1,
  "title": "Buy groceries",
  "description": "Milk, eggs, bread",
  "status": "TODO"
}
```

**Not Found case:**
```bash
curl http://localhost:8080/tasks/9999
```
**Response (404 Not Found):**
```json
{
  "error": "Task with id 9999 not found"
}
```

---

## CI Pipeline Evidence

- Pipeline file: `.github/workflows/main.yml`
- Pipeline runs on every push to `main` and `feature/*` branches
- Steps: Checkout → Set up Java 17 → Build → Test → Package → Upload artifacts
- All pipeline runs passed ✅
- *(See screenshots folder for pipeline run evidence)*

---

## Test Results

- Test file: `src/test/java/com/example/taskmanager/TaskControllerTest.java`
- Tests written: 9 integration tests covering all Sprint 1 stories
- All tests passing: ✅
- *(See screenshots folder for test output)*

---

## Acceptance Criteria Verification

### US-01 ✅
- [x] POST /tasks accepts JSON with title and description
- [x] Returns 201 with generated id
- [x] Returns 400 when title is blank
- [x] Task persists and is retrievable

### US-02 ✅
- [x] GET /tasks returns 200 with array
- [x] Returns empty array when no tasks exist
- [x] Each task includes id, title, description, status

### US-03 ✅
- [x] GET /tasks/{id} returns 200 with task when found
- [x] Returns 404 with error message when not found
- [x] Response includes all task fields

---

## What Went Well
- Sprint 1 stories were all delivered on time
- CI pipeline was straightforward to set up with GitHub Actions
- H2 in-memory database made local development fast with no setup overhead
- Test coverage was solid from the start

## What Could Be Improved
*(See Sprint 1 Retrospective document for details)*
