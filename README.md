# Task Management API

A Spring Boot REST API for task management with JWT authentication, PostgreSQL persistence, Flyway migrations, validation, pagination, filtering, sorting, and Docker support.

---

## Tech Stack

- Java 17
- Spring Boot 3
- Spring Security
- JWT Authentication
- PostgreSQL
- Spring Data JPA
- Flyway
- Maven
- Docker
- Docker Compose

---

## Features

- User registration
- User login with JWT authentication
- Create task (authenticated)
- Update task (authenticated)
- Delete task (authenticated)
- Get all tasks (public)
- Get task by ID (public)
- Pagination
- Sorting
- Filtering by status
- Filtering by priority
- Global exception handling
- Input validation
- Dockerized deployment

---

## Project Structure

src/main/java/com/sadik/taskmanagement/task_management_api

```text
config
controller
dto
entity
exception
mapper
repository
security
service
service/impl
```

---

## Database Configuration

Default:

- Host: localhost
- Port: 5432
- Database: task_management_db
- Username: postgres
- Password: admin

---

## Run Locally

### 1. Clone project

```bash
git clone <repository-url>
cd task-management-api
```

### 2. Create PostgreSQL database

```sql
CREATE DATABASE task_management_db;
```

### 3. Build

```bash
mvn clean install
```

### 4. Run

```bash
mvn spring-boot:run
```

Application runs at:

```text
http://localhost:8080
```

---

## JWT Secret

Optional environment override:

```bash
JWT_SECRET=your-secret
```

Fallback default is configured for local convenience.

---

## Run with Docker

```bash
docker compose up --build
```

Application:

```text
http://localhost:8080
```

---

## Authentication APIs

### Register

POST `/api/v1/auth/register`

Request:

```json
{
  "username": "demo_user",
  "password": "Password123"
}
```

Response:

```json
{
  "token": "jwt-token"
}
```

---

### Login

POST `/api/v1/auth/login`

Request:

```json
{
  "username": "demo_user",
  "password": "Password123"
}
```

---

## Task APIs

### Create Task (Authenticated)

POST `/api/v1/tasks`

Headers:

```text
Authorization: Bearer <token>
```

Request:

```json
{
  "title": "Implement JWT authentication",
  "description": "Secure endpoints",
  "status": "IN_PROGRESS",
  "priority": "HIGH",
  "dueDate": "2026-05-25T18:00:00"
}
```

---

### Get All Tasks

GET `/api/v1/tasks`

Examples:

```http
GET /api/v1/tasks?page=0&size=10
GET /api/v1/tasks?status=PENDING
GET /api/v1/tasks?priority=HIGH
GET /api/v1/tasks?status=PENDING&priority=HIGH
GET /api/v1/tasks?sortBy=createdAt&sortDirection=desc
```

---

### Get Task by ID

GET `/api/v1/tasks/{id}`

---

### Update Task (Authenticated)

PUT `/api/v1/tasks/{id}`

---

### Delete Task (Authenticated)

DELETE `/api/v1/tasks/{id}`

---

## Security Rules

Public:

- POST `/api/v1/auth/register`
- POST `/api/v1/auth/login`
- GET `/api/v1/tasks`
- GET `/api/v1/tasks/{id}`

Protected:

- POST `/api/v1/tasks`
- PUT `/api/v1/tasks/{id}`
- DELETE `/api/v1/tasks/{id}`

---

## Validation Rules

### Username

- Required
- 3 to 50 characters

### Password

- Required
- 8 to 100 characters
- At least one letter
- At least one number

### Task

- Title required
- Title max 255 chars
- Status required
- Priority required

---

## Author

Sadik Ali