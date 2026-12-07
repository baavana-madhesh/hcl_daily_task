# Assessment 5 – Student Course Management System

## Overview
This assessment demonstrates MySQL database design, data manipulation, filtering, joins, aggregate functions, and transaction management using a Student Course Management System.

## Technologies Used
- MySQL 8.0
- VS Code
- SQLTools Extension
- SQL

## Database Design

Database Name: `assessment5_db`

Three tables are created:

### 1. Student
Stores student information.

| Column | Description |
|---|---|
| student_id | Primary Key |
| student_name | Student name |
| email | Unique email address |
| age | Student age |
| city | Student city |

### 2. Course
Stores available course information.

| Column | Description |
|---|---|
| course_id | Primary Key, Auto Increment |
| course_name | Course name |
| duration | Course duration |
| fee | Course fee |

### 3. Enrollment
Connects students with their enrolled courses.

| Column | Description |
|---|---|
| enrollment_id | Primary Key, Auto Increment |
| student_id | Foreign Key referencing Student |
| course_id | Foreign Key referencing Course |
| enrollment_date | Enrollment date |
| marks | Student marks |

## Tasks Completed

### Task 1 – Table Creation
- Created Student, Course, and Enrollment tables.
- Implemented primary key constraints.
- Implemented foreign key relationships.
- Applied NOT NULL and UNIQUE constraints.

### Task 2 – Data Insertion
- Inserted 10 student records.
- Inserted 5 course records.
- Inserted 15 enrollment records.

### Task 3 – Filtering Queries
Practiced:
- WHERE
- IN
- BETWEEN
- LIKE
- Combined conditions using AND.

### Task 4 – Joins
Implemented:
- INNER JOIN
- LEFT JOIN
- Multiple table joins.
- JOIN with WHERE conditions.

### Task 5 – Aggregate Functions
Practiced:
- GROUP BY
- HAVING
- COUNT()
- AVG()

Generated course-wise enrollment and average marks reports.

### Task 6 – Transaction Management
Created a separate test database named `transaction_test_db`.

Created a BankAccount table using the InnoDB storage engine.

Demonstrated:
- START TRANSACTION
- COMMIT
- ROLLBACK

Verified that committed changes remain saved and uncommitted changes are reversed using ROLLBACK.

## Key Concepts Learned
- Relational database design.
- Primary and foreign key constraints.
- One-to-many and many-to-many relationships.
- SQL filtering and pattern matching.
- INNER JOIN and LEFT JOIN.
- Aggregate functions and grouping.
- HAVING versus WHERE.
- Transaction management.
- ACID properties.
- InnoDB storage engine.

## Folder Structure

```text
assessment_5/
│
├── student_course.sql
└── README.md
```

## Conclusion

Successfully practiced MySQL database creation, relational table design, data insertion, filtering, joins, aggregation, and transaction management through a Student Course Management System.