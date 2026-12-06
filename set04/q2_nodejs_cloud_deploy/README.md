# Set 4: Deploy an HTML page served by Node.js on the cloud

**Aim:** server.js serves index.html. Test it locally, then run the same files on an AWS EC2 Ubuntu instance and open its public URL.

## Code

### server.js
```javascript
const http = require("http");
const fs = require("fs");

const PORT = process.env.PORT || 3000;

http.createServer((req, res) => {
  res.writeHead(200, { "Content-Type": "text/html" });
  res.end(fs.readFileSync("index.html"));
}).listen(PORT, () => console.log("Server running on port " + PORT));
```

### index.html
```html
<!DOCTYPE html>
<html>
<head><title>DSCC Lab</title></head>
<body style="text-align:center; font-family:Arial">
  <h1>Hello from the Cloud!</h1>
  <p>This page is served by Node.js and deployed on the cloud.</p>
</body>
</html>
```

### package.json
```json
{
  "name": "dscc-cloud-page",
  "version": "1.0.0",
  "main": "server.js",
  "scripts": {
    "start": "node server.js"
  }
}
```

## How to run (Ubuntu)

1. Test locally on Ubuntu

```bash
sudo apt update
sudo apt install -y nodejs npm
node -v
node server.js
# open http://localhost:3000
```

2. Create the cloud VM (AWS console)

   - EC2 → Launch instance → Name: nodeapp, AMI: Ubuntu, type: t2.micro / t3.micro
   - Key pair: create one and download the .pem file
   - Network settings → Allow SSH, and Add security group rule: Custom TCP, port 3000, Source 0.0.0.0/0
   - Launch, then copy the instance's Public IPv4 address

3. Connect to the instance

```bash
chmod 400 mykey.pem
ssh -i mykey.pem ubuntu@PUBLIC-IP
```

4. On the instance: install Node and create the two files (paste server.js and index.html with nano)

```bash
sudo apt update
sudo apt install -y nodejs npm
mkdir myapp && cd myapp
nano server.js
nano index.html
```

5. Run it (nohup keeps it running after you close SSH)

```bash
nohup node server.js &
```

6. Open in the browser

```bash
http://PUBLIC-IP:3000
```

## Output
```text
===== node server.js =====
Server running on port 3000

===== Open http://localhost:3000 (or http://PUBLIC-IP:3000 after deploying) =====
Browser shows:
    Hello from the Cloud!
    This page is served by Node.js and deployed on the cloud.

===== curl http://localhost:3000 =====
<!DOCTYPE html>
<html>
<head><title>DSCC Lab</title></head>
<body style="text-align:center; font-family:Arial">
  <h1>Hello from the Cloud!</h1>
  <p>This page is served by Node.js and deployed on the cloud.</p>
</body>
</html>
```
