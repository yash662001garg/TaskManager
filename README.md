# Task Manager Backend

A robust enterprise-grade backend system for task tracking and management built using Java, Spring Boot, PostgreSQL, and Spring Security (JWT).

## Features

- **User Authentication**: Secure JWT-based registration and login.
- **Task Management**: Create, view, update, delete tasks. Filter tasks by status, assignee, and project.
- **Project & Team Collaboration**: Group tasks into projects. Assign users to projects as members.
- **Task Interaction**: Add comments and track mock attachments to tasks.
- **Error Handling**: Global exception handling with a consistent JSON error format.

## Tech Stack
- **Java 17+**
- **Spring Boot 3.2.x** (Web, Data JPA, Security, Validation)
- **PostgreSQL** Database
- **Lombok** (Boilerplate reduction)
- **JJWT** (JSON Web Token implementation)

## Setup & Running

### Prerequisites
1. **Java JDK 17** or above.
2. **Maven 3.x+**
3. **PostgreSQL 14+** running locally with a database created named `task_manager` (Username: `postgres`, Password: `postgres`). *Alternatively, change credentials in `src/main/resources/application.properties`.*

### Build and Run
```sh
mvn clean install
mvn spring-boot:run
```

## API

### Create Task
POST /tasks

### Get Tasks
GET /tasks

## Future Improvements
- JWT Auth
- Team collaboration
- Comments & Attachments
