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
