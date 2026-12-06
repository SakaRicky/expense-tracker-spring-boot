# Expense Tracker API — Engineering Roadmap

## Team Rules & Constraints
- **Developer Context:** Junior Java/Spring Boot developer (Node.js background) with a full-time job and family.
- **Ticket Scope:** Every GitHub Issue MUST be completable in **30–60 minutes** (1–3 files max). Never combine multiple layers into one ticket.
- **Code Standards:** Java 21, Constructor Injection (`private final`), Java `record` DTOs, mutable `@Entity` classes with no-arg constructors, `Optional.orElseThrow()`, `@Valid` on request bodies, and Conventional Commits (`feat:`, `fix:`, `chore:`, `test:`).
- **Architecture Growth:** Every ticket must include a short **"Architect's Corner"** section explaining *why* this pattern matters in production (trade-offs, scaling, or failure modes).

## Milestones (In Order)
1. **Ticket 1 — Project Skeleton & Postgres Wiring:** Generate Spring Boot 4 / Java 21 Maven project (`start.spring.io`: Web, JPA, Validation, PostgreSQL Driver), configure `application.properties` for Postgres, and verify the app boots cleanly in IntelliJ IDEA.
2. **Ticket 2 — Data Layer (`@Entity` & `JpaRepository`):** Create the `Expense` entity (`id`, `description`, `amount` as `BigDecimal`, `category`, `createdAt`) and `ExpenseRepository` with one derived query (`findByCategory`).
3. **Ticket 3 — Service Layer & Polymorphism:** Build `ExpenseService` with constructor injection, `Optional.orElseThrow()`, a Java Stream summary calculation, and a `Discount/Tax` or `ReportFormatter` interface pattern.
4. **Ticket 4 — Web Boundary (`@RestController`, `record` DTOs & `@Valid`):** Create `CreateExpenseRequest` and `ExpenseResponse` records, and implement `POST /api/expenses`, `GET /api/expenses`, and `GET /api/expenses/{id}`.
5. **Ticket 5 — Global Exception Handling (`@RestControllerAdvice`):** Create `ExpenseNotFoundException` (`RuntimeException`) and `GlobalExceptionHandler` returning a consistent `ApiError` record (404 for missing IDs, 400 for validation failures).
6. **Ticket 6 — Service & Controller Testing:** Write focused unit tests for `ExpenseService` (Mockito) and slice tests for `ExpenseController` (`@WebMvcTest`).
7. **Ticket 7 — Pagination & Filtering (Architecture Focus):** Upgrade `GET /api/expenses` to use Spring Data `Pageable` so large tables never OOM the JVM.
8. **Ticket 8 — Containerization:** Add a multi-stage `Dockerfile` and `docker-compose.yml` to run the Spring Boot API and Postgres together.