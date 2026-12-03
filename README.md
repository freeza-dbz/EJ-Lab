# 🎓 Student Management System

A full-stack web application built with **Java 21**, **Spring Boot**, **Thymeleaf**, and **MySQL** to digitize and streamline student record management. Designed around a clean layered architecture, this application replaces manual record-keeping with a fast, reliable CRUD (Create, Read, Update, Delete) web interface.

---

## 📌 Project Overview

Managing student records on paper or scattered spreadsheets is slow and error-prone. The **Student Management System** provides a centralized dashboard where administrators or faculty can seamlessly register new students, view enrolled records, update existing details, and remove outdated entries—all backed by persistent storage in a relational MySQL database.

---

## ✨ Key Features

- **Add New Students:** Register students with validated form inputs through an intuitive web interface.
- **View All Students:** Display a structured, real-time list of all registered students fetched directly from MySQL.
- **Edit Student Details:** Modify and update existing student records without duplicating entries.
- **Delete Records:** Safely remove student records from the database with a single click.
- **Input Validation:** Prevents incomplete or invalid data from being submitted.
- **Persistent Storage:** Automatically maps Java objects to database tables using Hibernate and Spring Data JPA.

---

## 🛠️ Tech Stack

| Layer | Technology | Role in the Project |
| :--- | :--- | :--- |
| **Language** | Java 21 | Core backend programming language |
| **Framework** | Spring Boot & Spring MVC | Application setup, routing, and request handling |
| **Frontend** | Thymeleaf, HTML5, CSS3 | Server-side rendering of dynamic web pages |
| **ORM & Data** | Spring Data JPA & Hibernate | Object-Relational Mapping (ORM) and database queries |
| **Database** | MySQL | Relational database for persistent storage |
| **Build Tool** | Maven | Dependency management and project build automation |

---

## 🏗️ System Architecture & Folder Structure

The project follows the **MVC (Model-View-Controller)** and **Layered Architecture** patterns to keep business logic separate from the user interface and database operations:

1. **Entity (Model):** Defines the `Student` data structure and maps it to a MySQL table.
2. **Repository:** Interfaces with the database using Spring Data JPA to execute CRUD operations.
3. **Service:** Contains the core business logic and acts as a bridge between the controller and repository.
4. **Controller:** Handles incoming HTTP requests (`GET`, `POST`) and routes data to the appropriate views.
5. **View (Thymeleaf):** Renders dynamic HTML pages with data supplied by the controller.

```text
student-management/
├── src/
│   ├── main/
│   │   ├── java/com/example/ucs067/studentmanagement/
│   │   │   ├── controller/       # Handles web requests and page routing
│   │   │   ├── service/          # Business logic implementation
│   │   │   ├── repository/       # JPA interfaces for MySQL communication
│   │   │   ├── entity/           # Student model & database table mapping
│   │   │   └── StudentManagementApplication.java
│   │   └── resources/
│   │       ├── templates/        # Thymeleaf HTML templates
│   │       ├── static/           # CSS stylesheets and static assets
│   │       └── application.properties
│   └── test/                     # Unit and integration tests
├── pom.xml                       # Maven dependencies and build configuration
├── mvnw & mvnw.cmd               # Maven wrapper scripts
└── README.md
