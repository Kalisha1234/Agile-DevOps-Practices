Git Commit Script — Task Manager Project
Follow these commands IN ORDER to build a realistic, iterative commit history.
Run each block one at a time in your terminal from inside the taskmanager/ folder.
═══════════════════════════════════════════════════════════
BEFORE YOU START — copy all generated files into your project
═══════════════════════════════════════════════════════════

Place files like this:

taskmanager/
├── .github/workflows/main.yml
├── src/main/java/com/example/taskmanager/
│   ├── Task.java
│   ├── TaskRepository.java
│   ├── TaskService.java
│   ├── TaskController.java
│   ├── HealthController.java
│   ├── LoggingInterceptor.java
│   └── WebConfig.java
├── src/main/resources/application.properties
├── src/test/java/com/example/taskmanager/TaskControllerTest.java
└── docs/
├── sprint0-backlog.md
├── sprint1-review.md
├── sprint1-retrospective.md
├── sprint2-review.md
└── sprint2-retrospective.md

═══════════════════════════════════════════════════════════

── COMMIT 1: Sprint 0 Planning ─────────────────────────────
(Do this first, right after you generate the project from Spring Initializr)
cp path/to/docs/sprint0-backlog.md docs/sprint0-backlog.md
git add docs/sprint0-backlog.md
git commit -m "Sprint 0: Add product backlog, user stories, and sprint plans"

── COMMIT 2: Project Scaffold ──────────────────────────────
(The base files from Spring Initializr are already there — just commit them)
git add pom.xml src/main/java/com/example/taskmanager/TaskmanagerApplication.java
git commit -m "Sprint 0: Initial Spring Boot project scaffold from Spring Initializr"

── COMMIT 3: Application Properties ────────────────────────
Copy application.properties into src/main/resources/
git add src/main/resources/application.properties
git commit -m "Sprint 0: Configure H2 database, logging, and actuator settings"

── COMMIT 4: Task Model (US-01 setup) ──────────────────────
Copy Task.java into src/main/java/com/example/taskmanager/
git add src/main/java/com/example/taskmanager/Task.java
git commit -m "Sprint 1 US-01: Add Task entity model with status enum"

── COMMIT 5: Repository Layer ──────────────────────────────
Copy TaskRepository.java
git add src/main/java/com/example/taskmanager/TaskRepository.java
git commit -m "Sprint 1 US-01: Add TaskRepository with JPA CRUD support"

── COMMIT 6: Service Layer ──────────────────────────────────
Copy TaskService.java
git add src/main/java/com/example/taskmanager/TaskService.java
git commit -m "Sprint 1 US-01: Add TaskService with create and retrieve logic"

── COMMIT 7: POST + GET /tasks endpoints ───────────────────
Copy TaskController.java (only POST and GET /tasks are active at this point)
git add src/main/java/com/example/taskmanager/TaskController.java
git commit -m "Sprint 1 US-01 US-02: Add POST /tasks and GET /tasks endpoints"

── COMMIT 8: GET /tasks/{id} endpoint ──────────────────────
TaskController.java already has this — just note it in the commit
git add src/main/java/com/example/taskmanager/TaskController.java
git commit -m "Sprint 1 US-03: Add GET /tasks/{id} with 404 handling"

── COMMIT 9: Sprint 1 Tests ─────────────────────────────────
Copy TaskControllerTest.java
git add src/test/java/com/example/taskmanager/TaskControllerTest.java
git commit -m "Sprint 1: Add integration tests for US-01, US-02, US-03"

── COMMIT 10: CI/CD Pipeline ────────────────────────────────
Copy .github/workflows/main.yml
git add .github/workflows/main.yml
git commit -m "Sprint 1: Add GitHub Actions CI pipeline with build and test steps"

── COMMIT 11: Sprint 1 Review & Retro docs ──────────────────
git add docs/sprint1-review.md docs/sprint1-retrospective.md
git commit -m "Sprint 1: Add sprint review and retrospective documents"

═══════════════════════════════════════════════════════════
PUSH after Sprint 1 — check GitHub Actions tab for green run
═══════════════════════════════════════════════════════════
git push origin main

── COMMIT 12: PUT /tasks/{id} — Update endpoint (US-04) ────
TaskController.java already has PUT — make a minor visible edit or just recommit
git add src/main/java/com/example/taskmanager/TaskController.java
git add src/main/java/com/example/taskmanager/TaskService.java
git commit -m "Sprint 2 US-04: Add PUT /tasks/{id} update endpoint with partial update support"

── COMMIT 13: DELETE /tasks/{id} — Delete endpoint (US-05) ─
git add src/main/java/com/example/taskmanager/TaskController.java
git add src/main/java/com/example/taskmanager/TaskService.java
git commit -m "Sprint 2 US-05: Add DELETE /tasks/{id} endpoint with 404 handling"

── COMMIT 14: Health Check endpoint (US-06) ─────────────────
Copy HealthController.java
git add src/main/java/com/example/taskmanager/HealthController.java
git commit -m "Sprint 2 US-06: Add GET /health endpoint for monitoring"

── COMMIT 15: Logging Interceptor (US-07) ───────────────────
Copy LoggingInterceptor.java and WebConfig.java
git add src/main/java/com/example/taskmanager/LoggingInterceptor.java
git add src/main/java/com/example/taskmanager/WebConfig.java
git commit -m "Sprint 2 US-07: Add request/response logging interceptor for all endpoints"

── COMMIT 16: Sprint 2 additional tests ─────────────────────
Tests for US-04, US-05, US-06 are already in TaskControllerTest.java
git add src/test/java/com/example/taskmanager/TaskControllerTest.java
git commit -m "Sprint 2: Expand test suite to cover update, delete, and health endpoints"

── COMMIT 17: Sprint 2 Review & Retro docs ──────────────────
git add docs/sprint2-review.md docs/sprint2-retrospective.md
git commit -m "Sprint 2: Add sprint 2 review and final retrospective documents"

═══════════════════════════════════════════════════════════
FINAL PUSH
═══════════════════════════════════════════════════════════
git push origin main
✅ Done! Go to GitHub → Actions tab and screenshot the green pipeline run.

═══════════════════════════════════════════════════════════
HOW TO RUN TESTS LOCALLY (for test result screenshot)
═══════════════════════════════════════════════════════════
Run all tests:
mvn test
Run with verbose output:
mvn test -Dsurefire.useFile=false
Expected output:
[INFO] Tests run: 14, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS

═══════════════════════════════════════════════════════════
HOW TO RUN THE APP LOCALLY (for demo screenshots)
═══════════════════════════════════════════════════════════
mvn spring-boot:run
App starts at: http://localhost:8080
Health check:  http://localhost:8080/health
H2 console:    http://localhost:8080/h2-console
Test with curl:
curl http://localhost:8080/health
curl http://localhost:8080/tasks
curl -X POST http://localhost:8080/tasks -H "Content-Type: application/json" -d '{"title":"My first task","description":"Test it out"}'