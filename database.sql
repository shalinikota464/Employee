CREATE DATABASE employee_management_db;

USE employee_management_db;

CREATE TABLE employees (
    employee_id INT PRIMARY KEY,
    employee_name VARCHAR(100),
    department VARCHAR(50),
    email VARCHAR(100),
    salary DOUBLE
);

INSERT INTO employees VALUES
(101, 'Rahul', 'IT', 'rahul@gmail.com', 45000),
(102, 'Priya', 'HR', 'priya@gmail.com', 35000),
(103, 'Arun', 'IT', 'arun@gmail.com', 55000),
(104, 'Sneha', 'Finance', 'sneha@gmail.com', 40000),
(105, 'Kiran', 'Sales', 'kiran@gmail.com', 30000);