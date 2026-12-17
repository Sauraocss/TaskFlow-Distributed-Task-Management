# TaskFlow – Distributed Task Management System

A beginner-friendly full-stack task and project management application built with Java, Spring Boot, React and MySQL.

## Features in this starter version
- Create and view team members with roles
- Create and view projects
- Create, assign, update status and delete tasks
- Filter tasks by project through the API
- Overview dashboard with task counts
- React frontend with responsive layout
- JPA persistence using MySQL

## Requirements
- JDK 21
- Maven 3.9+ (or use the Maven wrapper if you add one)
- Node.js 20+
- MySQL 8+

## 1. Create the database
Start MySQL and run:
```sql
CREATE DATABASE taskflow;
```
Default connection is `root` with an empty password. If yours differs, set environment variables:
- Windows PowerShell: `$env:DB_USERNAME="root"; $env:DB_PASSWORD="your_password"`
- Optional URL: `$env:DB_URL="jdbc:mysql://localhost:3306/taskflow?createDatabaseIfNotExist=true"`

## 2. Run backend
Open a terminal:
```powershell
cd backend
mvn spring-boot:run
```
Backend: http://localhost:8080

## 3. Run frontend
Open a second terminal:
```powershell
cd frontend
npm install
npm run dev
```
Frontend: http://localhost:5173

## API endpoints
| Method | Endpoint | Purpose |
|---|---|---|
| GET/POST | `/api/users` | List/create users |
| GET/DELETE | `/api/users/{id}` | Get/delete user |
| GET/POST | `/api/projects` | List/create projects |
| GET/DELETE | `/api/projects/{id}` | Get/delete project |
| GET/POST | `/api/tasks` | List/create tasks |
| GET | `/api/tasks?projectId=1` | Filter tasks by project |
| PUT | `/api/tasks/{id}` | Update task |
| PATCH | `/api/tasks/{id}/status` | Update task status |
| DELETE | `/api/tasks/{id}` | Delete task |

## Example API requests

Create a user:
```json
{"name":"Alex Morgan","email":"alex@example.com","role":"MANAGER"}
```

Create a project:
```json
{"name":"Website Redesign","description":"Refresh company website","managerId":1}
```

Create a task:
```json
{"title":"Build login page","description":"Create the login UI","projectId":1,"assigneeId":1,"priority":"HIGH","status":"TODO","dueDate":"2027-01-15"}
```

## Important limitations
This is a working MVP/starter, not a production-ready distributed system. It currently has no authentication/authorization, project membership enforcement, Redis, real-time messaging, or production deployment configuration. Do not expose it publicly with real user data. Add Spring Security, password hashing, authorization, validation/error handling and tests before production use.

## Suggested next milestones
1. Add Spring Security and JWT authentication.
2. Add project membership and permission checks.
3. Add comments and activity logs.
4. Add Redis caching and event-driven notifications.
5. Add unit/integration tests and CI workflow.
