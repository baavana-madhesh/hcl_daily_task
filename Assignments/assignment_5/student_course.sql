CREATE DATABASE assessment5_db;

USE assessment5_db;

create table Student(student_id int primary key,student_name varchar(100) not null,email varchar(100) unique,age int not null,city varchar(50) not null);

create table Course(course_id int primary key auto_increment,course_name varchar(100) not null,duration int not null,fee decimal(10,2) not null);

create table Enrollment(enrollment_id int primary key auto_increment,student_id int,course_id int,enrollment_date date not null,marks decimal(5,2),foreign key(student_id) references Student(student_id),foreign key(course_id) references Course(course_id));

SHOW TABLES;

DESC Student;
DESC Course;
DESC Enrollment;

INSERT INTO Student (student_id, student_name, email, age, city)
VALUES
(1, 'Arun Kumar', 'arun@gmail.com', 21, 'Chennai'),
(2, 'Priya Sharma', 'priya@gmail.com', 22, 'Bangalore'),
(3, 'Karthik Raj', 'karthik@gmail.com', 20, 'Coimbatore'),
(4, 'Divya S', 'divya@gmail.com', 21, 'Salem'),
(5, 'Rahul Kumar', 'rahul@gmail.com', 23, 'Chennai'),
(6, 'Sneha R', 'sneha@gmail.com', 22, 'Madurai'),
(7, 'Vikram M', 'vikram@gmail.com', 20, 'Bangalore'),
(8, 'Meena K', 'meena@gmail.com', 21, 'Trichy'),
(9, 'Sanjay P', 'sanjay@gmail.com', 24, 'Salem'),
(10, 'Anitha R', 'anitha@gmail.com', 22, 'Erode');

INSERT INTO Course (course_id, course_name, duration, fee)
VALUES
(1, 'Java Full Stack', 6, 15000.00),
(2, 'Python Programming', 4, 10000.00),
(3, 'Web Development', 5, 12000.00),
(4, 'Data Science', 8, 20000.00),
(5, 'Database Management', 3, 8000.00);

INSERT INTO Enrollment
(enrollment_id, student_id, course_id, enrollment_date, marks)
VALUES
(1, 1, 1, '2026-01-10', 85.50),
(2, 1, 3, '2026-01-12', 90.00),
(3, 2, 1, '2026-01-15', 78.00),
(4, 2, 2, '2026-01-18', 88.50),
(5, 3, 2, '2026-02-01', 92.00),
(6, 3, 4, '2026-02-05', 81.50),
(7, 4, 3, '2026-02-10', 75.00),
(8, 5, 1, '2026-02-15', 89.00),
(9, 5, 5, '2026-02-18', 95.00),
(10, 6, 4, '2026-03-01', 87.50),
(11, 7, 2, '2026-03-05', 79.00),
(12, 7, 5, '2026-03-08', 84.00),
(13, 8, 3, '2026-03-12', 91.00),
(14, 9, 1, '2026-03-15', 68.50),
(15, 10, 4, '2026-03-20', 93.00);

SELECT * FROM Student;

SELECT * FROM Course;

SELECT * FROM Enrollment;

-- where
select * from Student where city='Chennai';    

select * from Student where age>21;

-- IN
select * from Student where city IN ('Chennai', 'Bangalore', 'Salem');

-- between
select * from Student where age BETWEEN 20 AND 22;

-- Like
select * from Student where student_name LIKE 'S%';

select * from Student where student_name LIKE '%gmail%';

select * from Student where city in ('Chennai' , 'Salem') and age>20;

-- inner join

select s.student_name, c.course_name, e.enrollment_date
from Student s
inner join Enrollment e
 on s.student_id = e.student_id
inner join Course c
 on e.course_id = c.course_id;

 select s.student_name, c.course_name, e.marks
from Student s
inner join Enrollment e
 on s.student_id = e.student_id 
inner join Course c
    on e.course_id = c.course_id;

-- left join

select s.student_name, c.course_name
from Student s
left join Enrollment e
 on s.student_id = e.student_id
left join Course c
 on e.course_id = c.course_id;

 select  c.course_name, s.student_name, e.marks
from Course c
left join Enrollment e
 on c.course_id = e.course_id
left join Student s
 on e.student_id = s.student_id;

select s.student_name
from student s
inner join Enrollment e
 on s.student_id = e.student_id
 inner join Course c
    on e.course_id = c.course_id
where c.course_name='Java Full Stack';

-- multiple joins
select s.student_name, c.course_name, e.marks
from Student s
inner join Enrollment e
 on s.student_id = e.student_id 
inner join Course c
    on e.course_id = c.course_id
    where marks>85;

-- group by

select c.course_name,count(s.student_id) as total_students
from Course c
inner join Enrollment e
 on c.course_id = e.course_id
inner join Student s
    on e.student_id = s.student_id
group by c.course_name;

-- count
select count(enrollment_id) as total_enrollments 
from Enrollment;

-- avg
select avg(marks) from enrollment;

-- group by +avg
select c.course_name,avg(e.marks) as avg_marks
from course c
inner join enrollment e
on c.course_id=e.enrollment_id
group by c.course_name;

-- having +count
select c.course_name
from course c
inner join enrollment e
on c.course_id=e.course_id
inner join student s
on s.student_id=e.student_id
group by c.course_name
having count(*)>2;

-- having +avg
select c.course_name
from course c
inner join enrollment e
on c.course_id=e.course_id
group by c.course_name
having avg(e.marks)>85;

-- Create test database
CREATE DATABASE transaction_test_db;

USE transaction_test_db;


-- Create BankAccount table
CREATE TABLE BankAccount (
    account_id INT PRIMARY KEY,
    account_holder VARCHAR(100),
    balance DECIMAL(10,2)
) ENGINE = InnoDB;


-- Insert two accounts
INSERT INTO BankAccount
(account_id, account_holder, balance)
VALUES
(1, 'Arun', 10000.00),
(2, 'Priya', 15000.00);


-- Check initial balances
SELECT * FROM BankAccount;

START TRANSACTION;

-- Deduct 2000 from Arun
UPDATE BankAccount
SET balance = balance - 2000
WHERE account_id = 1;

-- Add 2000 to Priya
UPDATE BankAccount
SET balance = balance + 2000
WHERE account_id = 2;

-- Save changes permanently
COMMIT;

-- Check balances after COMMIT
SELECT * FROM BankAccount;



START TRANSACTION;

-- Deduct 3000 from Arun
UPDATE BankAccount
SET balance = balance - 3000
WHERE account_id = 1;

-- Add 3000 to Priya
UPDATE BankAccount
SET balance = balance + 3000
WHERE account_id = 2;

-- Undo the transaction
ROLLBACK;

-- Check balances after ROLLBACK
SELECT * FROM BankAccount;