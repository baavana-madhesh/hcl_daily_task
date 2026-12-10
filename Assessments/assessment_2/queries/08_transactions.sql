USE OnlineCourseDB;

-- ============================================
-- TASK 12: TRANSACTION USING ROLLBACK
-- ============================================

START TRANSACTION;

-- Modify course fee

UPDATE Course
SET course_fee = 9000.00
WHERE course_id = 101;

-- Check modified value

SELECT *
FROM Course
WHERE course_id = 101;

-- Undo the modification

ROLLBACK;

-- Verify original value is restored

SELECT *
FROM Course
WHERE course_id = 101;


-- ============================================
-- TRANSACTION USING COMMIT
-- ============================================

START TRANSACTION;

-- Modify course fee

UPDATE Course
SET course_fee = 8500.00
WHERE course_id = 101;

-- Check modified value

SELECT *
FROM Course
WHERE course_id = 101;

-- Permanently save the modification

COMMIT;

-- Verify committed value

SELECT *
FROM Course
WHERE course_id = 101;