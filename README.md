# Student Management System

A RESTful backend API built with **Java 21**, **Spring Boot**, **Spring Data JPA**, **Spring Security**, **Bean Validation**, and **MySQL** for managing students and their enrolled courses.

## Features

- **Student CRUD:** Create, retrieve, update, and delete student records.
- **Course Enrollment:** Assign courses to students and list all courses.
- **Pagination, Sorting & Search:** Paginate student results, sort by name, and search by exact name, partial name, or email.
- **Input Validation & Global Error Handling:** Validates request payloads (`@NotBlank`, `@Email`, `@Positive`) and returns structured `400 Bad Request` field error responses.
- **HTTP Basic Security:** Public `/hello` health-check endpoint with HTTP Basic authentication protecting all other endpoints.
- **Standalone Test Suite:** Integration tests run against an in-memory H2 database without requiring a live MySQL instance.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Core programming language |
| Spring Boot | Application framework |
| Spring Web MVC | REST API controllers |
| Spring Data JPA & Hibernate | ORM and database persistence |
| Spring Security | HTTP Basic authentication |
| Jakarta Validation | Request payload validation |
| MySQL | Production/development relational database |
| H2 Database | In-memory database for automated tests |
| Maven | Build and dependency management |

## Project Structure

```text
EJ-Lab/
├── src/
│   ├── main/
│   │   ├── java/com/example/ucs067/studentmanagement/
│   │   │   ├── config/
│   │   │   │   └── SecurityConfig.java
│   │   │   ├── controller/
│   │   │   │   └── HelloController.java
│   │   │   ├── exception/
│   │   │   │   └── GlobalExceptionHandler.java
│   │   │   ├── repository/
│   │   │   │   ├── CourseRepository.java
│   │   │   │   └── StudentRepository.java
│   │   │   ├── Course.java
│   │   │   ├── Student.java
│   │   │   └── StudentManagementApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       ├── java/com/example/ucs067/studentmanagement/
│       │   └── StudentManagementApplicationTests.java
│       └── resources/
│           └── application.properties
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

## Prerequisites

- Java JDK 21+
- MySQL Server (for running the application locally)
- Git

## Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/freeza-dbz/EJ-Lab.git
cd EJ-Lab
```

### 2. Create the MySQL Database

Open MySQL and run:

```sql
CREATE DATABASE studentdb;
```

### 3. Configure Database & Auth Credentials

[application.properties](src/main/resources/application.properties) defaults to port `8081` and supports environment variables:

```properties
spring.application.name=student-management
server.port=8081
spring.datasource.url=jdbc:mysql://localhost:3306/studentdb
spring.datasource.username=${DB_USERNAME:root}
spring.datasource.password=${DB_PASSWORD:your_mysql_password}
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.security.user.name=${APP_USERNAME:admin}
spring.security.user.password=${APP_PASSWORD:admin123}
```

Set `DB_USERNAME` and `DB_PASSWORD` in your environment (or edit `src/main/resources/application.properties` locally before running).

### 4. Run the Application

```bash
.\mvnw.cmd spring-boot:run
```

On Linux/macOS:

```bash
./mvnw spring-boot:run
```

The API will be available at `http://localhost:8081`.

### 5. Run Tests

The test suite uses an in-memory H2 database configured in `src/test/resources/application.properties`:

```bash
.\mvnw.cmd test
```

## API Endpoints

All endpoints except `GET /hello` require HTTP Basic authentication (default: `admin` / `admin123`).

| Method | Endpoint | Auth Required | Description |
|---|---|---|---|
| `GET` | `/hello` | No | Health check message |
| `GET` | `/student` | Yes | Sample student object |
| `GET` | `/students` | Yes | List all students |
| `GET` | `/students/{id}` | Yes | Get student by ID |
| `GET` | `/students/page` | Yes | Paginated list of students |
| `GET` | `/students/sort/name` | Yes | List students sorted by name |
| `GET` | `/students/search/name/{name}` | Yes | Search students by exact name |
| `GET` | `/students/search/name/contains/{keyword}` | Yes | Search students by name substring |
| `GET` | `/students/search/email/{email}` | Yes | Search students by email |
| `POST` | `/students` | Yes | Create a new student |
| `PUT` | `/students/{id}` | Yes | Update an existing student |
| `DELETE` | `/students/{id}` | Yes | Delete a student |
| `GET` | `/courses` | Yes | List all courses |
| `POST` | `/students/{studentId}/courses` | Yes | Add a course to a student |

### Example Requests

```bash
# Public endpoint
curl http://localhost:8081/hello

# Create a student (authenticated)
curl -u admin:admin123 -X POST http://localhost:8081/students \
  -H "Content-Type: application/json" \
  -d '{"name":"Anmol Singh","email":"anmol@example.com"}'

# Update a student
curl -u admin:admin123 -X PUT http://localhost:8081/students/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Anmol Singh","email":"anmol.singh@example.com"}'
```

## Author

**Anmol Singh**

GitHub: [@freeza-dbz](https://github.com/freeza-dbz)

## License

This project is created for academic lab practice and learning.
