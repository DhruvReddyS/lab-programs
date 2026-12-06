# Set 5: Google Bigtable: table with column families, insert and read

**Aim:** Create a Bigtable instance, a table with two column families (personal, professional), insert 3 rows and read them back with the cbt tool.

> **Shortcut:** `git clone https://github.com/DhruvReddyS/lab-programs.git && cd lab-programs/set05/q2_bigtable` gives you all the files ready.

## Code

### bigtable.sh
```bash
# Replace YOUR_PROJECT_ID with your Google Cloud project id (run these in Cloud Shell)

# Step 1: Set project and enable the Bigtable APIs
gcloud config set project YOUR_PROJECT_ID
gcloud services enable bigtable.googleapis.com bigtableadmin.googleapis.com

# Step 2: Create a Bigtable instance (1 node, development-size)
gcloud bigtable instances create dscc-instance \
  --display-name="DSCC Instance" \
  --cluster-config=id=dscc-cluster,zone=asia-south1-a,nodes=1

# Step 3: Configure cbt (Cloud Bigtable CLI) so we don't repeat -project / -instance
gcloud components install cbt        # already installed in Cloud Shell
echo "project = YOUR_PROJECT_ID" > ~/.cbtrc
echo "instance = dscc-instance" >> ~/.cbtrc

# Step 4: Create a table with two column families
cbt createtable employee
cbt createfamily employee personal
cbt createfamily employee professional
cbt ls employee

# Step 5: Insert rows
cbt set employee emp1 personal:name=Arjun personal:city=Hyderabad professional:role=Developer professional:salary=60000
cbt set employee emp2 personal:name=Priya personal:city=Chennai professional:role=Tester    professional:salary=45000
cbt set employee emp3 personal:name=Rahul personal:city=Bengaluru professional:role=Manager   professional:salary=90000

# Step 6: Read rows back
cbt read employee
cbt lookup employee emp2
cbt read employee columns=personal:name

# Step 7 (cleanup, avoids charges)
cbt deletetable employee
gcloud bigtable instances delete dscc-instance
```

## How to run (Ubuntu)

1. Open Google Cloud Console → click Activate Cloud Shell (top right). Run the commands in bigtable.sh one by one, replacing YOUR_PROJECT_ID.

2. Main commands

```bash
cbt createtable employee
cbt createfamily employee personal
cbt createfamily employee professional
cbt set employee emp1 personal:name=Arjun personal:city=Hyderabad professional:role=Developer professional:salary=60000
cbt read employee
```

3. Delete the instance at the end so it does not cost money

```bash
gcloud bigtable instances delete dscc-instance
```

## Output
```text
(Steps 1-3 create the instance; 'gcloud bigtable instances create' prints: Created instance [dscc-instance].)
(createtable / createfamily / set print nothing when they succeed.)

$ cbt createtable employee

$ cbt createfamily employee personal

$ cbt createfamily employee professional

$ cbt ls employee
Family Name	GC Policy	Value Type
-----------	---------	----------
personal			{}
professional			{}

$ cbt set employee emp1 personal:name=Arjun personal:city=Hyderabad professional:role=Developer professional:salary=60000

$ cbt set employee emp2 personal:name=Priya personal:city=Chennai professional:role=Tester professional:salary=45000

$ cbt set employee emp3 personal:name=Rahul personal:city=Bengaluru professional:role=Manager professional:salary=90000

$ cbt read employee
----------------------------------------
"emp1"
  "personal:city"                          @ 2026/12/06-12:12:45.446000
    "Hyderabad"
  "personal:name"                          @ 2026/12/06-12:12:45.446000
    "Arjun"
  "professional:role"                      @ 2026/12/06-12:12:45.446000
    "Developer"
  "professional:salary"                    @ 2026/12/06-12:12:45.446000
    "60000"

----------------------------------------
"emp2"
  "personal:city"                          @ 2026/12/06-12:12:45.664000
    "Chennai"
  "personal:name"                          @ 2026/12/06-12:12:45.664000
    "Priya"
  "professional:role"                      @ 2026/12/06-12:12:45.664000
    "Tester"
  "professional:salary"                    @ 2026/12/06-12:12:45.664000
    "45000"

----------------------------------------
"emp3"
  "personal:city"                          @ 2026/12/06-12:12:45.890000
    "Bengaluru"
  "personal:name"                          @ 2026/12/06-12:12:45.890000
    "Rahul"
  "professional:role"                      @ 2026/12/06-12:12:45.890000
    "Manager"
  "professional:salary"                    @ 2026/12/06-12:12:45.890000
    "90000"


$ cbt lookup employee emp2
----------------------------------------
"emp2"
  "personal:city"                          @ 2026/12/06-12:12:45.664000
    "Chennai"
  "personal:name"                          @ 2026/12/06-12:12:45.664000
    "Priya"
  "professional:role"                      @ 2026/12/06-12:12:45.664000
    "Tester"
  "professional:salary"                    @ 2026/12/06-12:12:45.664000
    "45000"
```

## If something goes wrong
- **cbt: command not found**: Run in Google Cloud Shell, or: gcloud components install cbt
- **PERMISSION_DENIED / API not enabled**: Run: gcloud services enable bigtable.googleapis.com bigtableadmin.googleapis.com
