# Project Assignment Tracking System (FSD-33) — Backend

A role-based backend application for managing projects and assigning developers. Managers can create projects, view registered developers, assign developers to projects, and monitor assignments. Developers can securely view the projects assigned to them and their timelines.

## Live Deployment

- **Backend API:** https://project-assignment-tracking-system-app.onrender.com
- **Swagger UI:** https://project-assignment-tracking-system-app.onrender.com/swagger-ui/index.html

## Project Features

### 1. User Registration and Login
- Users can register with their name, email, password, and role.
- Supports the **MANAGER** and **DEVELOPER** roles.
- Registered users can log in using their email and password.
- Successful authentication returns a JWT token for subsequent API requests.

### 2. JWT Authentication and Role-Based Authorization
- Protected API requests require a JWT in the `Authorization` header using the `Bearer <token>` format.
- Manager APIs are restricted to users with the MANAGER role.
- Developer APIs are restricted to users with the DEVELOPER role.
- This prevents users from accessing operations that do not belong to their role.

### 3. Project Management (Manager)
- Managers can create projects with a name, description, start date, and end date.
- Project information is persisted in MongoDB.
- Managers can retrieve the project list.

### 4. Developer Management (Manager)
- Managers can retrieve the list of registered developers.
- The developer list can be used when assigning project work.

### 5. Project Assignments
- Managers can assign a developer to a project.
- Assignment records are stored in MongoDB.
- Managers can view all assignment records.
- Developers can view their own assigned projects and related project timeline information.
- The system is designed to prevent overlapping project assignments.

### 6. Persistent Data Storage
- MongoDB is used to persist application data, including users, projects, and assignments.
- Database connection is configured through the `MONGODB_URI` environment variable.

## REST API Endpoints

Base URL: `https://project-assignment-tracking-system-app.onrender.com`

| Method | Endpoint | Access | Description |
|---|---|---|---|
| POST | `/api/auth/register` | Public | Register a manager or developer account. |
| POST | `/api/auth/login` | Public | Authenticate a user and obtain a JWT token. |
| POST | `/api/manager/projects` | MANAGER | Create a project with its details and timeline. |
| GET | `/api/manager/projects` | MANAGER | Retrieve projects managed by the manager. |
| GET | `/api/manager/developers` | MANAGER | Retrieve the list of developers available for assignment. |
| POST | `/api/manager/assignments` | MANAGER | Assign a developer to a project. |
| GET | `/api/manager/assignments` | MANAGER | View project assignment records. |
| GET | `/api/developer/assignments` | DEVELOPER | View the logged-in developer's assignments and project timelines. |

### Authentication Header for Protected Endpoints

After logging in, include the returned token in requests to protected endpoints:

```http
Authorization: Bearer <JWT_TOKEN>
Content-Type: application/json
```

### Example Request Bodies

**Register — `POST /api/auth/register`**
```json
{
  "fullName": "Sample User",
  "email": "user@example.com",
  "password": "your-password",
  "role": "MANAGER"
}
```

Use `DEVELOPER` as the role when registering a developer account.

**Login — `POST /api/auth/login`**
```json
{
  "email": "user@example.com",
  "password": "your-password"
}
```

**Create Project — `POST /api/manager/projects`**
```json
{
  "name": "Website Development",
  "description": "Develop the company website",
  "startDate": "2026-12-01",
  "endDate": "2027-01-15"
}
```

**Create Assignment — `POST /api/manager/assignments`**
```json
{
  "projectId": "PROJECT_ID",
  "developerId": "DEVELOPER_ID"
}
```

Replace the sample IDs with the actual IDs returned by the application.

## Technology Stack

- **Language:** Java 21
- **Backend Framework:** Spring Boot
- **Database:** MongoDB
- **Authentication:** JSON Web Token (JWT)
- **API Documentation:** Springdoc OpenAPI / Swagger UI
- **Build Tool:** Maven
- **Deployment:** Render

## Configuration

Configure the following environment variables in the deployment environment. Keep credentials and secrets private.

| Variable | Purpose |
|---|---|
| `PORT` | Port used by the hosted service; defaults to 8080 when not supplied. |
| `MONGODB_URI` | MongoDB connection URI. |
| `JWT_SECRET` | Secret used to sign JWT tokens. |
| `JWT_EXPIRATION_MS` | JWT token validity duration in milliseconds. |
| `FRONTEND_ORIGIN` | Allowed frontend origin for CORS. |

The frontend origin configured for the deployed application is `https://project-assignment-tracking-system.vercel.app`.

## Running Locally

1. Install Java 21, Maven, and MongoDB.
2. Configure the MongoDB connection and required environment variables.
3. Open the backend project directory in a terminal.
4. Run:

```bash
mvn spring-boot:run
```

The local API runs on the configured port (8080 by default). Swagger UI is available at:

`http://localhost:8080/swagger-ui/index.html`

## API Documentation and Testing

Use the deployed Swagger UI to inspect and try the available API operations:

https://project-assignment-tracking-system-app.onrender.com/swagger-ui/index.html

For protected endpoints, authenticate through the login endpoint and provide the JWT bearer token.

## Repository Purpose

This repository contains the backend REST API for **FSD-33 Project Assignment Tracking System**. The React frontend is deployed separately:

https://project-assignment-tracking-system.vercel.app/
