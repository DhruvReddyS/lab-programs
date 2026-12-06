# Set 10: Node.js app with two routes (/ and /about) deployed on the cloud

**Aim:** app.js answers / with a Home page and /about with an About page. Test locally, then run it on an AWS EC2 Ubuntu instance.

> **Get the files:** `git clone https://github.com/DhruvReddyS/lab-programs.git && cd lab-programs/set10/q2_nodejs_two_routes` downloads every file for this program.

## Code

### app.js
```javascript
const http = require("http");

const PORT = process.env.PORT || 3000;

http.createServer((req, res) => {
  res.writeHead(200, { "Content-Type": "text/html" });
  if (req.url === "/") {
    res.end("<h1>Home Page</h1><a href='/about'>About</a>");
  } else if (req.url === "/about") {
    res.end("<h1>About Page</h1><p>Node.js app with two routes.</p><a href='/'>Home</a>");
  } else {
    res.end("<h1>404 Page Not Found</h1>");
  }
}).listen(PORT, () => console.log("Server running on port " + PORT));
```

### package.json
```json
{
  "name": "dscc-two-routes",
  "version": "1.0.0",
  "main": "app.js",
  "scripts": {
    "start": "node app.js"
  }
}
```

## How to run (Ubuntu)

1. Open a terminal (Ctrl+Alt+T), make a folder for this program and go into it

```bash
mkdir set10_q2
cd set10_q2
```

2. Create each file with the exact name shown and paste its code (vi: press i to start typing, paste with Ctrl+Shift+V, then press Esc and type :wq and Enter to save and exit. If the pasted code gets extra spaces, type :set paste first, then i)

```bash
vi app.js
vi package.json
```

3. Test locally on Ubuntu, then open http://localhost:3000 and http://localhost:3000/about

```bash
sudo apt update
sudo apt install -y nodejs npm
node -v
node app.js
```

4. Create the cloud VM (AWS console)

   - EC2 → Launch instance → Name: nodeapp, AMI: Ubuntu, type: t2.micro / t3.micro
   - Key pair: create one and download the .pem file
   - Network settings → Allow SSH, and Add security group rule: Custom TCP, port 3000, Source 0.0.0.0/0
   - Launch, then copy the instance's Public IPv4 address

5. Connect, install Node, paste app.js and run

```bash
ssh -i mykey.pem ubuntu@PUBLIC-IP
sudo apt update
sudo apt install -y nodejs npm
vi app.js
nohup node app.js &
```

6. Open in the browser

```bash
http://PUBLIC-IP:3000
http://PUBLIC-IP:3000/about
```

## Output
```text
===== node app.js =====
Server running on port 3000

===== curl http://localhost:3000/ =====
<h1>Home Page</h1><a href='/about'>About</a>

===== curl http://localhost:3000/about =====
<h1>About Page</h1><p>Node.js app with two routes.</p><a href='/'>Home</a>

===== curl http://localhost:3000/xyz =====
<h1>404 Page Not Found</h1>
```

## Troubleshooting
- **node: command not found**: sudo apt install -y nodejs npm
- **Page does not open on the public IP**: Add an inbound rule for TCP port 3000 (0.0.0.0/0) in the EC2 security group.
