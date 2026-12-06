# DSCC Lab External: Distributed Systems & Cloud Computing

Short, simple code + step-by-step Ubuntu instructions + real outputs for all 10 sets.

**Website (easiest to use):** https://dhruvreddys.github.io/lab-programs/

## One-time setup on Ubuntu
```bash
sudo apt update
sudo apt install -y default-jdk nodejs npm python3
```

## Get all the files
```bash
git clone https://github.com/DhruvReddyS/lab-programs.git
cd lab-programs
```

## How every Java program runs
Go into the program folder, compile, start the server in one terminal and the client in a second terminal (new tab: Ctrl+Shift+T). Stop a server with **Ctrl+C**.
```bash
cd setXX/qY_name
javac *.java
java Server
java Client
```

## Sets

| Set | Question 1 | Question 2 |
|---|---|---|
| Set 1 | [RMI Calculator (add, subtract, multiply, divide)](set01/q1_rmi_calculator/) | [Cassandra: Student table (insert, select, update, delete)](set01/q2_cassandra_student/) |
| Set 2 | [Multi-client chat server (broadcast)](set02/q1_multiclient_chat/) | [MapReduce word count over many text files](set02/q2_mapreduce_wordcount/) |
| Set 3 | [FTP server and client: upload a file](set03/q1_ftp_upload/) | [Cloud MySQL: Employee table (insert 5 rows, SELECT)](set03/q2_cloud_mysql_employee/) |
| Set 4 | [Two Phase Commit: all participants vote COMMIT](set04/q1_two_phase_commit/) | [Deploy an HTML page served by Node.js on the cloud](set04/q2_nodejs_cloud_deploy/) |
| Set 5 | [DNS server and client (UDP)](set05/q1_dns_server/) | [Google Bigtable: table with column families, insert and read](set05/q2_bigtable/) |
| Set 6 | [Create a virtual machine and show OS, CPU and memory](set06/q1_virtual_machine/) | [MapReduce: count only words starting with a given letter](set06/q2_mapreduce_letter_count/) |
| Set 7 | [RMI String service (reverse, palindrome, uppercase)](set07/q1_rmi_string_service/) | [Cloud MySQL: Product table (insert, update, delete)](set07/q2_cloud_mysql_product/) |
| Set 8 | [One-to-one chat (server + two clients)](set08/q1_one_to_one_chat/) | [Cassandra: Library table, retrieve books by author](set08/q2_cassandra_library/) |
| Set 9 | [FTP client and server: download a file (with file-not-found)](set09/q1_ftp_download/) | [Google Bigtable: student records, update a cell, delete a row](set09/q2_bigtable_students/) |
| Set 10 | [Two Phase Commit: one participant votes ABORT](set10/q1_two_phase_commit_abort/) | [Node.js app with two routes (/ and /about) deployed on the cloud](set10/q2_nodejs_two_routes/) |

## Ports used
| Program | Port |
|---|---|
| RMI (Sets 1, 7) | 1099 |
| Multi-client chat (Set 2) | 5050 |
| One-to-one chat (Set 8) | 6000 |
| FTP (Sets 3, 9) | 2121 |
| 2PC participants (Sets 4, 10) | 7001, 7002, 7003 |
| DNS (Set 5) | 9876 (UDP) |
| Node.js (Sets 4, 10) | 3000 |

**Address already in use?** An old server is still running: press Ctrl+C in that terminal (or run `pkill java`).
