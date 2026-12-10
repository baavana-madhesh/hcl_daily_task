# Online Course Enrollment and Analytics Management System

## 1. Project Overview

The Online Course Enrollment and Analytics Management System is a relational database application developed using MySQL.

The system manages student information, course details, student enrollments, and payment transactions.

It demonstrates practical SQL database development concepts, including database design, constraints, joins, aggregate functions, views, indexes, and transaction management.

## 2. Technologies Used

- MySQL 8.0+
- SQL
- MySQL Workbench
- Visual Studio Code
- Git and GitHub

## 3. Database Information

**Database Name:** `OnlineCourseDB`

### Tables

| Table | Description |
|---|---|
| Student | Stores student information |
| Course | Stores course details and fees |
| Enrollment | Manages student course registrations |
| Payment | Stores payment transactions |

## 4. Project Folder Structure

```text
assignment_2/
│
├── database/
│   ├── 01_create_database.sql
│   ├── 02_create_tables.sql
│   └── 03_insert_data.sql
│
├── queries/
│   ├── 04_basic_queries.sql
│   ├── 05_join_queries.sql
│   ├── 06_aggregate_queries.sql
│   ├── 07_views_and_indexes.sql
│   ├── 08_transactions.sql
│   └── 09_payment_analysis.sql
│
└── README.md
```

## 5. Database Design

### Student Table
Stores student ID, name, department, email, and admission date.

### Course Table
Stores course ID, course name, category, and course fee.

### Enrollment Table
Connects students with courses and maintains enrollment dates and statuses.

### Payment Table
Maintains payment amounts, dates, and payment statuses for enrollments.

## 6. Sample Data

| Table | Number of Records |
|---|---:|
| Student | 10 |
| Course | 5 |
| Enrollment | 15 |
| Payment | 15 |
| **Total** | **45** |

## 7. SQL Concepts Implemented

1. Database and table creation.
2. Primary key and foreign key constraints.
3. UNIQUE, NOT NULL, and CHECK constraints.
4. INSERT, SELECT, UPDATE, and DELETE operations.
5. WHERE and BETWEEN operators.
6. INNER JOIN and LEFT JOIN.
7. GROUP BY and HAVING clauses.
8. COUNT(), SUM(), AVG(), MAX(), and MIN().
9. Creating and retrieving data from a VIEW.
10. Creating INDEX for improved search performance.
11. Transaction management using COMMIT and ROLLBACK.
12. Subqueries using NOT EXISTS.

## 8. Execution Instructions

1. Open MySQL Workbench.
2. Connect to the MySQL server.
3. Execute the SQL files in the following order:

   - `01_create_database.sql`
   - `02_create_tables.sql`
   - `03_insert_data.sql`
   - `04_basic_queries.sql`
   - `05_join_queries.sql`
   - `06_aggregate_queries.sql`
   - `07_views_and_indexes.sql`
   - `08_transactions.sql`
   - `09_payment_analysis.sql`

4. Verify the output of each query.

**Note:** Execute the database creation and insertion scripts only once on a fresh database. The VIEW and INDEX creation scripts should also be executed once unless their objects are dropped first.

## 9. Expected Results

- Retrieve students belonging to a particular department.
- Display courses within a specified fee range.
- Identify students enrolled in multiple courses.
- Display all students, including those without enrollments.
- Generate course-wise enrollment reports.
- Identify courses having more than three enrollments.
- Calculate revenue from successful payments.
- Display student and course information using a VIEW.
- Improve student enrollment searches using an INDEX.
- Demonstrate transaction operations using COMMIT and ROLLBACK.
- Identify enrollments without successful payments.

**Expected successful payment revenue: ₹1,29,000.00**

## 10. Conclusion

This project demonstrates the practical application of relational database management concepts using MySQL. It provides an organized approach to student enrollment and payment management while maintaining data integrity through constraints and supporting efficient data retrieval through joins, indexes, views, and aggregate functions.
