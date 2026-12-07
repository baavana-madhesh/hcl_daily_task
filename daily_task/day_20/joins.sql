
-- ============================================================
-- HCL DAILY TASK - DAY 20
-- TOPIC: JOINS AND AGGREGATIONS
-- DATABASE: day_19
-- ============================================================

USE day19_crud;


-- ============================================================
-- SECTION 1: INNER JOIN
-- ============================================================

-- 1. Display employee names and department names.

SELECT e.emp_name, d.dept_name
FROM employees e
INNER JOIN departments d
ON e.dept_id = d.dept_id;


-- 2. Display employee ID, name, salary,
-- department name and department location.

SELECT e.emp_id, e.emp_name, e.salary,
       d.dept_name, d.location
FROM employees e
INNER JOIN departments d
ON e.dept_id = d.dept_id;


-- ============================================================
-- SECTION 2: LEFT JOIN
-- ============================================================

-- 3. Display all departments and their employees.

SELECT d.dept_name, e.emp_name
FROM departments d
LEFT JOIN employees e
ON d.dept_id = e.dept_id;


-- 4. Find departments without employees.

SELECT d.dept_id, d.dept_name
FROM departments d
LEFT JOIN employees e
ON d.dept_id = e.dept_id
WHERE e.emp_id IS NULL;


-- ============================================================
-- SECTION 3: RIGHT JOIN
-- ============================================================

-- 5. Display all employees and their department details.

SELECT e.emp_name, d.dept_name, d.location
FROM departments d
RIGHT JOIN employees e
ON d.dept_id = e.dept_id;


-- ============================================================
-- SECTION 4: FULL OUTER JOIN USING UNION
-- ============================================================

-- 6. Display all departments and employees,
-- including unmatched records.

SELECT d.dept_id, d.dept_name, e.emp_name
FROM departments d
LEFT JOIN employees e
ON d.dept_id = e.dept_id

UNION

SELECT d.dept_id, d.dept_name, e.emp_name
FROM departments d
RIGHT JOIN employees e
ON d.dept_id = e.dept_id;


-- ============================================================
-- SECTION 5: GROUP BY AND AGGREGATE FUNCTIONS
-- ============================================================

-- 7. Count employees in each department.

SELECT d.dept_name, COUNT(e.emp_id) AS employee_count
FROM departments d
LEFT JOIN employees e
ON d.dept_id = e.dept_id
GROUP BY d.dept_id, d.dept_name;


-- 8. Calculate total salary for each department.

SELECT d.dept_name, SUM(e.salary) AS total_salary
FROM departments d
INNER JOIN employees e
ON d.dept_id = e.dept_id
GROUP BY d.dept_id, d.dept_name;


-- 9. Calculate average salary in each department.

SELECT d.dept_name, AVG(e.salary) AS average_salary
FROM departments d
INNER JOIN employees e
ON d.dept_id = e.dept_id
GROUP BY d.dept_id, d.dept_name;


-- 10. Find minimum and maximum salary in each department.

SELECT d.dept_name,
       MIN(e.salary) AS minimum_salary,
       MAX(e.salary) AS maximum_salary
FROM departments d
INNER JOIN employees e
ON d.dept_id = e.dept_id
GROUP BY d.dept_id, d.dept_name;


-- ============================================================
-- SECTION 6: WHERE VS HAVING
-- ============================================================

-- 11. Display departments having average salary above 50000.

SELECT d.dept_name, AVG(e.salary) AS average_salary
FROM departments d
INNER JOIN employees e
ON d.dept_id = e.dept_id
GROUP BY d.dept_id, d.dept_name
HAVING AVG(e.salary) > 50000;


-- 12. Count active employees in each department.

SELECT d.dept_name, COUNT(e.emp_id) AS active_employees
FROM departments d
INNER JOIN employees e
ON d.dept_id = e.dept_id
WHERE e.is_active = TRUE
GROUP BY d.dept_id, d.dept_name;


-- 13. Find departments having more than 5 employees.

SELECT d.dept_name, COUNT(e.emp_id) AS employee_count
FROM departments d
INNER JOIN employees e
ON d.dept_id = e.dept_id
GROUP BY d.dept_id, d.dept_name
HAVING COUNT(e.emp_id) > 5;


-- ============================================================
-- SECTION 7: COUNT(*) VS COUNT(column)
-- ============================================================

-- 14. Count all employee records.

SELECT COUNT(*) AS total_employees
FROM employees;


-- 15. Count employees with a non-NULL department ID.

SELECT COUNT(dept_id) AS employees_with_department
FROM employees;


-- ============================================================
-- SECTION 8: SELF JOIN
-- ============================================================

-- Add manager_id column for self JOIN practice.

ALTER TABLE employees
ADD COLUMN manager_id INT NULL;

-- Assign managers.

UPDATE employees SET manager_id = NULL WHERE emp_id = 1;
UPDATE employees SET manager_id = 1 WHERE emp_id IN (2, 3, 4, 5);
UPDATE employees SET manager_id = 2 WHERE emp_id IN (6, 7, 8, 9, 10);
UPDATE employees SET manager_id = 3 WHERE emp_id IN (11, 12, 13, 14, 15);
UPDATE employees SET manager_id = 5 WHERE emp_id IN (16, 17, 18, 19, 20);
UPDATE employees SET manager_id = 9 WHERE emp_id IN (21, 22, 23, 24, 25);
UPDATE employees SET manager_id = 11 WHERE emp_id IN (26, 27, 28, 29, 30);


-- 16. Display employee names and their manager names.

SELECT e.emp_name AS employee,
       m.emp_name AS manager
FROM employees e
LEFT JOIN employees m
ON e.manager_id = m.emp_id;


-- ============================================================
-- SECTION 9: ADDITIONAL REPORTING QUERIES
-- ============================================================

-- 17. Find departments with more than 5 active employees.

SELECT d.dept_name, COUNT(e.emp_id) AS active_employees
FROM departments d
INNER JOIN employees e
ON d.dept_id = e.dept_id
WHERE e.is_active = TRUE
GROUP BY d.dept_id, d.dept_name
HAVING COUNT(e.emp_id) > 5;


-- 18. Find total salary paid to active employees
-- in each department.

SELECT d.dept_name, SUM(e.salary) AS active_salary
FROM departments d
INNER JOIN employees e
ON d.dept_id = e.dept_id
WHERE e.is_active = TRUE
GROUP BY d.dept_id, d.dept_name;


-- 19. Find departments whose total salary exceeds 200000.

SELECT d.dept_name, SUM(e.salary) AS total_salary
FROM departments d
INNER JOIN employees e
ON d.dept_id = e.dept_id
GROUP BY d.dept_id, d.dept_name
HAVING SUM(e.salary) > 200000;


-- 20. Display employee count and average salary
-- for each department, ordered by average salary.

SELECT d.dept_name,
       COUNT(e.emp_id) AS employee_count,
       AVG(e.salary) AS average_salary
FROM departments d
LEFT JOIN employees e
ON d.dept_id = e.dept_id
GROUP BY d.dept_id, d.dept_name
ORDER BY average_salary DESC;


-- ============================================================
-- END OF DAY 20
-- ============================================================
