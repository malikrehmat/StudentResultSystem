# Student Result Management System

## 1. Project Title and Description

**Project Name:** Student Result Management System

The Student Result Management System is a simple Java-based program used to store student information and calculate student grades according to their obtained marks.

This project contains three Java classes: Student, ResultCalculator, and Main. Each class performs a separate task to make the program simple and organized.

## 2. Features

- Stores student name, roll number, and marks.
- Calculates grades automatically.
- Displays student information.
- Uses three separate Java classes.
- Provides simple and easy-to-understand code.
- Includes Javadoc HTML documentation.

## 3. Instructions to Run the Program

Follow these steps to run the project:

1. Install Java JDK on your computer.
2. Open the project in IntelliJ IDEA or VS Code.
3. Open the `src` folder.
4. Make sure all three Java files are available:
    - Student.java
    - ResultCalculator.java
    - Main.java
5. Open the `Main.java` file.
6. Click the Run button.
7. The student result will appear in the output console.

## 4. Usage Example

The program creates a student with the following information:

- Name: Rehmat
- Roll Number: 101
- Marks: 85

The ResultCalculator class calculates the grade according to the marks.

**Expected Output:**

```text
Student Result
--------------------
Name: Rehmat
Roll Number: 101
Marks: 85.0
Grade: A
```

## 5. Author Information

**Author Name:** Rehmat Gulzar

**Registration Number:** 24-Arid-3492

**Course:** Software Construction and Development

**Programming Language:** Java

**Date:** 03-12-2026

## 6. UML Class Diagram

```mermaid
classDiagram
class Student {
    -String name
    -int rollNumber
    -double marks
    +getName() String
    +getRollNumber() int
    +getMarks() double
}
class ResultCalculator {
    +calculateGrade(double marks) String
}
class Main {
    +main(String[] args) void
}
Main ..> Student : creates object
Main ..> ResultCalculator : uses
ResultCalculator ..> Student : receives marks

