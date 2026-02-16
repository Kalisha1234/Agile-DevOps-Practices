# Task Manager API

A lightweight RESTful Task Manager API built with **Java** and **Spring Boot**, developed as part of an Agile & DevOps in Practice assessment. The project demonstrates iterative delivery across two sprints, with a fully automated CI/CD pipeline, integrated testing, and request monitoring.

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 3.2 |
| Database | H2 (in-memory) |
| Build Tool | Maven |
| Testing | JUnit 5 + MockMvc |
| CI/CD | GitHub Actions |
| Version Control | Git / GitHub |

---

## 📦 Project Structure

```
taskmanager/
├── .github/
│   └── workflows/
│       └── main.yml                          # CI/CD pipeline
├── docs/
│   ├── sprint0-backlog.md                    # Backlog, user stories, DoD
│   ├── sprint1-review.md                     # Sprint 1 review
│   ├── sprint1-retrospective.md              # Sprint 1 retrospective
│   ├── sprint2-review.md                     # Sprint 2 review
│   └── sprint2-retrospective.md              # Sprint 2 final retrospective
├── src/
│   ├── main/java/com/example/taskmanager/
│   │   ├── TaskmanagerApplication.java       # Entry point
│   │   ├── Task.java                         # Entity model
│   │   ├── TaskRepository.java               # Data layer
│   │   ├── TaskService.java                  # Business logic
│   │   ├── TaskController.java               # REST endpoints
│   │   ├── HealthController.java             # Health check endpoint
│   │   ├── LoggingInterceptor.java           # Request/response logging
│   │   └── WebConfig.java                    # Interceptor registration
│   ├── main/resources/
│   │   └── application.properties            # App configuration
│   └── test/java/com/example/taskmanager/
│       └── TaskControllerTest.java           # Integration tests (14 tests)
└── pom.xml
```

---

## 🚀 Getting Started

### Prerequisites
- Java 17+
- Maven 3.6+
- Git

### Run Locally

```bash
# Clone the repository
git clone https://github.com/YOUR_USERNAME/taskmanager.git
cd taskmanager/taskmanager

# Run the application
mvn spring-boot:run
```

The API will start at: **http://localhost:8080**

### Run Tests

```bash
mvn test
```

Expected output:
```
Tests run: 14, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

---

## 📡 API Endpoints

### Base URL: `http://localhost:8080`

| Method | Endpoint | Description | Status Code |
|---|---|---|---|
| `POST` | `/tasks` | Create a new task | 201 Created |
| `GET` | `/tasks` | Get all tasks | 200 OK |
| `GET` | `/tasks/{id}` | Get a task by ID | 200 / 404 |
| `PUT` | `/tasks/{id}` | Update a task | 200 / 404 |
| `DELETE` | `/tasks/{id}` | Delete a task | 204 / 404 |
| `GET` | `/health` | API health check | 200 OK |

### Task Status Values
```
TODO | IN_PROGRESS | DONE
```

---

## 📋 Example Requests

### Create a Task
```bash
curl -X POST http://localhost:8080/tasks \
  -H "Content-Type: application/json" \
  -d '{"title": "Buy groceries", "description": "Milk, eggs, bread"}'
```
**Response:**
```json
{
  "id": 1,
  "title": "Buy groceries",
  "description": "Milk, eggs, bread",
  "status": "TODO"
}
```

### Get All Tasks
```bash
curl http://localhost:8080/tasks
```

### Get Task by ID
```bash
curl http://localhost:8080/tasks/1
```

### Update a Task
```bash
curl -X PUT http://localhost:8080/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{"status": "IN_PROGRESS"}'
```

### Delete a Task
```bash
curl -X DELETE http://localhost:8080/tasks/1
```

### Health Check
```bash
curl http://localhost:8080/health
```
**Response:**
```json
{
  "status": "UP",
  "timestamp": "2025-01-15T14:32:07.123",
  "service": "Task Manager API"
}
```

---

## ⚙️ CI/CD Pipeline

The project uses **GitHub Actions** for continuous integration. The pipeline runs automatically on every push to `main` or `feature/*` branches.

### Pipeline Steps
1. ✅ Checkout repository
2. ✅ Set up Java 17 (Temurin)
3. ✅ Build with Maven
4. ✅ Run all tests
5. ✅ Upload test results as artifacts
6. ✅ Package application (JAR)
7. ✅ Upload JAR as artifact

Pipeline configuration: `.github/workflows/main.yml`

---

## 🧪 Testing

Integration tests are written using **JUnit 5** and **Spring MockMvc**.

### Test Coverage

| Test | Story | Description |
|---|---|---|
| `shouldCreateTask` | US-01 | POST creates task and returns 201 |
| `shouldReturn400WhenTitleIsBlank` | US-01 | Validates required title field |
| `shouldCreateTaskWithTitleOnly` | US-01 | Works without description |
| `shouldReturnEmptyListWhenNoTasks` | US-02 | Returns empty array correctly |
| `shouldReturnAllTasks` | US-02 | Returns all tasks in list |
| `shouldReturnTaskById` | US-03 | Returns correct task by ID |
| `shouldReturn404WhenTaskNotFound` | US-03 | Returns 404 for missing ID |
| `shouldUpdateTask` | US-04 | Updates title and status |
| `shouldReturn404OnUpdateWhenTaskNotFound` | US-04 | Returns 404 for missing ID |
| `shouldDeleteTask` | US-05 | Deletes and confirms removal |
| `shouldReturn404OnDeleteWhenTaskNotFound` | US-05 | Returns 404 for missing ID |
| `shouldReturnHealthUp` | US-06 | Health endpoint returns UP |

---

## 📊 Agile Process

This project followed a 3-sprint Agile structure:

### Sprint 0 — Planning
- Defined product vision
- Created and prioritized product backlog (8 user stories)
- Estimated effort using story points
- Established Definition of Done
- Selected stories for Sprint 1

### Sprint 1 — First Increment
- Delivered: US-01 (Create), US-02 (Get All), US-03 (Get by ID)
- Set up GitHub Actions CI pipeline
- Wrote integration tests for all delivered stories
- Conducted Sprint Review and Retrospective

### Sprint 2 — Second Increment
- Applied 3 process improvements from Sprint 1 Retrospective
- Delivered: US-04 (Update), US-05 (Delete), US-06 (Health), US-07 (Logging)
- Added request/response logging and health monitoring
- Conducted final Sprint Review and Retrospective

Full documentation in the `/docs` folder.

---

## 📝 Monitoring & Logging

Every API request is automatically logged via `LoggingInterceptor`:

```
[REQUEST]  POST /tasks — timestamp: 2025-01-15T14:32:05
[RESPONSE] POST /tasks — status: 201 — duration: 45ms ✓

[REQUEST]  GET /tasks/9999 — timestamp: 2025-01-15T14:32:10
[RESPONSE] GET /tasks/9999 — status: 404 — duration: 12ms ⚠️ ERROR
```

---

## 🗄️ Database

The application uses an **H2 in-memory database** for development. Data resets on every restart.

H2 Console (available during development):
```
URL:      http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:taskdb
Username: sa
Password: (leave blank)
```

---

## 👩‍💻 Author

**Bernice Adime Mawuena**
Agile & DevOps in Practice Assessment
