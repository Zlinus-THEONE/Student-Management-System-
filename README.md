# Student Management System

A Java-based console application designed to manage student and teacher records using Object-Oriented Programming (OOP), layered architecture, and in-memory data storage.

This project focuses on building a more structured and maintainable Java application by separating presentation, business logic, and data access responsibilities.

### Features
- **User Registration** — Register students and teachers.
- **User Retrieval** — Retrieve individual records or display all registered users.
- **User Search** — Search records using names, middle names, and user IDs.
- **User Removal** — Remove registered users from the system.
- **ID Modification** — Change existing user IDs while maintaining data consistency.
- **Input Validation** — Validate user inputs and prevent invalid records.
- **Custom Exception Handling** — Handle application-specific errors.
- **Inheritance and Polymorphism** — Organize different user types through a shared parent class.
- **In-Memory Storage** — Manage records using Java's HashMap collection.

### Architecture

The application follows a layered structure:

```text
Main
  |
  v
UserService
  |
  v
UserRepository
  |
  v
HashMap<String, User>
```

- **Main:** Handles console interaction and user input.
- **UserService:** Manages business logic and validation.
- **UserRepository:** Handles data storage and retrieval.
- **User Models:** Represent users through classes such as User, Student, and Teacher.

### Technologies Used
- Java
- Object-Oriented Programming
- Java Collections Framework
- HashMap
- Exception Handling

### Learning Objectives
- Practice applying OOP principles in a practical application.
- Understand layered architecture and separation of concerns.
- Implement CRUD operations.
- Develop reusable validation and exception-handling mechanisms.
- Improve code organization, maintainability, and data integrity.

### Future Improvements
- Integrate an SQL database.
- Implement JDBC for database connectivity.
- Introduce automated testing using JUnit.
- Develop a REST API using Spring Boot.

**Status:** Actively developed as a Java backend learning project.
