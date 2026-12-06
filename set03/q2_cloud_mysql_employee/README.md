# Set 3: Cloud MySQL: Employee table (insert 5 rows, SELECT)

**Aim:** Create a MySQL database on the cloud (AWS RDS), connect to it from Ubuntu, create the Employee table, insert 5 records and SELECT them.

## Code

### employee.sql
```sql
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
```

## How to run (Ubuntu)

1. Create the cloud database (AWS console)

   - RDS → Create database → Standard create → MySQL → Templates: Free tier
   - DB instance identifier: labdb, Master username: admin, set a password
   - Connectivity → Public access: Yes
   - Create. Wait until Status = Available, then copy the Endpoint
   - Open its VPC security group → Edit inbound rules → Add rule: MYSQL/Aurora (3306), Source: My IP (or 0.0.0.0/0 for the lab)

2. Install the MySQL client on Ubuntu

```bash
sudo apt update
sudo apt install -y mysql-client
```

3. Connect (replace ENDPOINT with your RDS endpoint) and paste employee.sql

```bash
mysql -h ENDPOINT -P 3306 -u admin -p
```

4. Or run the whole file at once

```bash
mysql -h ENDPOINT -P 3306 -u admin -p -t < employee.sql
```

## Output
```text
mysql> CREATE DATABASE IF NOT EXISTS company;
Query OK

mysql> USE company;

mysql> CREATE TABLE Employee (
    emp_id INT PRIMARY KEY,
    name VARCHAR(50),
    department VARCHAR(30),
    salary DECIMAL(10,2)
);
Query OK

mysql> INSERT INTO Employee VALUES
(1, 'Arjun',  'HR',      45000.00),
(2, 'Priya',  'IT',      65000.00),
(3, 'Rahul',  'Finance', 55000.00),
(4, 'Sneha',  'IT',      70000.00),
(5, 'Kiran',  'Sales',   40000.00);
Query OK

mysql> SELECT * FROM Employee;
+--------+-------+------------+----------+
| emp_id | name  | department | salary   |
+--------+-------+------------+----------+
|      1 | Arjun | HR         | 45000.00 |
|      2 | Priya | IT         | 65000.00 |
|      3 | Rahul | Finance    | 55000.00 |
|      4 | Sneha | IT         | 70000.00 |
|      5 | Kiran | Sales      | 40000.00 |
+--------+-------+------------+----------+
```
