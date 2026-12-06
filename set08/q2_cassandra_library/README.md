# Set 8: Cassandra: Library table, retrieve books by author

**Aim:** Create a Library table, insert books, add an index on author and query books by author.

> **Shortcut:** `git clone https://github.com/DhruvReddyS/lab-programs.git && cd lab-programs/set08/q2_cassandra_library` gives you all the files ready.

## Code

### library.cql
```sql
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
```

## How to run (Ubuntu)

1. Open a terminal (Ctrl+Alt+T), make a folder for this program and go into it

```bash
mkdir set08_q2
cd set08_q2
```

2. Create each file with the EXACT same name and paste its code (vi: press i to start typing, paste with Ctrl+Shift+V, then press Esc and type :wq and Enter to save and exit. If the pasted code gets extra spaces, type :set paste first, then i)

```bash
vi library.cql
```

3. Start Cassandra and open cqlsh (if cqlsh is already installed in your lab, just type cqlsh)

```bash
sudo apt update
sudo apt install -y docker.io
sudo docker run -d --name cassandra -p 9042:9042 cassandra:4.1
# wait about 1 minute for Cassandra to start, then:
sudo docker exec -it cassandra cqlsh
```

4. Paste the commands from library.cql one by one into cqlsh

5. Or run the whole file at once

```bash
sudo docker exec -i cassandra cqlsh < library.cql
```

## Output
```text
cqlsh> CREATE KEYSPACE IF NOT EXISTS librarydb
WITH replication = {'class': 'SimpleStrategy', 'replication_factor': 1};

cqlsh> USE librarydb;

cqlsh:librarydb> CREATE TABLE IF NOT EXISTS library (
    book_id INT PRIMARY KEY,
    title TEXT,
    author TEXT,
    price DECIMAL
);

cqlsh:librarydb> CREATE INDEX IF NOT EXISTS author_idx ON library (author);

cqlsh:librarydb> INSERT INTO library (book_id, title, author, price) VALUES (101, 'Distributed Systems', 'Tanenbaum', 650.00);

cqlsh:librarydb> INSERT INTO library (book_id, title, author, price) VALUES (102, 'Computer Networks', 'Tanenbaum', 720.50);

cqlsh:librarydb> INSERT INTO library (book_id, title, author, price) VALUES (103, 'Cloud Computing', 'Rajkumar Buyya', 540.00);

cqlsh:librarydb> INSERT INTO library (book_id, title, author, price) VALUES (104, 'Operating Systems', 'Galvin', 800.00);

cqlsh:librarydb> INSERT INTO library (book_id, title, author, price) VALUES (105, 'Mastering Cloud Computing', 'Rajkumar Buyya', 610.00);

cqlsh:librarydb> SELECT * FROM library;
 book_id | author         | price  | title
---------+----------------+--------+---------------------------
     105 | Rajkumar Buyya | 610.00 | Mastering Cloud Computing
     104 |         Galvin | 800.00 |         Operating Systems
     102 |      Tanenbaum | 720.50 |         Computer Networks
     101 |      Tanenbaum | 650.00 |       Distributed Systems
     103 | Rajkumar Buyya | 540.00 |           Cloud Computing

(5 rows)

cqlsh:librarydb> SELECT * FROM library WHERE author = 'Tanenbaum';
 book_id | author    | price  | title
---------+-----------+--------+---------------------
     102 | Tanenbaum | 720.50 |   Computer Networks
     101 | Tanenbaum | 650.00 | Distributed Systems

(2 rows)

cqlsh:librarydb> SELECT * FROM library WHERE author = 'Rajkumar Buyya';
 book_id | author         | price  | title
---------+----------------+--------+---------------------------
     105 | Rajkumar Buyya | 610.00 | Mastering Cloud Computing
     103 | Rajkumar Buyya | 540.00 |           Cloud Computing

(2 rows)
```

## If something goes wrong
- **Connection error / cqlsh fails**: Cassandra needs about 1 minute to start. Wait and run the cqlsh command again.
- **permission denied (docker)**: Put sudo in front of the docker command.
