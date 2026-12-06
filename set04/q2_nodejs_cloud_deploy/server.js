const http = require("http");
const fs = require("fs");

const PORT = process.env.PORT || 3000;

http.createServer((req, res) => {
  res.writeHead(200, { "Content-Type": "text/html" });
  res.end(fs.readFileSync("index.html"));
}).listen(PORT, () => console.log("Server running on port " + PORT));
