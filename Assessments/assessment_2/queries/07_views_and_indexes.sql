USE OnlineCourseDB;

-- ============================================
-- TASK 10: CREATE VIEW
-- ============================================

CREATE VIEW StudentCoursePaymentView AS

SELECT
    s.student_name,
    c.course_name,
    e.enrollment_date,
    p.payment_status
FROM Student s

INNER JOIN Enrollment e
    ON s.student_id = e.student_id

INNER JOIN Course c
    ON e.course_id = c.course_id

LEFT JOIN Payment p
    ON e.enrollment_id = p.enrollment_id;


-- Retrieve records from VIEW

SELECT *
FROM StudentCoursePaymentView;


-- ============================================
-- TASK 11: CREATE INDEX
-- ============================================

CREATE INDEX idx_enrollment_student
ON Enrollment(student_id);


-- Verify INDEX

SHOW INDEX FROM Enrollment;


-- Demonstrate indexed search

SELECT *
FROM Enrollment
WHERE student_id = 1;