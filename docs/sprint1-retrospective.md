# Sprint 1 Retrospective

**Date:** End of Sprint 1
**Format:** Individual reflection

---

## What Went Well ✅

**1. CI Pipeline Was Easy to Set Up**
GitHub Actions integrated cleanly with Maven. The pipeline ran successfully on the first full attempt, and having automated tests run on every push caught a validation issue early that would have been missed otherwise.

**2. Test-First Thinking Improved Code Quality**
Writing integration tests alongside the code (rather than at the end) made each endpoint cleaner and more predictable. It forced clear thinking about what each endpoint should and should not accept.

**3. Iterative Commits Made Progress Visible**
Committing after each user story rather than at the end gave a clear, readable history of how the project progressed. This made it easy to see which code changes related to which story.

**4. Spring Boot Scaffold Was a Strong Starting Point**
Using Spring Initializr removed a lot of boilerplate setup time, allowing focus to shift quickly to actual business logic.

---

## What Could Have Gone Better ⚠️

**1. No Consistent Commit Message Format**
Some commits had descriptive messages (e.g., `Sprint 1 US-01: Add POST /tasks endpoint`) while others were vague (e.g., `fix`). This made the commit history harder to scan at a glance.

**2. Error Responses Were Inconsistent Early On**
The first version of the controller returned plain strings for some errors and JSON objects for others. This was caught and fixed, but ideally a global error handler would enforce consistency from the start.

**3. No Test for the Validation (400) Case at First**
The test for a blank title was added after the code, not before. Starting with the failing test first would have caught the issue sooner.

---

## Improvements for Sprint 2 🚀

### Improvement 1 — Enforce a Commit Message Standard
**Problem:** Inconsistent commit messages made history harder to read.
**Action:** In Sprint 2, all commits will follow the format:
```
Sprint 2 US-XX: <verb> <what was done>
Example: Sprint 2 US-04: Add PUT /tasks/{id} update endpoint
```

### Improvement 2 — Add a Global Exception Handler
**Problem:** Error response format was inconsistent across endpoints.
**Action:** In Sprint 2, a `@ControllerAdvice` global exception handler will be added to ensure all 4xx and 5xx responses return a consistent JSON structure:
```json
{
  "error": "Description of what went wrong",
  "status": 404
}
```

### Improvement 3 — Write Tests Before Code (TDD Approach)
**Problem:** Some tests were written after the fact rather than upfront.
**Action:** In Sprint 2, for each new endpoint, the failing test will be written first, then the code to make it pass. This enforces clearer acceptance criteria before coding begins.

---

## Overall Sprint 1 Rating

| Dimension         | Self-Rating | Notes |
|-------------------|-------------|-------|
| Story delivery    | 5/5         | All 3 stories delivered and verified |
| CI/CD setup       | 4/5         | Pipeline works; could add caching |
| Test coverage     | 4/5         | Good coverage; TDD can improve |
| Commit discipline | 3/5         | Needs more consistent formatting |
| Code quality      | 4/5         | Clean but error handling was inconsistent |

**Key Lesson:** The pipeline and tests add more value the earlier they're set up. Having them from the very first commit means every story gets validated automatically — that's the real DevOps mindset shift.
