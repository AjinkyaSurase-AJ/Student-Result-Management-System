# Student-Result-Management-System
Student Result Management System

# Student Result Management System

## Overview

Student Result Management System is a console-based Java application that helps manage student records and academic results. The system allows users to add, update, delete, and search student information, enter subject marks, calculate percentages and grades, and generate result reports.

## Features

* Add Student Records
* View Student Details
* Update Student Information
* Delete Student Records
* Search Student by ID
* Enter Subject Marks
* Calculate Total Marks
* Calculate Percentage
* Generate Grades
* View Student Marksheet
* Display All Results
* Topper List

## Technologies Used

* Java
* JDBC
* MySQL
* Collections Framework
* OOP Concepts
* Exception Handling

## Database

### Students Table

Stores student information such as ID, name, course, and mobile number.

### Results Table

Stores subject marks, total marks, percentage, and grade.

## Project Structure

src/

* model/

  * Student.java
  * Result.java
* dao/

  * StudentDAO.java
  * ResultDAO.java
* util/

  * DBConnection.java
* service/

  * GradeCalculator.java
* Main.java

## How to Run

1. Install Java JDK.
2. Install MySQL.
3. Create the database and tables.
4. Configure database credentials in DBConnection.java.
5. Compile and run Main.java.

## Future Enhancements

* User Authentication
* PDF Marksheet Generation
* Export Results to Excel
* Attendance Management
* GUI Version using JavaFX

## Author

Ajinkya Surase
B.Sc. Mathematics