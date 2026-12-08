
-- Day 21: Views, Indexing & Constraints
-- Database: day_19

USE day_19;

-- Existing table structures
SHOW CREATE TABLE departments;
SHOW CREATE TABLE employees;

-- Add CHECK constraints
ALTER TABLE employees
ADD CONSTRAINT chk_employee_salary
CHECK (salary > 0);

ALTER TABLE employees
ADD CONSTRAINT chk_employee_active
CHECK (is_active IN (0, 1));

-- Test UNIQUE constraint
-- Expected: Duplicate entry error
INSERT INTO departments (dept_name, location)
VALUES ('Development', 'Chennai');

-- Test NOT NULL constraint
-- Expected: Cannot be null error
INSERT INTO employees (emp_name, salary)
VALUES (NULL, 30000);

-- Test CHECK constraint: salary
-- Expected: Check constraint violation
INSERT INTO employees
(emp_name, email, salary, dept_id)
VALUES ('Test User', 'test1@gmail.com', -5000, 1);

-- Test CHECK constraint: is_active
-- Expected: Check constraint violation
INSERT INTO employees
(emp_name, email, salary, dept_id, is_active)
VALUES ('Test User', 'test2@gmail.com', 25000, 1, 5);

-- Test DEFAULT constraint
INSERT INTO employees
(emp_name, email, salary, dept_id)
VALUES ('Default Test', 'default@gmail.com', 30000, 1);

SELECT emp_name, is_active
FROM employees
WHERE email = 'default@gmail.com';

-- EXPLAIN before indexing
EXPLAIN
SELECT *
FROM employees
WHERE dept_id = 1
AND salary > 40000;

-- Create composite index
CREATE INDEX idx_dept_salary
ON employees(dept_id, salary);

-- Check indexes
SHOW INDEX FROM employees;

-- EXPLAIN after indexing
EXPLAIN
SELECT *
FROM employees
WHERE dept_id = 1
AND salary > 40000;

-- Create reporting view
CREATE VIEW employee_department_report AS
SELECT
    e.emp_id,
    e.emp_name,
    e.email,
    e.salary,
    d.dept_name,
    d.location
FROM employees e
INNER JOIN departments d
    ON e.dept_id = d.dept_id;

-- Display reporting view
SELECT *
FROM employee_department_report;

-- Filter reporting view
SELECT emp_name, salary, dept_name
FROM employee_department_report
WHERE salary > 40000;
