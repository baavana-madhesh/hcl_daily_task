USE OnlineCourseDB;

-- ============================================
-- 1. STUDENT TABLE
-- ============================================

CREATE TABLE Student (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    department VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    admission_date DATE NOT NULL
);

-- ============================================
-- 2. COURSE TABLE
-- ============================================

CREATE TABLE Course (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL,
    course_fee DECIMAL(10,2) NOT NULL,

    CONSTRAINT chk_course_fee
    CHECK (course_fee >= 0)
);

-- ============================================
-- 3. ENROLLMENT TABLE
-- ============================================

CREATE TABLE Enrollment (
    enrollment_id INT PRIMARY KEY,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    enrollment_date DATE NOT NULL,
    status VARCHAR(20) NOT NULL,

    CONSTRAINT chk_enrollment_status
    CHECK (status IN ('ENROLLED', 'COMPLETED', 'CANCELLED')),

    CONSTRAINT uq_student_course
    UNIQUE (student_id, course_id),

    CONSTRAINT fk_enrollment_student
    FOREIGN KEY (student_id)
    REFERENCES Student(student_id),

    CONSTRAINT fk_enrollment_course
    FOREIGN KEY (course_id)
    REFERENCES Course(course_id)
);

-- ============================================
-- 4. PAYMENT TABLE
-- ============================================

CREATE TABLE Payment (
    payment_id INT PRIMARY KEY,
    enrollment_id INT NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    payment_date DATE,
    payment_status VARCHAR(20) NOT NULL,

    CONSTRAINT chk_payment_amount
    CHECK (amount >= 0),

    CONSTRAINT chk_payment_status
    CHECK (payment_status IN ('SUCCESS', 'PENDING', 'FAILED')),

    CONSTRAINT fk_payment_enrollment
    FOREIGN KEY (enrollment_id)
    REFERENCES Enrollment(enrollment_id)
);

-- ============================================
-- VERIFY TABLES
-- ============================================

SHOW TABLES;

DESC Student;
DESC Course;
DESC Enrollment;
DESC Payment;