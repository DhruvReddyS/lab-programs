# Set 7: Cloud MySQL: Product table (insert, update, delete)

**Aim:** Connect to a cloud MySQL database (AWS RDS), create a Product table and show the table after INSERT, UPDATE and DELETE.

> **Shortcut:** `git clone https://github.com/DhruvReddyS/lab-programs.git && cd lab-programs/set07/q2_cloud_mysql_product` gives you all the files ready.

## Code

### product.sql
```sql
CREATE DATABASE IF NOT EXISTS store;
USE store;

-- 1. Create Product table
CREATE TABLE Product (
    product_id INT PRIMARY KEY,
    name VARCHAR(50),
    category VARCHAR(30),
    price DECIMAL(10,2),
    quantity INT
);

-- 2. INSERT
INSERT INTO Product VALUES
(1, 'Laptop',   'Electronics', 55000.00, 10),
(2, 'Mouse',    'Electronics',   500.00, 50),
(3, 'Notebook', 'Stationery',     60.00, 200),
(4, 'Pen',      'Stationery',     20.00, 500);
SELECT * FROM Product;

-- 3. UPDATE
UPDATE Product SET price = 52000.00, quantity = 8 WHERE product_id = 1;
SELECT * FROM Product;

-- 4. DELETE
DELETE FROM Product WHERE product_id = 4;
SELECT * FROM Product;
```

## How to run (Ubuntu)

1. Open a terminal (Ctrl+Alt+T), make a folder for this program and go into it

```bash
mkdir set07_q2
cd set07_q2
```

2. Create each file with the EXACT same name and paste its code (vi: press i to start typing, paste with Ctrl+Shift+V, then press Esc and type :wq and Enter to save and exit. If the pasted code gets extra spaces, type :set paste first, then i)

```bash
vi product.sql
```

3. Create the cloud database (AWS console)

   - RDS → Create database → Standard create → MySQL → Templates: Free tier
   - DB instance identifier: labdb, Master username: admin, set a password
   - Connectivity → Public access: Yes
   - Create. Wait until Status = Available, then copy the Endpoint
   - Open its VPC security group → Edit inbound rules → Add rule: MYSQL/Aurora (3306), Source: My IP (or 0.0.0.0/0 for the lab)

4. Install the MySQL client on Ubuntu

```bash
sudo apt update
sudo apt install -y mysql-client
```

5. Connect (replace ENDPOINT) and paste product.sql

```bash
mysql -h ENDPOINT -P 3306 -u admin -p
```

6. Or run the whole file at once

```bash
mysql -h ENDPOINT -P 3306 -u admin -p -t < product.sql
```

## Output
```text
mysql> CREATE DATABASE IF NOT EXISTS store;
Query OK

mysql> USE store;

mysql> CREATE TABLE Product (
    product_id INT PRIMARY KEY,
    name VARCHAR(50),
    category VARCHAR(30),
    price DECIMAL(10,2),
    quantity INT
);
Query OK

mysql> INSERT INTO Product VALUES
(1, 'Laptop',   'Electronics', 55000.00, 10),
(2, 'Mouse',    'Electronics',   500.00, 50),
(3, 'Notebook', 'Stationery',     60.00, 200),
(4, 'Pen',      'Stationery',     20.00, 500);
Query OK

mysql> SELECT * FROM Product;
+------------+----------+-------------+----------+----------+
| product_id | name     | category    | price    | quantity |
+------------+----------+-------------+----------+----------+
|          1 | Laptop   | Electronics | 55000.00 |       10 |
|          2 | Mouse    | Electronics |   500.00 |       50 |
|          3 | Notebook | Stationery  |    60.00 |      200 |
|          4 | Pen      | Stationery  |    20.00 |      500 |
+------------+----------+-------------+----------+----------+

mysql> UPDATE Product SET price = 52000.00, quantity = 8 WHERE product_id = 1;
Query OK

mysql> SELECT * FROM Product;
+------------+----------+-------------+----------+----------+
| product_id | name     | category    | price    | quantity |
+------------+----------+-------------+----------+----------+
|          1 | Laptop   | Electronics | 52000.00 |        8 |
|          2 | Mouse    | Electronics |   500.00 |       50 |
|          3 | Notebook | Stationery  |    60.00 |      200 |
|          4 | Pen      | Stationery  |    20.00 |      500 |
+------------+----------+-------------+----------+----------+

mysql> DELETE FROM Product WHERE product_id = 4;
Query OK

mysql> SELECT * FROM Product;
+------------+----------+-------------+----------+----------+
| product_id | name     | category    | price    | quantity |
+------------+----------+-------------+----------+----------+
|          1 | Laptop   | Electronics | 52000.00 |        8 |
|          2 | Mouse    | Electronics |   500.00 |       50 |
|          3 | Notebook | Stationery  |    60.00 |      200 |
+------------+----------+-------------+----------+----------+
```

## If something goes wrong
- **Can't connect / timeout**: Add an inbound rule for port 3306 in the RDS security group and make sure Public access = Yes.
- **Access denied**: Check the username (admin) and password you set while creating the database.
