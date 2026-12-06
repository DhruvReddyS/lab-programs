gcloud config set project YOUR_PROJECT_ID
gcloud services enable bigtable.googleapis.com bigtableadmin.googleapis.com

gcloud bigtable instances create dscc-instance \
  --display-name="DSCC Instance" \
  --cluster-config=id=dscc-cluster,zone=asia-south1-a,nodes=1

gcloud components install cbt
echo "project = YOUR_PROJECT_ID" > ~/.cbtrc
echo "instance = dscc-instance" >> ~/.cbtrc

cbt createtable employee
cbt createfamily employee personal
cbt createfamily employee professional
cbt ls employee

cbt set employee emp1 personal:name=Arjun personal:city=Hyderabad professional:role=Developer professional:salary=60000
cbt set employee emp2 personal:name=Priya personal:city=Chennai professional:role=Tester    professional:salary=45000
cbt set employee emp3 personal:name=Rahul personal:city=Bengaluru professional:role=Manager   professional:salary=90000

cbt read employee
cbt lookup employee emp2
cbt read employee columns=personal:name

cbt deletetable employee
gcloud bigtable instances delete dscc-instance
