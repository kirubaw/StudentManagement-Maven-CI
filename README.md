# Student Management System

## 1. Project Overview

The Student Management System is a Java-based application
developed using Maven. It provides basic operations to
manage student records.

## 2. Features

- Add a new student
- Retrieve student details using student ID
- Delete student records
- Display all student records
- Count the total number of students
- Validate student information
- Prevent duplicate student IDs

## 3. Technologies Used

- Java 17
- Apache Maven
- JUnit 5
- Git
- GitHub
- Jenkins

## 4. Project Structure

```text

StudentManagement

├── pom.xml

├── README.md

└── src

&#x20;   ├── main

&#x20;   │   └── java/com/college

&#x20;   │       └── StudentService.java

&#x20;   └── test

&#x20;       └── java/com/college

&#x20;           └── StudentServiceTest.java

```

## 5. Execute the Application Tests

Run the following command from the project directory:

```bash

mvn clean test

```

## 6. Regression Test Cases

| Test ID | Test Description |
|---|---|
| RT01 | Add a valid student |
| RT02 | Retrieve student by ID |
| RT03 | Retrieve invalid student ID |
| RT04 | Reject duplicate student ID |
| RT05 | Reject empty student name |
| RT06 | Retrieve all students |

## 7. Build the Project

Execute:

```bash

mvn clean package

```

The generated JAR file will be available inside:

```text

target/

```

## 8. Continuous Integration

Jenkins will be integrated with this GitHub repository
to automatically build the project and execute JUnit
regression tests whenever changes are detected.
