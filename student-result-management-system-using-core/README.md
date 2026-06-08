# Student Result Management System

Console-based Student Result Management System built with Core Java, JDBC, MySQL, Collections, OOP, and Exception Handling.

## Features

- Add, view, update, delete, and search students
- Enter marks for five subjects
- Calculate total, percentage, and grade
- View individual marksheet
- View all students and all results
- Show topper list
- Export students and results reports to text files

## Requirements

- JDK 17 or later
- Maven
- MySQL Server

## Database Setup

1. Open MySQL client.
2. Run the SQL script:

```sql
SOURCE sql/schema.sql;
```

Or copy and execute the contents of `sql/schema.sql`.

## Configure Database

The default database settings are in:

`src/main/java/com/srms/config/DBConnection.java`

Defaults:

- URL: `jdbc:mysql://localhost:3306/student_result_db`
- User: `root`
- Password: `root`

You can also override them using environment variables:

- `SRMS_DB_URL`
- `SRMS_DB_USER`
- `SRMS_DB_PASSWORD`

## Run

```bash
mvn clean compile exec:java
```

## Project Structure

```text
src/main/java/com/srms
├── Main.java
├── config
├── dao
├── exception
├── model
├── service
└── util
```
