# Student Management System

A web-based **Student Management System** developed using **Java, Spring Boot, Spring Data JPA, Hibernate, Thymeleaf, and MySQL**.

This project provides a simple and user-friendly web application to manage student information. Users can register new students, view student records, update existing information, and delete student records.

The application follows a layered architecture to separate controller, service, repository, and entity responsibilities.

---

## Project Overview

The Student Management System is designed to demonstrate how to develop a database-driven web application using the Spring Boot framework.

It performs CRUD operations (Create, Read, Update, and Delete) on student records and uses Thymeleaf to render dynamic HTML pages.

### Key Highlights

- Developed using Java and Spring Boot.
- Database connectivity using MySQL.
- Database operations using Spring Data JPA and Hibernate.
- Dynamic web pages using Thymeleaf.
- Responsive user interface using Bootstrap and custom CSS.
- Layered application architecture.

---

## Technologies Used

### Backend Development

- Java
- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate ORM

### Frontend Development

- HTML5
- CSS3
- Bootstrap 4
- Thymeleaf

### Database

- MySQL
- MySQL Workbench

### Development Tools

- Spring Tool Suite (STS)
- Apache Maven
- Git
- GitHub
- Postman

---

## Project Features

### 1. Student Registration

- Add new student information.
- Enter first name, last name, and email address.
- Save student information into the MySQL database.

### 2. View All Students

- Display all registered students.
- Retrieve student records from the database.
- Display student details in a structured table.

### 3. Update Student Details

- Select an existing student record.
- Display the student's current information in an edit form.
- Update student information.
- Save updated information in the database.

### 4. Delete Student

- Delete an existing student record.
- Perform database deletion through the application.

---

## Project Architecture

The project follows a layered architecture.

```text
Student-Management-System
│
├── Controller Layer
│   └── StudentController
│
├── Service Layer
│   ├── StudentService
│   └── StudentServiceImpl
│
├── Repository Layer
│   └── StudentRepository
│
├── Entity Layer
│   └── Student
│
└── Resources
    ├── Templates
    │   ├── home.html
    │   ├── students.html
    │   ├── create-student.html
    │   └── edit_student.html
    │
    └── Static
        └── CSS
```

### Layer Responsibilities

| Layer | Responsibility |
|---|---|
| Controller | Handles HTTP requests and responses. |
| Service | Contains application business logic. |
| Repository | Performs database operations. |
| Entity | Represents the student database table. |
| Thymeleaf | Renders dynamic HTML pages. |

---

## Database Design

**Database Name:** `student_management_system`

### Student Table

| Column | Data Type | Description |
|---|---|---|
| id | INT | Primary key |
| first_name | VARCHAR | Student first name |
| last_name | VARCHAR | Student last name |
| email | VARCHAR | Student email address |

The actual database column names depend on the entity mapping in the project.

---

## Application Screens

The application includes the following pages:

1. Home Page
2. Student List Page
3. Student Registration Page
4. Edit Student Page

Screenshots can be added to the repository as the project develops.

---

## Installation and Setup

Follow these steps to run the project on your local machine.

### Prerequisites

Make sure you have installed:

- Java (the version configured in `pom.xml`)
- MySQL Server
- MySQL Workbench (optional)
- Spring Tool Suite or another Java IDE
- Git

### Step 1: Clone the Repository

```bash
git clone https://github.com/YOUR-USERNAME/Student-Management-System.git
```

### Step 2: Open the Project

1. Open Spring Tool Suite.
2. Select File → Import.
3. Select Existing Maven Projects.
4. Browse to the cloned project folder.
5. Click Finish.

### Step 3: Create MySQL Database

Execute the following SQL command in MySQL:

```sql
CREATE DATABASE student_management_system;
```

### Step 4: Configure Database Connection

Open `src/main/resources/application.properties`.

Configure your MySQL connection:

```properties
spring.datasource.url=${DB_URL:jdbc:mysql://localhost:3306/student_management_system}
spring.datasource.username=${DB_USERNAME:root}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

Set the `DB_PASSWORD` environment variable to your local MySQL password before running the application.

### Step 5: Run the Application

Run the main Spring Boot application class:

`StudentManagementSystemApplication.java`

Alternatively, use Maven:

```bash
mvn spring-boot:run
```

### Step 6: Open the Application

Open your browser and visit:

```text
http://localhost:8080/home
```

---

## Learning Outcomes

Through this project, I practised:

- Building web applications using Spring Boot.
- Understanding the MVC architecture.
- Implementing CRUD operations.
- Working with Spring Data JPA.
- Understanding Hibernate ORM.
- Connecting Spring Boot with MySQL.
- Creating dynamic web pages using Thymeleaf.
- Using Bootstrap and custom CSS for page styling.
- Managing project dependencies using Maven.
- Using Git and GitHub for version control.

---

## Future Enhancements

The following features can be considered for future development:

- User authentication and authorization using Spring Security.
- Student search functionality.
- Pagination and sorting.
- Form validation and error handling.
- Improved dashboard and user interface.
- REST API integration.

---

## Author

**Prajwal Raimal**

MCA Student | Java Backend Developer

### Connect With Me

- GitHub: https://github.com/YOUR-USERNAME
- LinkedIn: https://www.linkedin.com/in/YOUR-LINKEDIN-USERNAME/

---

## License

This project is available for educational and learning purposes. You can add an MIT License if you want to permit reuse and modification under its terms.

---

**If you find this project useful, consider giving the repository a star!**
