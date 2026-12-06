# Set 9: Google Bigtable: student records, update a cell, delete a row

**Aim:** Store 3 student rows, update one cell (marks of s2), delete row s3, then display the table.

> **Get the files:** `git clone https://github.com/DhruvReddyS/lab-programs.git && cd lab-programs/set09/q2_bigtable_students` downloads every file for this program.

## Code

### bigtable.sh
```bash
gcloud config set project YOUR_PROJECT_ID
gcloud services enable bigtable.googleapis.com bigtableadmin.googleapis.com

gcloud bigtable instances create dscc-instance \
  --display-name="DSCC Instance" \
  --cluster-config=id=dscc-cluster,zone=asia-south1-a,nodes=1

gcloud components install cbt
echo "project = YOUR_PROJECT_ID" > ~/.cbtrc
echo "instance = dscc-instance" >> ~/.cbtrc

cbt createtable student
cbt createfamily student info

cbt set student s1 info:name=Arjun info:branch=CSE info:marks=85
cbt set student s2 info:name=Priya info:branch=ECE info:marks=78
cbt set student s3 info:name=Rahul info:branch=IT info:marks=92
cbt read student

cbt set student s2 info:marks=95
cbt lookup student s2 cells-per-column=1

cbt deleterow student s3

cbt read student cells-per-column=1

cbt deletetable student
gcloud bigtable instances delete dscc-instance
```

## How to run (Ubuntu)

1. Open Google Cloud Console → Activate Cloud Shell. Run the commands in bigtable.sh one by one, replacing YOUR_PROJECT_ID.

2. Main commands (create, insert, update a cell, delete a row, display)

```bash
cbt createtable student
cbt createfamily student info
cbt set student s1 info:name=Arjun info:branch=CSE info:marks=85
cbt set student s2 info:marks=95
cbt deleterow student s3
cbt read student cells-per-column=1
```

3. Delete the instance at the end

```bash
gcloud bigtable instances delete dscc-instance
```

## Output
```text
(Steps 1-3 create the instance; 'gcloud bigtable instances create' prints: Created instance [dscc-instance].)
(createtable / createfamily / set / deleterow print nothing when they succeed.)

$ cbt createtable student

$ cbt createfamily student info

$ cbt set student s1 info:name=Arjun info:branch=CSE info:marks=85

$ cbt set student s2 info:name=Priya info:branch=ECE info:marks=78

$ cbt set student s3 info:name=Rahul info:branch=IT info:marks=92

$ cbt read student
----------------------------------------
"s1"
  "info:branch"                            @ 2026/12/06-12:12:46.997000
    "CSE"
  "info:marks"                             @ 2026/12/06-12:12:46.997000
    "85"
  "info:name"                              @ 2026/12/06-12:12:46.997000
    "Arjun"

----------------------------------------
"s2"
  "info:branch"                            @ 2026/12/06-12:12:47.201000
    "ECE"
  "info:marks"                             @ 2026/12/06-12:12:47.201000
    "78"
  "info:name"                              @ 2026/12/06-12:12:47.201000
    "Priya"

----------------------------------------
"s3"
  "info:branch"                            @ 2026/12/06-12:12:47.421000
    "IT"
  "info:marks"                             @ 2026/12/06-12:12:47.421000
    "92"
  "info:name"                              @ 2026/12/06-12:12:47.421000
    "Rahul"


$ cbt set student s2 info:marks=95

$ cbt lookup student s2 cells-per-column=1
----------------------------------------
"s2"
  "info:branch"                            @ 2026/12/06-12:12:47.201000
    "ECE"
  "info:marks"                             @ 2026/12/06-12:12:47.839000
    "95"
  "info:name"                              @ 2026/12/06-12:12:47.201000
    "Priya"


$ cbt deleterow student s3

$ cbt read student cells-per-column=1
----------------------------------------
"s1"
  "info:branch"                            @ 2026/12/06-12:12:46.997000
    "CSE"
  "info:marks"                             @ 2026/12/06-12:12:46.997000
    "85"
  "info:name"                              @ 2026/12/06-12:12:46.997000
    "Arjun"

----------------------------------------
"s2"
  "info:branch"                            @ 2026/12/06-12:12:47.201000
    "ECE"
  "info:marks"                             @ 2026/12/06-12:12:47.839000
    "95"
  "info:name"                              @ 2026/12/06-12:12:47.201000
    "Priya"
```

## Troubleshooting
- **cbt: command not found**: Run in Google Cloud Shell, or: gcloud components install cbt
- **PERMISSION_DENIED / API not enabled**: Run: gcloud services enable bigtable.googleapis.com bigtableadmin.googleapis.com
