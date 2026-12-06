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
