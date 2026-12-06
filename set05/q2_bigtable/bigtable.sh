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
