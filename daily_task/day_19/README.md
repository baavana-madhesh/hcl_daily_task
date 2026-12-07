# Day 19 – MySQL CRUD Operations

## Overview
Practiced MySQL CRUD operations and database fundamentals using an Employee and Department management database.

## Topics Covered
- DDL and DML commands
- CREATE DATABASE and CREATE TABLE
- INSERT single and multiple records
- UPDATE and DELETE records safely using WHERE
- SELECT with WHERE conditions
- Filtering using IN, BETWEEN, LIKE, and IS NULL
- Sorting using ORDER BY
- Limiting results using LIMIT and OFFSET
- MySQL data types: INT, VARCHAR, DECIMAL, DATE, BOOLEAN
- Primary keys and foreign key constraints
- Transactions using START TRANSACTION, COMMIT, and ROLLBACK
- Basic JOIN operations

## Database Structure

**Database:** `day19_crud`

### 1. Departments Table
| Column | Data Type | Description |
|---|---|---|
| dept_id | INT | Primary key, auto increment |
| dept_name | VARCHAR(100) | Department name |
| location | VARCHAR(100) | Department location |

### 2. Employees Table
| Column | Data Type | Description |
|---|---|---|
| emp_id | INT | Primary key, auto increment |
| emp_name | VARCHAR(100) | Employee name |
| email | VARCHAR(100) | Unique email |
| salary | DECIMAL(10,2) | Employee salary |
| joining_date | DATE | Date of joining |
| dept_id | INT | Foreign key |
| is_active | BOOLEAN | Employee status |

## Project Files

| File | Description |
|---|---|
| `schema.sql` | Creates the database and tables |
| `seed.sql` | Inserts sample department and employee records |
| `queries.sql` | Contains SELECT, filtering, sorting, UPDATE, DELETE, JOIN, and transaction queries |

## Practice Activities
- Created the Employee and Department tables.
- Inserted sample records into both tables.
- Practiced different filtering and sorting conditions.
- Performed UPDATE and DELETE operations.
- Practiced transaction control using COMMIT and ROLLBACK.
- Retrieved employee and department details using JOIN.

## Learning Outcome
Understood how to create and manage relational database tables, perform CRUD operations, filter and sort records, maintain relationships