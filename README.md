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


