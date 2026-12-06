# Replace YOUR_PROJECT_ID with your Google Cloud project id (run these in Cloud Shell)

# Step 1: Set project and enable the Bigtable APIs
gcloud config set project YOUR_PROJECT_ID
gcloud services enable bigtable.googleapis.com bigtableadmin.googleapis.com

# Step 2: Create a Bigtable instance
gcloud bigtable instances create dscc-instance \
  --display-name="DSCC Instance" \
  --cluster-config=id=dscc-cluster,zone=asia-south1-a,nodes=1

# Step 3: Configure cbt
gcloud components install cbt        # already installed in Cloud Shell
echo "project = YOUR_PROJECT_ID" > ~/.cbtrc
echo "instance = dscc-instance" >> ~/.cbtrc

# Step 4: Create the student table with a column family
cbt createtable student
cbt createfamily student info

# Step 5: Store student records
cbt set student s1 info:name=Arjun info:branch=CSE info:marks=85
cbt set student s2 info:name=Priya info:branch=ECE info:marks=78
cbt set student s3 info:name=Rahul info:branch=IT info:marks=92
cbt read student

# Step 6: Update a cell value (writing the same cell again = update; read shows latest version)
cbt set student s2 info:marks=95
cbt lookup student s2 cells-per-column=1

# Step 7: Delete a row
cbt deleterow student s3

# Step 8: Display the table
cbt read student cells-per-column=1

# Step 9 (cleanup, avoids charges)
cbt deletetable student
gcloud bigtable instances delete dscc-instance
