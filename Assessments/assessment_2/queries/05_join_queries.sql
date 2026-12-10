USE OnlineCourseDB;

-- ============================================
-- TASK 5: STUDENTS ENROLLED IN MULTIPLE COURSES
-- INNER JOIN + GROUP BY + HAVING
-- ============================================

SELECT
    s.student_id,
    s.student_name,
    COUNT(e.course_id) AS total_courses
FROM Student s
INNER JOIN Enrollment e
    ON s.student_id = e.student_id
GROUP BY
    s.student_id,
    s.student_name
HAVING COUNT(e.course_id) > 1;


-- ============================================
-- TASK 6: ALL STUDENTS INCLUDING NON-ENROLLED
-- LEFT JOIN
-- ============================================

SELECT
    s.student_id,
    s.student_name,
    e.enrollment_id,
    e.course_id,
    e.status
FROM Student s
LEFT JOIN Enrollment e
    ON s.student_id = e.student_id
ORDER BY s.student_id;


-- ============================================
-- ADDITIONAL: STUDENT AND COURSE DETAILS
-- ============================================

SELECT
    s.student_name,
    c.course_name,
    e.enrollment_date,
    e.status
FROM Student s
INNER JOIN Enrollment e
    ON s.student_id = e.student_id
INNER JOIN Course c
    ON e.course_id = c.course_id;