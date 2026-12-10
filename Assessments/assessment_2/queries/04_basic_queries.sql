USE OnlineCourseDB;

-- ============================================
-- TASK 3: STUDENTS FROM A PARTICULAR DEPARTMENT
-- ============================================

SELECT *
FROM Student
WHERE department = 'CSE';


-- ============================================
-- TASK 4: COURSES WITH FEES BETWEEN 5000 AND 20000
-- ============================================

SELECT *
FROM Course
WHERE course_fee BETWEEN 5000 AND 20000;


-- ============================================
-- ADDITIONAL CRUD OPERATIONS
-- ============================================

-- CREATE: Insert a new student

INSERT INTO Student VALUES
(11, 'Sanjay Kumar', 'CSE', 'sanjay@gmail.com', '2026-03-01');


-- READ: Retrieve the inserted student

SELECT *
FROM Student
WHERE student_id = 11;


-- UPDATE: Change department

UPDATE Student
SET department = 'IT'
WHERE student_id = 11;


-- Verify UPDATE

SELECT *
FROM Student
WHERE student_id = 11;


-- DELETE: Remove student

DELETE FROM Student
WHERE student_id = 11;


-- Verify DELETE

SELECT *
FROM Student
WHERE student_id = 11;