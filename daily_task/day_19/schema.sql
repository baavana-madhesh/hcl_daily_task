CREATE DATABASE IF NOT EXISTS day19_crud;

USE day19_crud;

CREATE TABLE departments (
    dept_id INT PRIMARY KEY AUTO_INCREMENT,
    dept_name VARCHAR(100) NOT NULL UNIQUE,
    location VARCHAR(100)
);

CREATE TABLE employees (
    emp_id INT PRIMARY KEY AUTO_INCREMENT,
    emp_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE,
    salary DECIMAL(10,2) NOT NULL,
    joining_date DATE,
    dept_id INT,
    is_active BOOLEAN DEFAULT TRUE,

    CONSTRAINT fk_employee_department
    FOREIGN KEY (dept_id)
    REFERENCES departments(dept_id)
);