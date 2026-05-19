# Build a Hello Spring Boot REST API

## Objective

The objective of this assignment is to build a basic Spring Boot REST API and understand the backend project structure.

## Learning Outcomes

After completing this assignment, students will be able to:

1. Understand the basic structure of a Spring Boot backend project.
2. Identify the purpose of Controller, Main Application Class, and Configuration Files.
3. Create simple REST API endpoints using Spring Boot.
4. Use `@RestController`, `@GetMapping`, and `@PathVariable`.
5. Run and test a Spring Boot application locally.
6. Submit a working backend project through GitHub Classroom.

## API Endpoints to Complete

| Endpoint | Method | Expected Output |
|---|---|---|
| `/hello` | GET | `Hello Spring Boot!` |
| `/hello/{name}` | GET | `Hello, Rahul!` |
| `/api/status` | GET | `API is running successfully` |

## How to Run the Project

Open terminal inside the project folder and run:

```bash
mvn spring-boot:run
