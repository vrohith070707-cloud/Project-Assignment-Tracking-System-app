# ProjectAssignmentTrackingSystem-api-backend (FSD-33)

Spring Boot REST API for managing projects, assigning developers without overlapping timelines, and running an assignment approval workflow.

## Tech Stack
- Java 17, Spring Boot 3.3.5
- Spring Security + JWT (`jjwt`)
- Spring Data JPA (H2 file persistence by default; PostgreSQL ready via environment variables)
- Springdoc OpenAPI (Swagger UI at `/swagger-ui.html`)

## User Roles & Permissions
- **MANAGER**: Register/login, create and manage projects, assign developers directly (`APPROVED`) or create approval requests (`PENDING`), approve/reject pending assignments, and view all assignments.
- **DEVELOPER**: Register/login, view assigned projects & timelines, and request project assignment (`PENDING` for manager approval).

## Core API Endpoints
- `POST /api/auth/register` — Register a `MANAGER` or `DEVELOPER`
- `POST /api/auth/login` — Authenticate and receive JWT token
- `POST /api/projects` — Create project with `startDate` & `endDate` (`MANAGER`)
- `GET /api/projects` — List all projects (authenticated)
- `POST /api/assignments` — Assign developer directly or submit approval request (`requireApproval=true`)
- `PATCH /api/assignments/{id}/review` — Approve (`APPROVED`) or reject (`REJECTED`) a pending assignment (`MANAGER`)
- `GET /api/assignments` — View all assignments (`MANAGER`)
- `GET /api/assignments/my` — View current developer's assigned projects and timelines (`DEVELOPER`)

## Running Locally
```bash
mvn spring-boot:run
```
Set environment variables `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, and `JWT_SECRET` for production deployment.
