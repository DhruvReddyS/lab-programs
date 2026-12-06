CREATE DATABASE IF NOT EXISTS store;
USE store;

CREATE TABLE Product (
    product_id INT PRIMARY KEY,
    name VARCHAR(50),
    category VARCHAR(30),
    price DECIMAL(10,2),
    quantity INT
);

INSERT INTO Product VALUES
(1, 'Laptop',   'Electronics', 55000.00, 10),
(2, 'Mouse',    'Electronics',   500.00, 50),
(3, 'Notebook', 'Stationery',     60.00, 200),
(4, 'Pen',      'Stationery',     20.00, 500);
SELECT * FROM Product;

UPDATE Product SET price = 52000.00, quantity = 8 WHERE product_id = 1;
SELECT * FROM Product;

DELETE FROM Product WHERE product_id = 4;
SELECT * FROM Product;
