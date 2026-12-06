# Set 1: Cassandra: Student table (insert, select, update, delete)

**Aim:** Create a keyspace and a Student table, then run INSERT, SELECT, UPDATE and DELETE in cqlsh.

> **Shortcut:** `git clone https://github.com/DhruvReddyS/lab-programs.git && cd lab-programs/set01/q2_cassandra_student` gives you all the files ready.

## Code

### student.cql
```sql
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
```

## How to run (Ubuntu)

1. Open a terminal (Ctrl+Alt+T), make a folder for this program and go into it

```bash
mkdir set01_q2
cd set01_q2
```

2. Create each file with the EXACT same name and paste its code (vi: press i to start typing, paste with Ctrl+Shift+V, then press Esc and type :wq and Enter to save and exit. If the pasted code gets extra spaces, type :set paste first, then i)

```bash
vi student.cql
```

3. Start Cassandra and open cqlsh (if cqlsh is already installed in your lab, just type cqlsh)

```bash
sudo apt update
sudo apt install -y docker.io
sudo docker run -d --name cassandra -p 9042:9042 cassandra:4.1
# wait about 1 minute for Cassandra to start, then:
sudo docker exec -it cassandra cqlsh
```

4. Paste the commands from student.cql one by one into cqlsh

5. Or run the whole file at once

```bash
sudo docker exec -i cassandra cqlsh < student.cql
```

## Output
```text
cqlsh> CREATE KEYSPACE IF NOT EXISTS college
WITH replication = {'class': 'SimpleStrategy', 'replication_factor': 1};

cqlsh> USE college;

cqlsh:college> CREATE TABLE IF NOT EXISTS student (
    id INT PRIMARY KEY,
    name TEXT,
    branch TEXT,
    marks INT
);

cqlsh:college> INSERT INTO student (id, name, branch, marks) VALUES (1, 'Arjun', 'CSE', 85);

cqlsh:college> INSERT INTO student (id, name, branch, marks) VALUES (2, 'Priya', 'ECE', 78);

cqlsh:college> INSERT INTO student (id, name, branch, marks) VALUES (3, 'Rahul', 'IT', 92);

cqlsh:college> INSERT INTO student (id, name, branch, marks) VALUES (4, 'Sneha', 'CSE', 88);

cqlsh:college> SELECT * FROM student;
 id | branch | marks | name
----+--------+-------+-------
  1 |    CSE |    85 | Arjun
  2 |    ECE |    78 | Priya
  4 |    CSE |    88 | Sneha
  3 |     IT |    92 | Rahul

(4 rows)

cqlsh:college> SELECT * FROM student WHERE id = 3;
 id | branch | marks | name
----+--------+-------+-------
  3 |     IT |    92 | Rahul

(1 rows)

cqlsh:college> UPDATE student SET marks = 95 WHERE id = 2;

cqlsh:college> SELECT * FROM student WHERE id = 2;
 id | branch | marks | name
----+--------+-------+-------
  2 |    ECE |    95 | Priya

(1 rows)

cqlsh:college> DELETE FROM student WHERE id = 4;

cqlsh:college> SELECT * FROM student;
 id | branch | marks | name
----+--------+-------+-------
  1 |    CSE |    85 | Arjun
  2 |    ECE |    95 | Priya
  3 |     IT |    92 | Rahul

(3 rows)
```

## If something goes wrong
- **Connection error / cqlsh fails**: Cassandra needs about 1 minute to start. Wait and run the cqlsh command again.
- **permission denied (docker)**: Put sudo in front of the docker command.
