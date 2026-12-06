# Set 3: FTP server and client: upload a file

**Aim:** The client sends the file name and the file's lines to the server. The server saves it as received_<name> and replies with a confirmation.

## Code

### Server.java
```java
import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(2121);
        System.out.println("FTP server started on port 2121");
        Socket s = ss.accept();
        System.out.println("Client connected");

        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        String fileName = in.readLine();                       // first line = file name
        PrintWriter file = new PrintWriter("received_" + fileName);
        String line;
        while (!(line = in.readLine()).equals("EOF")) {        // file content till "EOF"
            file.println(line);
        }
        file.close();

        System.out.println("File saved as received_" + fileName);
        out.println("Server: " + fileName + " received successfully");
        s.close();
        ss.close();
    }
}
```

### Client.java
```java
import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] args) throws Exception {
        String fileName = "sample.txt";
        Socket s = new Socket("localhost", 2121);
        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        BufferedReader file = new BufferedReader(new FileReader(fileName));

        out.println(fileName);                    // send file name
        String line;
        while ((line = file.readLine()) != null) {
            out.println(line);                    // send file content
        }
        out.println("EOF");
        file.close();

        System.out.println("Uploaded " + fileName);
        System.out.println(in.readLine());        // confirmation from server
        s.close();
    }
}
```

### sample.txt
```text
Hello from the FTP client.
This file is uploaded to the FTP server.
```

## How to run (Ubuntu)

1. Install Java (once)

```bash
sudo apt update
sudo apt install -y default-jdk
java -version
```

2. Compile

```bash
javac *.java
```

3. Terminal 1: start the server

```bash
java Server
```

4. Terminal 2: run the client (uploads sample.txt)

```bash
java Client
```

5. Check the uploaded file

```bash
cat received_sample.txt
```

## Output
```text
===== Terminal 1: java Server =====
FTP server started on port 2121
Client connected
File saved as received_sample.txt

===== Terminal 2: java Client =====
Uploaded sample.txt
Server: sample.txt received successfully

===== cat received_sample.txt =====
Hello from the FTP client.
This file is uploaded to the FTP server.
```
