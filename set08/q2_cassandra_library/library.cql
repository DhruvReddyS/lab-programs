-- 1. Create keyspace
CREATE KEYSPACE IF NOT EXISTS librarydb
WITH replication = {'class': 'SimpleStrategy', 'replication_factor': 1};

USE librarydb;

-- 2. Create Library table
CREATE TABLE IF NOT EXISTS library (
    book_id INT PRIMARY KEY,
    title TEXT,
    author TEXT,
    price DECIMAL
);

-- 3. Index on author so we can search by author
CREATE INDEX IF NOT EXISTS author_idx ON library (author);

-- 4. INSERT records
INSERT INTO library (book_id, title, author, price) VALUES (101, 'Distributed Systems', 'Tanenbaum', 650.00);
INSERT INTO library (book_id, title, author, price) VALUES (102, 'Computer Networks', 'Tanenbaum', 720.50);
INSERT INTO library (book_id, title, author, price) VALUES (103, 'Cloud Computing', 'Rajkumar Buyya', 540.00);
INSERT INTO library (book_id, title, author, price) VALUES (104, 'Operating Systems', 'Galvin', 800.00);
INSERT INTO library (book_id, title, author, price) VALUES (105, 'Mastering Cloud Computing', 'Rajkumar Buyya', 610.00);

-- 5. Retrieve all books
SELECT * FROM library;

-- 6. Retrieve books by author
SELECT * FROM library WHERE author = 'Tanenbaum';
SELECT * FROM library WHERE author = 'Rajkumar Buyya';
