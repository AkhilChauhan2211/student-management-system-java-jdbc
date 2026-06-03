# Student Management System

A console-based Student Management System developed using Java, JDBC, and MySQL. The application allows users to manage student records through a menu-driven interface and perform complete CRUD (Create, Read, Update, Delete) operations.

## Features

* Add Student
* View All Students
* Search Student by ID
* Update Student Details
* Delete Student
* Student Statistics

  * Total Students
  * Average Marks
  * Top Scoring Student
  * Students Scoring Above 80 Marks
* Input Validation
* Exception Handling

## Technologies Used

* Java
* JDBC
* MySQL
* Collections Framework
* Stream API
* Git & GitHub

## Concepts Applied

* Object-Oriented Programming (OOP)
* Encapsulation
* Constructors
* Exception Handling
* Collections Framework
* Stream API
* DAO (Data Access Object) Pattern
* JDBC Connectivity
* CRUD Operations

## Database Schema

Table: students

| Column | Type    |
| ------ | ------- |
| id     | INT     |
| name   | VARCHAR |
| age    | INT     |
| course | VARCHAR |
| marks  | DOUBLE  |

## Project Structure

StudentManagementSystem

* Main.java
* Student.java
* StudentDAO.java
* DBConnection.java

## How to Run

1. Create a MySQL database named `studentdb`.
2. Create the `students` table.
3. Update database credentials in `DBConnection.java`.
4. Run the application.
5. Use the menu options to manage student records.

## Learning Outcomes

This project helped me understand:

* Java Database Connectivity (JDBC)
* MySQL Integration
* CRUD Operations
* PreparedStatement and ResultSet
* Exception Handling
* Stream API
* Git and GitHub Workflow

## Future Improvements

* Spring Boot REST API Version
* React Frontend
* Authentication & Authorization
* Export Data to CSV/PDF
* Docker Deployment
