# Project Assignment Tracking System (FSD-33)

Spring Boot REST API using MongoDB, Spring Security and JWT for managing projects, assigning developers, preventing overlapping timelines, and processing assignment approvals.

## Technology
- Java 17 (works with JDK 21)
- Spring Boot 3.3.5
- Spring Data MongoDB
- Spring Security + JWT
- Maven
- Swagger UI: `/swagger-ui.html`

## MongoDB
The application connects to local MongoDB by default:
`mongodb://localhost:27017/projectAssignmentDB`

Override with environment variable `MONGODB_URI` when required. Collections are created automatically:
- `users`: name, email, BCrypt password hash, role
- `projects`: project name, description, startDate, endDate
- `assignments`: project/developer IDs and display details, project date range, status, remarks, updatedAt

Assignments store MongoDB document IDs as references and copy the project/developer display fields needed for assignment listings. The service rejects overlapping PENDING or APPROVED assignments and rechecks overlaps before a manager approves a request.

## Roles
- **MANAGER**: create projects, directly assign developers, review pending requests, view all assignments.
- **DEVELOPER**: request assignment for themselves and view their own assignments/timelines.

## API endpoints
- `POST /api/auth/register` — register a MANAGER or DEVELOPER
- `POST /api/auth/login` — login and receive JWT
- `POST /api/projects` — create project (MANAGER)
- `GET /api/projects` — list projects (authenticated)
- `GET /api/projects/{id}` — get project (authenticated)
- `POST /api/assignments` — create assignment/request
- `PATCH /api/assignments/{id}/review` — approve or reject (MANAGER)
- `GET /api/assignments` — list all assignments (MANAGER)
- `GET /api/assignments/my` — current developer's assignments (DEVELOPER)

Send the JWT in the header: `Authorization: Bearer <token>`.

## Run in VS Code / PowerShell
1. Start the MongoDB Windows service (if installed as a service):
   `Get-Service MongoDB`
2. Open this backend folder in VS Code terminal.
3. Build:
   `mvn clean package`
4. Run:
   `mvn spring-boot:run`

If `mvn` is not recognized, use your installed Maven executable or configure Maven's `bin` folder in PATH.

## Sample local accounts
The optional starter seeder creates these accounts if missing:
- Manager: `manager@fsd33.com` / `Manager@123`
- Developer: `dev@fsd33.com` / `Dev@123`

Change/remove these demo credentials before deploying anywhere. Set a strong `JWT_SECRET` and configure `MONGODB_URI` for deployment.
