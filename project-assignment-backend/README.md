# FSD-33 Project Assignment Tracking System — Backend

Java 21 + Spring Boot + MongoDB + JWT. Collections: `users`, `projects`, `assignments`.

## Requirements
- JDK 21
- MongoDB Community Server running locally, or a MongoDB Atlas connection string
- Maven 3.9+ (or open this project in an IDE with Maven support)

## Run in VS Code / PowerShell
```powershell
cd project-assignment-backend
$env:MONGODB_URI="mongodb://localhost:27017/fsd33_assignment_tracker"
$env:JWT_SECRET="ReplaceThisWithASecretOfAtLeast32CharactersForLocalDevelopment"
$env:FRONTEND_ORIGIN="http://localhost:5173"
mvn spring-boot:run
```
If Maven is not installed, install Maven and add its `bin` folder to PATH, or import `pom.xml` in IntelliJ/VS Code with the Java extensions. Server: http://localhost:8080.

## API endpoints
- `POST /api/auth/register` — `{fullName,email,password,role}` where role is `MANAGER` or `DEVELOPER`
- `POST /api/auth/login` — `{email,password}`
- `POST /api/manager/projects` — manager only; `{name,description,startDate,endDate}` (`YYYY-MM-DD`)
- `GET /api/manager/projects` — manager only
- `GET /api/manager/developers` — manager only
- `POST /api/manager/assignments` — manager only; `{projectId,developerId}`
- `GET /api/manager/assignments` — manager only
- `GET /api/developer/assignments` — developer only

Send `Authorization: Bearer <token>` for protected endpoints.

## Important overlap rule
The backend rejects an assignment when the same developer already has an assignment satisfying `existing.startDate <= new.endDate` and `existing.endDate >= new.startDate`. The comparison is inclusive, so sharing even one date is considered an overlap.

## Notes
Set real secrets through environment variables in deployment. For production, add pagination, audit logging, stronger validation, database indexes/migrations, and automated integration tests. Never commit credentials.


## Deploy with Docker on Render

1. Push this project folder to a GitHub repository.
2. In Render, create a **Web Service** from that repository and select the **Docker** runtime.
3. Add these environment variables in Render (use your own Atlas URI and a newly generated private JWT secret):

| Key | Value |
|---|---|
| `MONGODB_URI` | Your MongoDB Atlas connection string |
| `JWT_SECRET` | A new private random secret (at least 32 characters) |
| `JWT_EXPIRATION_MS` | `86400000` |
| `FRONTEND_ORIGIN` | Your deployed frontend origin; for a temporary test, use `http://localhost:5173` only locally |

Render supplies `PORT` automatically. Do not paste JWT secrets into chat or commit them to GitHub.

## Swagger UI

After deployment, open `https://YOUR-RENDER-SERVICE.onrender.com/swagger-ui/index.html`.
The API documentation JSON is at `/v3/api-docs`.

## Live Deployment

Backend service: https://project-assignment-tracking-system-app.onrender.com

Swagger UI: https://project-assignment-tracking-system-app.onrender.com/swagger-ui/index.html
