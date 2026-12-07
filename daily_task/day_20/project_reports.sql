
-- ============================================================
-- HCL DAILY TASK - DAY 20
-- PROJECT REPORTS
-- Project: JFS-57 Mentor-Mentee Platform
-- ============================================================

USE mentor_mentee_db;


-- ============================================================
-- REPORT 1: Mentor expertise report
-- Business requirement:
-- Display each mentor and their total number of skills.
-- ============================================================

SELECT
    m.mentor_id,
    au.full_name AS mentor_name,
    COUNT(ms.skill_id) AS total_skills
FROM mentor m
INNER JOIN app_user au
    ON m.user_id = au.user_id
LEFT JOIN mentor_skill ms
    ON m.mentor_id = ms.mentor_id
GROUP BY m.mentor_id, au.full_name
ORDER BY total_skills DESC;


-- ============================================================
-- REPORT 2: Course enrollment report
-- Business requirement:
-- Display each course and its total number of enrollments.
-- Include courses with zero enrollments.
-- ============================================================

SELECT
    c.course_id,
    c.course_name,
    COUNT(e.enrollment_id) AS total_enrollments
FROM course c
LEFT JOIN enrollment e
    ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
ORDER BY total_enrollments DESC;


-- ============================================================
-- REPORT 3: Mentor session report
-- Business requirement:
-- Display each mentor and their total booked sessions.
-- ============================================================

SELECT
    m.mentor_id,
    au.full_name AS mentor_name,
    COUNT(s.session_id) AS total_sessions
FROM mentor m
INNER JOIN app_user au
    ON m.user_id = au.user_id
LEFT JOIN session s
    ON m.mentor_id = s.mentor_id
GROUP BY m.mentor_id, au.full_name
ORDER BY total_sessions DESC;


-- ============================================================
-- REPORT 4: Payment analytics
-- Business requirement:
-- Display total successful payment amount for each mentor.
-- ============================================================

SELECT
    m.mentor_id,
    au.full_name AS mentor_name,
    SUM(p.amount) AS total_earnings
FROM mentor m
INNER JOIN app_user au
    ON m.user_id = au.user_id
INNER JOIN payment p
    ON m.mentor_id = p.mentor_id
WHERE p.payment_status = 'SUCCESS'
GROUP BY m.mentor_id, au.full_name
ORDER BY total_earnings DESC;


-- ============================================================
-- REPORT 5: Assessment and certificate report
-- Business requirement:
-- Display each course and the number of certificates issued.
-- ============================================================

SELECT
    c.course_id,
    c.course_name,
    COUNT(cert.certificate_id) AS certificates_issued
FROM course c
LEFT JOIN enrollment e
    ON c.course_id = e.course_id
LEFT JOIN certificate cert
    ON e.enrollment_id = cert.enrollment_id
GROUP BY c.course_id, c.course_name
ORDER BY certificates_issued DESC;


-- ============================================================
-- END OF PROJECT REPORTS
-- ============================================================
