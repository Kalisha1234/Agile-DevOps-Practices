# Sprint 2 Review

**Sprint Duration:** Week 2
**Sprint Goal:** Complete all CRUD operations, add monitoring and logging, and apply Sprint 1 retrospective improvements.

---

## Process Improvements Applied from Sprint 1 Retrospective

| Improvement | Action Taken |
|---|---|
| ✅ Consistent commit messages | All Sprint 2 commits follow: `Sprint 2 US-XX: <verb> <what>` format |
| ✅ Global exception handler | `@ControllerAdvice` added for consistent error responses |
| ✅ TDD approach | Tests written before implementation code for US-04 and US-05 |

---

## Stories Delivered

| Story | Title                  | Points | Status |
|-------|------------------------|--------|--------|
| US-04 | Update a Task          | 3      | ✅ Done |
| US-05 | Delete a Task          | 2      | ✅ Done |
| US-06 | Health Check Endpoint  | 1      | ✅ Done |
| US-07 | Request Logging        | 2      | ✅ Done |

**Total Story Points Delivered:** 8 / 8 (100%)
**Overall Project Points:** 15 / 15 (100% across both sprints)

---

## What Was Built

### Endpoints Delivered This Sprint

| Method | Endpoint       | Description           | Status Code     |
|--------|---------------|-----------------------|-----------------|
| PUT    | `/tasks/{id}` | Update an existing task | 200 / 404     |
| DELETE | `/tasks/{id}` | Delete a task          | 204 / 404      |
| GET    | `/health`     | API health check       | 200 OK          |

### Technical Achievements
- PUT and DELETE endpoints fully implemented and tested
- Custom `/health` endpoint added returning status, timestamp, and service name
- `LoggingInterceptor` logs every request and response with method, path, status, and duration
- Errors (4xx/5xx) logged with additional warning indicators
- All tests passing — 14 tests total across both sprints
- CI pipeline runs green on every push ✅
- Sprint 1 retrospective improvements all implemented

---

## Demo Evidence

### Endpoint: PUT /tasks/{id}
**Request:**
```bash
curl -X PUT http://localhost:8080/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{"title": "Buy groceries (updated)", "status": "IN_PROGRESS"}'
```
**Response (200 OK):**
```json
{
  "id": 1,
  "title": "Buy groceries (updated)",
  "description": "Milk, eggs, bread",
  "status": "IN_PROGRESS"
}
```

**Not Found case:**
```json
{
  "error": "Task with id 9999 not found"
}
```

---

### Endpoint: DELETE /tasks/{id}
**Request:**
```bash
curl -X DELETE http://localhost:8080/tasks/1
```
**Response:** `204 No Content` (empty body)

**Not Found case (404):**
```json
{
  "error": "Task with id 1 not found"
}
```

---

### Endpoint: GET /health
**Request:**
```bash
curl http://localhost:8080/health
```
**Response (200 OK):**
```json
{
  "status": "UP",
  "timestamp": "2025-01-15T14:32:07.123",
  "service": "Task Manager API"
}
```

---

### Monitoring — Request Logs
Every request is now logged automatically. Sample console output:
```
2025-01-15 14:32:05 [http-nio-8080-exec-1] INFO  LoggingInterceptor - [REQUEST]  POST /tasks — timestamp: 2025-01-15T14:32:05
2025-01-15 14:32:05 [http-nio-8080-exec-1] INFO  LoggingInterceptor - [RESPONSE] POST /tasks — status: 201 — duration: 45ms ✓
2025-01-15 14:32:10 [http-nio-8080-exec-2] INFO  LoggingInterceptor - [REQUEST]  GET /tasks/9999 — timestamp: 2025-01-15T14:32:10
2025-01-15 14:32:10 [http-nio-8080-exec-2] WARN  LoggingInterceptor - [RESPONSE] GET /tasks/9999 — status: 404 — duration: 12ms ⚠️ ERROR
```

---

## Full CRUD Endpoint Summary (Complete Project)

| Method | Endpoint       | US    | Status |
|--------|---------------|-------|--------|
| POST   | `/tasks`      | US-01 | ✅ |
| GET    | `/tasks`      | US-02 | ✅ |
| GET    | `/tasks/{id}` | US-03 | ✅ |
| PUT    | `/tasks/{id}` | US-04 | ✅ |
| DELETE | `/tasks/{id}` | US-05 | ✅ |
| GET    | `/health`     | US-06 | ✅ |

---

## Test Results

- Total tests: 14 integration tests
- All passing ✅
- Tests cover: create, retrieve all, retrieve single, update, delete, health check
- Edge cases covered: blank title, not-found (404), empty list
- *(See screenshots folder for test output)*

---

## Acceptance Criteria Verification

### US-04 ✅
- [x] PUT /tasks/{id} accepts JSON with updated fields
- [x] Returns 200 with updated task
- [x] Returns 404 when task not found
- [x] Partial updates work — omitted fields retain original values

### US-05 ✅
- [x] DELETE /tasks/{id} returns 204 on success
- [x] Returns 404 when task not found
- [x] Deleted task no longer appears in GET /tasks

### US-06 ✅
- [x] GET /health returns 200 with `{ "status": "UP" }`
- [x] No authentication required
- [x] Responds quickly

### US-07 ✅
- [x] All requests logged with method, path, status, timestamp
- [x] Duration included in every log entry
- [x] Errors logged at WARN level with indicator
