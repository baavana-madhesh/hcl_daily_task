# Day 21 – Views, Indexing & Constraints

## Overview
Learned how to enforce database rules, improve query performance using indexes, and simplify reporting using SQL views.

## Topics Covered

### 1. Constraints
- PRIMARY KEY
- FOREIGN KEY
- UNIQUE
- NOT NULL
- DEFAULT
- CHECK

### 2. Foreign Key Actions
- ON DELETE CASCADE
- ON DELETE SET NULL
- ON DELETE RESTRICT

### 3. Indexing
- Primary Index
- Unique Index
- Composite Index
- B-Tree Index
- Leftmost Prefix Rule
- EXPLAIN query analysis

### 4. Views
- Creating SQL views
- Retrieving data from views
- Filtering view results
- Using views for reporting and security

## Practical Implementation

- Inspected existing table constraints.
- Added CHECK constraints for employee salary and active status.
- Tested UNIQUE, NOT NULL and CHECK constraints using invalid INSERT statements.
- Verified DEFAULT values.
- Created a composite index on `dept_id` and `salary`.
- Compared query execution plans using EXPLAIN before and after indexing.
- Created an employee department reporting view using INNER JOIN.

## Files

- `constraints.sql` – SQL queries for constraints, indexing, EXPLAIN and views.
- `explain_before.png` – Query execution plan before indexing.
- `explain_after.png` – Query execution plan after indexing.

## Database Used
`day_19`

Tables:
- departments
- employees

## Key Learning
Understood how database constraints maintain data integrity, indexes improve query performance, and views simplify complex queries and reporting.

## Technologies
- MySQL
- SQL
- VS Code