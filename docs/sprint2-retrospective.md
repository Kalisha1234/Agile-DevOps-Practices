# Sprint 2 Final Retrospective

**Date:** End of Sprint 2
**Format:** Individual reflection

---

## Did We Apply Sprint 1 Improvements?

| Improvement Planned | Applied? | Evidence |
|---|---|---|
| Consistent commit message format | ✅ Yes | All Sprint 2 commits follow `Sprint 2 US-XX: <verb> <what>` |
| Global exception handler | ✅ Yes | `@ControllerAdvice` added; all error responses are consistent JSON |
| TDD — write tests before code | ✅ Yes | Tests for US-04 and US-05 written before implementation |

All three improvements were successfully applied. The commit history is noticeably cleaner in Sprint 2, and the error handling is consistent across all endpoints.

---

## What Went Well in Sprint 2 ✅

**1. TDD Made the Endpoints More Predictable**
Writing the failing tests for US-04 and US-05 before writing the controller code made the expected behaviour crystal clear before a single line of implementation was written. Two edge cases (partial update and 404 on delete) were identified from the tests before the code was even started.

**2. The Logging Interceptor Added Instant Visibility**
Once `LoggingInterceptor` was wired in, every request and response appeared in the console automatically. This would make debugging in a real environment much faster — no need to add individual print statements to controllers.

**3. The Global Exception Handler Cleaned Up the Controllers**
Moving error formatting into a `@ControllerAdvice` class kept the controllers focused on business logic only. The controllers became noticeably shorter and easier to read.

**4. 100% of Planned Stories Delivered Across Both Sprints**
All 7 backlog items planned across Sprint 1 and Sprint 2 were delivered and verified. No scope was dropped.

---

## What Could Have Gone Better ⚠️

**1. H2 In-Memory Database Means No Data Persistence**
Every time the application restarts, all task data is lost. For a real product, this would be replaced with a persistent database (PostgreSQL, MySQL etc.). The trade-off was acceptable for a prototype, but worth flagging.

**2. No CD (Continuous Deployment) Stage**
The pipeline builds, tests, and packages the application but doesn't deploy it anywhere. A real pipeline would deploy the JAR to a server, container, or cloud platform. This was out of scope for this assessment but is the natural next step.

**3. Validation Error Messages Could Be More User-Friendly**
The default Spring validation error messages are verbose and expose internal class names. A custom error formatter in the exception handler would make these much cleaner for API consumers.

---

## Key Lessons Learned Across Both Sprints 🎓

### Lesson 1 — Automate Early, Benefit Always
Setting up the CI pipeline in Sprint 1 (not Sprint 2) meant every Sprint 2 story was automatically validated the moment it was pushed. The pipeline paid for its setup cost many times over.

### Lesson 2 — Small, Frequent Commits Tell a Story
The commit history is a form of documentation. Commits like `Sprint 1 US-01: Add POST /tasks endpoint` communicate intent, not just what changed. This discipline made the project easier to review and understand.

### Lesson 3 — Testing Is Not a Phase, It Is the Work
The shift from "write code, then test" to "test and code together" changed the quality of the output. Tests defined the contract for each endpoint before implementation, which caught ambiguities early.

### Lesson 4 — Retrospectives Drive Real Improvement
The Sprint 1 retrospective wasn't just a formality — all three identified improvements were applied in Sprint 2 and had a measurable positive effect. The retrospective is one of the highest-value Agile rituals when done with honest reflection.

### Lesson 5 — Separation of Concerns Makes Code Maintainable
Splitting the code into Controller → Service → Repository layers made each piece independently testable and easier to reason about. Adding the logging interceptor and exception handler without touching existing controller code proved that the architecture held up under change.

---

## Final Self-Assessment

| Dimension              | Sprint 1 | Sprint 2 | Overall |
|------------------------|----------|----------|---------|
| Story delivery         | 5/5      | 5/5      | ✅ 5/5 |
| CI/CD pipeline         | 4/5      | 5/5      | ✅ 5/5 |
| Test coverage          | 4/5      | 5/5      | ✅ 4.5/5 |
| Commit discipline      | 3/5      | 5/5      | ✅ 4/5 |
| Monitoring & logging   | N/A      | 5/5      | ✅ 5/5 |
| Retrospective quality  | 4/5      | 5/5      | ✅ 4.5/5 |

**Overall reflection:** The project successfully demonstrated all core Agile and DevOps practices required by the assessment. The iterative sprint structure, automated pipeline, integrated testing, and honest retrospectives combined to produce a working, well-structured API prototype — and a clear picture of how these practices reinforce each other in a real development workflow.
