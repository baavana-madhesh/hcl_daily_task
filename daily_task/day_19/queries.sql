USE day19_crud;

-- Display all employees
SELECT * FROM employees;

-- Display selected columns
SELECT emp_id, emp_name, salary
FROM employees;

-- Display all departments
SELECT * FROM departments;

-- Employees earning more than 50000
SELECT * FROM employees
WHERE salary > 50000;

-- Employees earning between 40000 and 70000
SELECT * FROM employees
WHERE salary BETWEEN 40000 AND 70000;

-- Employees from departments 1, 2 and 4
SELECT * FROM employees
WHERE dept_id IN (1, 2, 4);

-- Employees whose names start with A
SELECT * FROM employees
WHERE emp_name LIKE 'A%';

-- Employees whose names contain 'an'
SELECT * FROM employees
WHERE emp_name LIKE '%an%';

-- Active employees
SELECT * FROM employees
WHERE is_active = TRUE;

-- Highest salary first
SELECT * FROM employees
ORDER BY salary DESC;

-- Lowest salary first
SELECT * FROM employees
ORDER BY salary ASC;

-- Top 5 highest-paid employees
SELECT * FROM employees
ORDER BY salary DESC
LIMIT 5;

-- Second and third highest-paid employees
SELECT * FROM employees
ORDER BY salary DESC
LIMIT 1 OFFSET 1;

-- Update one employee's salary
UPDATE employees
SET salary = 60000
WHERE emp_id = 1;

-- Update multiple columns
UPDATE employees
SET salary = 70000,
    dept_id = 2
WHERE emp_id = 2;

-- Increase salary by 5% for department 1
UPDATE employees
SET salary = salary * 1.05
WHERE dept_id = 1;

-- Delete one employee
DELETE FROM employees
WHERE emp_id = 30;

-- Delete inactive employees
-- Review affected rows before executing
DELETE FROM employees
WHERE is_active = FALSE;

-- Begin transaction
START TRANSACTION;

-- Update employee salary
UPDATE employees
SET salary = 100000
WHERE emp_id = 1;

-- Verify
SELECT * FROM employees
WHERE emp_id = 1;

-- Undo changes
ROLLBACK;