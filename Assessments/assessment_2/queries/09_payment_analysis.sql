USE OnlineCourseDB;

-- ============================================
-- TASK 13: STUDENTS WHO ENROLLED BUT
-- HAVE NOT COMPLETED PAYMENT
-- ============================================

SELECT
    s.student_id,
    s.student_name,
    c.course_name,
    e.enrollment_id,
    c.course_fee
FROM Student s

INNER JOIN Enrollment e
    ON s.student_id = e.student_id

INNER JOIN Course c
    ON e.course_id = c.course_id

WHERE NOT EXISTS (
    SELECT 1
    FROM Payment p
    WHERE p.enrollment_id = e.enrollment_id
      AND p.payment_status = 'SUCCESS'
);


-- ============================================
-- ADDITIONAL: ENROLLMENTS WITHOUT PAYMENT RECORDS
-- ============================================

SELECT
    s.student_id,
    s.student_name,
    e.enrollment_id
FROM Student s

INNER JOIN Enrollment e
    ON s.student_id = e.student_id

LEFT JOIN Payment p
    ON e.enrollment_id = p.enrollment_id

WHERE p.payment_id IS NULL;


-- ============================================
-- ADDITIONAL: SUCCESSFUL PAYMENT DETAILS
-- ============================================

SELECT
    s.student_name,
    c.course_name,
    p.amount,
    p.payment_date,
    p.payment_status
FROM Student s

INNER JOIN Enrollment e
    ON s.student_id = e.student_id

INNER JOIN Course c
    ON e.course_id = c.course_id

INNER JOIN Payment p
    ON e.enrollment_id = p.enrollment_id

WHERE p.payment_status = 'SUCCESS';


-- ============================================
-- ADDITIONAL: PAYMENT STATUS SUMMARY
-- ============================================

SELECT
    payment_status,
    COUNT(*) AS total_payments,
    SUM(amount) AS total_amount
FROM Payment
GROUP BY payment_status;