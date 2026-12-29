# Student Management System

A simple Java-based Student Management System built using Maven and JUnit 5. This project demonstrates object-oriented programming, collection management, input validation, and automated unit testing.

## Features

- Add students with unique IDs.
- Prevent duplicate student IDs.
- Search students by ID.
- Update student marks.
- Remove students by ID.
- Display all students.
- Validate student names and marks.
- Check whether a student has passed.
- Automated unit tests using JUnit 5.

## Technologies Used

- Java 26
- Maven
- JUnit 5
- IntelliJ IDEA
- Git and GitHub

## Project Structure

```text
student-management/
├── pom.xml
├── README.md
└── src/
    ├── main/java/org/example/
    │   ├── Main.java
    │   ├── Student.java
    │   └── StudentManager.java
    └── test/java/org/example/
        ├── StudentTest.java
        └── StudentManagerTest.java
```

## How to Run

1. Clone the repository.
2. Open the `student-management` folder in IntelliJ IDEA.
3. Ensure Java and Maven are configured.
4. Run `org.example.Main`.

## How to Run Tests

Execute this command from the `student-management` directory:

```bash
mvn test
```

The project currently contains 15 automated tests covering student management and validation.

## Learning Objectives

This project demonstrates:

- Java classes and encapsulation.
- Object-oriented programming.
- Java Collections and ArrayList.
- Exception handling and input validation.
- Maven dependency management.
- JUnit 5 automated testing.

## Author

Sach Tayal