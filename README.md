---Task Tracker---

Simple, secure Task Tracker API with Spring Boot + JWT + MySQL + Basic HTML UI.

Features
Register / Login with BCrypt + JWT Token
Per-User Tasks - User sees only their own tasks
CRUD + Filter by ?priority=HIGH
Validation - Empty title returns 400 Bad Request
Global Exception Handler + CORS enabled

-------How to Run--------

MySQL: CREATE DATABASE taskdb;
Set username/password in application.properties
Run TaskTrackerApplication.java - Server on http://localhost:8080
Open task-tracker-ui.html in browser
APIs
POST /auth/register - { "username": "Raj2", "password": "1234" }
POST /auth/login    - Returns JWT Token
GET  /tasks         - Header: Authorization: Bearer <TOKEN>
POST /tasks         - { "title": "Interview", "priority": "HIGH", "dueDate": "2026-12-01" }
PUT  /tasks/{id}    - Update task
DELETE /tasks/{id}  - Delete task
Note: JWT key regenerates on every restart, so login again after restart.

Author
Umesh Kumar - Java Full Stack Developer

