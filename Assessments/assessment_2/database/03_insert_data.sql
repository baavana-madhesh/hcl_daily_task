USE OnlineCourseDB;

-- ============================================
-- INSERT 10 STUDENTS
-- ============================================

INSERT INTO Student VALUES
(1, 'Arun Kumar', 'CSE', 'arun@gmail.com', '2024-06-10'),
(2, 'Priya Sharma', 'IT', 'priya@gmail.com', '2024-06-12'),
(3, 'Karthik Raj', 'ECE', 'karthik@gmail.com', '2024-06-15'),
(4, 'Divya S', 'CSE', 'divya@gmail.com', '2024-06-18'),
(5, 'Rahul M', 'EEE', 'rahul@gmail.com', '2024-06-20'),
(6, 'Sneha R', 'IT', 'sneha@gmail.com', '2024-06-22'),
(7, 'Vikram P', 'CSE', 'vikram@gmail.com', '2024-06-25'),
(8, 'Meena K', 'ECE', 'meena@gmail.com', '2024-06-28'),
(9, 'Ajay Kumar', 'IT', 'ajay@gmail.com', '2024-07-01'),
(10, 'Nisha R', 'MECH', 'nisha@gmail.com', '2024-07-05');


-- ============================================
-- INSERT 5 COURSES
-- ============================================

INSERT INTO Course VALUES
(101, 'Java Programming', 'Programming', 8000.00),
(102, 'Python Development', 'Programming', 12000.00),
(103, 'Database Management', 'Database', 6000.00),
(104, 'Web Development', 'Web Technology', 18000.00),
(105, 'Data Science', 'Analytics', 25000.00);


-- ============================================
-- INSERT 15 ENROLLMENTS
-- ============================================

INSERT INTO Enrollment VALUES
(1001, 1, 101, '2026-01-05', 'COMPLETED'),
(1002, 1, 102, '2026-01-10', 'ENROLLED'),
(1003, 2, 101, '2026-01-12', 'COMPLETED'),
(1004, 2, 103, '2026-01-15', 'ENROLLED'),
(1005, 3, 101, '2026-01-18', 'ENROLLED'),
(1006, 3, 104, '2026-01-20', 'COMPLETED'),
(1007, 4, 101, '2026-02-01', 'COMPLETED'),
(1008, 4, 105, '2026-02-03', 'ENROLLED'),
(1009, 5, 102, '2026-02-05', 'ENROLLED'),
(1010, 5, 103, '2026-02-08', 'COMPLETED'),
(1011, 6, 102, '2026-02-10', 'ENROLLED'),
(1012, 6, 104, '2026-02-12', 'COMPLETED'),
(1013, 7, 103, '2026-02-15', 'ENROLLED'),
(1014, 8, 104, '2026-02-18', 'ENROLLED'),
(1015, 9, 105, '2026-02-20', 'COMPLETED');


-- ============================================
-- INSERT 15 PAYMENT RECORDS
-- ============================================

INSERT INTO Payment VALUES
(2001, 1001, 8000.00, '2026-01-05', 'SUCCESS'),
(2002, 1002, 12000.00, '2026-01-10', 'PENDING'),
(2003, 1003, 8000.00, '2026-01-12', 'SUCCESS'),
(2004, 1004, 6000.00, '2026-01-15', 'FAILED'),
(2005, 1005, 8000.00, '2026-01-18', 'SUCCESS'),
(2006, 1006, 18000.00, '2026-01-20', 'SUCCESS'),
(2007, 1007, 8000.00, '2026-02-01', 'SUCCESS'),
(2008, 1008, 25000.00, '2026-02-03', 'PENDING'),
(2009, 1009, 12000.00, '2026-02-05', 'SUCCESS'),
(2010, 1010, 6000.00, '2026-02-08', 'SUCCESS'),
(2011, 1011, 12000.00, '2026-02-10', 'FAILED'),
(2012, 1012, 18000.00, '2026-02-12', 'SUCCESS'),
(2013, 1013, 6000.00, '2026-02-15', 'PENDING'),
(2014, 1014, 18000.00, '2026-02-18', 'SUCCESS'),
(2015, 1015, 25000.00, '2026-02-20', 'SUCCESS');


-- ============================================
-- VERIFY RECORDS
-- ============================================

SELECT * FROM Student;
SELECT * FROM Course;
SELECT * FROM Enrollment;
SELECT * FROM Payment;