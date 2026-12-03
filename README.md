# Student Management System

This is a website made using Java, Spring Boot, Thymeleaf, and MySQL.

This website helps us manage student details easily. We can add new students, see their details, change their information, and delete student records.

## About the Project

The Student Management System is a project made to store student information.

We do not need to write student details in a notebook. We can save all the details on a computer using this website.

The project uses Java and Spring Boot to run the website. MySQL is used to save student information.

## Technologies Used

| Technology | What It Does |
|---|---|
| Java 21 | Used to make the project. |
| Spring Boot | Helps run the website. |
| Spring MVC | Connects different parts of the website. |
| Thymeleaf | Helps show information on web pages. |
| Spring Data JPA | Helps save and find student details. |
| Hibernate | Helps Java work with the database. |
| MySQL | Stores student details. |
| Maven | Helps manage project files. |
| HTML & CSS | Used to make the website look good. |

## Features

- **Add Students:** Add details of new students.
- **View Students:** See the list of students.
- **Update Details:** Change student information.
- **Delete Students:** Remove student details.
- **Save Information:** Store student details in MySQL.
- **Easy to Use:** Manage everything through a website.
- **Check Information:** Check the details entered by users.

## How Does It Work?

The project has different parts:

1. **Controller:** Takes requests from the website.
2. **Service:** Does the main work of the project.
3. **Repository:** Saves and finds student details.
4. **Entity:** Tells the computer what student details to store.
5. **View:** Shows the website pages.

## Project Folder Structure

```text
student-management/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/ucs067/studentmanagement/
│   │   │       ├── controller/
│   │   │       ├── service/
│   │   │       ├── repository/
│   │   │       ├── entity/
│   │   │       └── StudentManagementApplication.java
│   │   │
│   │   └── resources/
│   │       ├── templates/
│   │       ├── static/
│   │       └── application.properties
│   │
│   └── test/
│
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

## Things Needed to Run This Project

Install these programs first:

- Java JDK 21
- MySQL Server
- IntelliJ IDEA or VS Code
- Git

## How to Run the Project

### Step 1: Download the Project

Open the terminal and type:

```bash
git clone https://github.com/Anmol11004singh/student-management.git
```

### Step 2: Open the Project

Open the downloaded folder in IntelliJ IDEA or VS Code.

### Step 3: Create a Database

Open MySQL and run:

```sql
CREATE DATABASE student_management;
```

### Step 4: Connect the Database

Open the `application.properties` file.

Add your MySQL username and password:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_management
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Replace the username and password with your own details.

### Step 5: Start the Project

Open the terminal and type:

```bash
mvnw.cmd spring-boot:run
```

You can also start the project by running `StudentManagementApplication.java`.

### Step 6: Open the Website

Open your browser and visit:

http://localhost:8080

Now you can use the Student Management System!

## Screenshots

Add pictures of your website here so that people can see how it looks.

## Future Improvements

In the future, we can add:

- A better website design.
- A search option to find students.
- Login and signup options.
- More ways to arrange student details.
- Put the website online so everyone can use it.

## Author

**Anmol Singh**

GitHub: [@Anmol11004singh](https://github.com/Anmol11004singh)

## License

This project is made for learning and practice.
