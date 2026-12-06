# Set 3: FTP server and client: upload a file

**Aim:** The client sends the file name and the file's lines to the server. The server saves it as received_<name> and replies with a confirmation.

> **Shortcut:** `git clone https://github.com/DhruvReddyS/lab-programs.git && cd lab-programs/set03/q1_ftp_upload` gives you all the files ready.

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

1. Open a terminal (Ctrl+Alt+T) and install Java (only once per computer; skip if java -version already works)

```bash
sudo apt update
sudo apt install -y default-jdk
java -version
```

2. Make a folder for this program and go into it

```bash
mkdir set03_q1
cd set03_q1
```

3. Create each file with the EXACT same name and paste its code (vi: press i to start typing, paste with Ctrl+Shift+V, then press Esc and type :wq and Enter to save and exit. If the pasted code gets extra spaces, type :set paste first, then i)

```bash
vi Server.java
vi Client.java
vi sample.txt
```

4. Compile

```bash
javac *.java
```

5. Terminal 1: start the server

```bash
java Server
```

6. Terminal 2: run the client (uploads sample.txt)

   - Open a NEW terminal tab with Ctrl+Shift+T (it opens in the same folder; if not, cd into the folder again)

```bash
java Client
```

7. Check the uploaded file

```bash
cat received_sample.txt
```

8. When finished, stop the server: click its terminal and press Ctrl+C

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

## If something goes wrong
- **javac: command not found**: Java is not installed: sudo apt install -y default-jdk
- **Address already in use**: An old server is still running. Press Ctrl+C in its terminal, or run: pkill java
- **Connection refused**: Start the server first (Terminal 1), then the client.
- **Could not find or load main class**: You are in the wrong folder, or did not compile. cd into the folder and run javac *.java again.
