
USE day19_crud;

INSERT INTO departments (dept_name, location)
VALUES
('Development', 'Bangalore'),
('Testing', 'Chennai'),
('HR', 'Coimbatore'),
('Finance', 'Bangalore'),
('Marketing', 'Hyderabad');


INSERT INTO employees
(emp_name, email, salary, joining_date, dept_id, is_active)
VALUES
('Arun', 'arun@gmail.com', 45000, '2024-01-10', 1, TRUE),
('Bala', 'bala@gmail.com', 55000, '2023-05-15', 1, TRUE),
('Anitha', 'anitha@gmail.com', 60000, '2022-08-20', 2, TRUE),
('David', 'david@gmail.com', 35000, '2025-02-01', 3, TRUE),
('Kavin', 'kavin@gmail.com', 75000, '2021-06-12', 4, TRUE),
('Ajay', 'ajay@gmail.com', 50000, '2024-03-18', 2, TRUE),
('Priya', 'priya@gmail.com', 65000, '2023-11-25', 5, TRUE),
('Divya', 'divya@gmail.com', 40000, '2025-01-05', 3, TRUE),
('Anand', 'anand@gmail.com', 80000, '2020-07-14', 4, TRUE),
('Ram', 'ram@gmail.com', 30000, '2025-06-30', 5, TRUE),
('Aakash', 'aakash@gmail.com', 72000, '2022-03-10', 1, TRUE),
('Meena', 'meena@gmail.com', 48000, '2023-09-12', 2, TRUE),
('Karthik', 'karthik@gmail.com', 58000, '2021-12-01', 1, TRUE),
('Sneha', 'sneha@gmail.com', 62000, '2024-05-20', 5, TRUE),
('Vijay', 'vijay@gmail.com', 39000, '2025-04-15', 3, FALSE),
('Nithya', 'nithya@gmail.com', 85000, '2020-11-11', 4, TRUE),
('Aravind', 'aravind@gmail.com', 52000, '2023-02-17', 1, TRUE),
('Keerthi', 'keerthi@gmail.com', 46000, '2024-08-08', 2, TRUE),
('Mohan', 'mohan@gmail.com', 67000, '2022-06-25', 4, TRUE),
('Lakshmi', 'lakshmi@gmail.com', 41000, '2025-03-03', 3, TRUE),
('Sanjay', 'sanjay@gmail.com', 90000, '2020-01-19', 1, TRUE),
('Deepa', 'deepa@gmail.com', 57000, '2023-07-07', 5, TRUE),
('Ravi', 'ravi@gmail.com', 33000, '2025-05-12', 2, FALSE),
('Swetha', 'swetha@gmail.com', 76000, '2021-09-09', 4, TRUE),
('Manoj', 'manoj@gmail.com', 49000, '2024-02-22', 3, TRUE),
('Abinaya', 'abinaya@gmail.com', 63000, '2022-10-30', 5, TRUE),
('Prakash', 'prakash@gmail.com', 54000, '2023-04-04', 1, TRUE),
('Harini', 'harini@gmail.com', 44000, '2024-12-12', 2, TRUE),
('Gokul', 'gokul@gmail.com', 71000, '2021-04-18', 4, TRUE),
('Varsha', 'varsha@gmail.com', 38000, '2025-07-21', 5, FALSE);
