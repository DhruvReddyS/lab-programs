CREATE DATABASE IF NOT EXISTS company;
USE company;

-- 1. Create Employee table
CREATE TABLE Employee (
    emp_id INT PRIMARY KEY,
    name VARCHAR(50),
    department VARCHAR(30),
    salary DECIMAL(10,2)
);

-- 2. Insert 5 records
INSERT INTO Employee VALUES
(1, 'Arjun',  'HR',      45000.00),
(2, 'Priya',  'IT',      65000.00),
(3, 'Rahul',  'Finance', 55000.00),
(4, 'Sneha',  'IT',      70000.00),
(5, 'Kiran',  'Sales',   40000.00);

-- 3. Retrieve with SELECT
SELECT * FROM Employee;
