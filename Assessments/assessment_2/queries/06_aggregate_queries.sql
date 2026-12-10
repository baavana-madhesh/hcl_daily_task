USE OnlineCourseDB;

-- ============================================
-- TASK 7: COURSE-WISE ENROLLMENT REPORT
-- GROUP BY + COUNT
-- ============================================

SELECT
    c.course_id,
    c.course_name,
    COUNT(e.enrollment_id) AS total_enrollments
FROM Course c
LEFT JOIN Enrollment e
    ON c.course_id = e.course_id
GROUP BY
    c.course_id,
    c.course_name
ORDER BY c.course_id;


-- ============================================
-- TASK 8: COURSES HAVING MORE THAN 3 ENROLLMENTS
-- HAVING
-- ============================================

SELECT
    c.course_id,
    c.course_name,
    COUNT(e.enrollment_id) AS total_enrollments
FROM Course c
INNER JOIN Enrollment e
    ON c.course_id = e.course_id
GROUP BY
    c.course_id,
    c.course_name
HAVING COUNT(e.enrollment_id) > 3;


-- ============================================
-- TASK 9: TOTAL REVENUE FROM SUCCESSFUL PAYMENTS
-- SUM
-- ============================================

SELECT
    SUM(amount) AS total_revenue
FROM Payment
WHERE payment_status = 'SUCCESS';


-- ============================================
-- ADDITIONAL AGGREGATE QUERIES
-- ============================================

-- Average course fee

SELECT AVG(course_fee) AS average_course_fee
FROM Course;


-- Total number of students

SELECT COUNT(*) AS total_students
FROM Student;


-- Maximum course fee

SELECT MAX(course_fee) AS maximum_course_fee
FROM Course;


-- Minimum course fee

SELECT MIN(course_fee) AS minimum_course_fee
FROM Course;