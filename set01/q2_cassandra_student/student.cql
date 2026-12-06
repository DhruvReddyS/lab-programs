-- 1. Create keyspace
CREATE KEYSPACE IF NOT EXISTS college
WITH replication = {'class': 'SimpleStrategy', 'replication_factor': 1};

USE college;

-- 2. Create Student table
CREATE TABLE IF NOT EXISTS student (
    id INT PRIMARY KEY,
    name TEXT,
    branch TEXT,
    marks INT
);

-- 3. INSERT
INSERT INTO student (id, name, branch, marks) VALUES (1, 'Arjun', 'CSE', 85);
INSERT INTO student (id, name, branch, marks) VALUES (2, 'Priya', 'ECE', 78);
INSERT INTO student (id, name, branch, marks) VALUES (3, 'Rahul', 'IT', 92);
INSERT INTO student (id, name, branch, marks) VALUES (4, 'Sneha', 'CSE', 88);

-- 4. SELECT
SELECT * FROM student;
SELECT * FROM student WHERE id = 3;

-- 5. UPDATE
UPDATE student SET marks = 95 WHERE id = 2;
SELECT * FROM student WHERE id = 2;

-- 6. DELETE
DELETE FROM student WHERE id = 4;
SELECT * FROM student;
