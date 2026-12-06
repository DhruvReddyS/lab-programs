# Set 9: FTP client and server: download a file (with file-not-found)

**Aim:** The client asks for a file name. If the file exists on the server it is sent and saved as downloaded_<name>; otherwise the server replies NOT_FOUND and the client prints an error.

> **Get the files:** `git clone https://github.com/DhruvReddyS/lab-programs.git && cd lab-programs/set09/q1_ftp_download` downloads every file for this program.

## Code

### Server.java
```java
import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(2121);
        System.out.println("FTP server started on port 2121");
        while (true) {
            Socket s = ss.accept();
            BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
            PrintWriter out = new PrintWriter(s.getOutputStream(), true);

            String fileName = in.readLine();
            System.out.println("Client requested: " + fileName);
            File f = new File(fileName);

            if (!f.exists()) {
                out.println("NOT_FOUND");
                System.out.println("File not found");
            } else {
                out.println("FOUND");
                BufferedReader file = new BufferedReader(new FileReader(f));
                String line;
                while ((line = file.readLine()) != null) out.println(line);
                file.close();
                System.out.println("File sent");
            }
            s.close();
        }
    }
}
```

### Client.java
```java
import java.io.*;
import java.net.*;
import java.util.*;

public class Client {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter file name to download: ");
        String fileName = sc.nextLine();

        Socket s = new Socket("localhost", 2121);
        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        out.println(fileName);

        if (in.readLine().equals("NOT_FOUND")) {
            System.out.println("Error: File not found on server");
        } else {
            PrintWriter file = new PrintWriter("downloaded_" + fileName);
            String line;
            while ((line = in.readLine()) != null) file.println(line);
            file.close();
            System.out.println("File downloaded as downloaded_" + fileName);
        }
        s.close();
    }
}
```

### notes.txt
```text
This is notes.txt stored on the FTP server.
It was downloaded by the FTP client.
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
mkdir set09_q1
cd set09_q1
```

3. Create each file with the exact name shown and paste its code (vi: press i to start typing, paste with Ctrl+Shift+V, then press Esc and type :wq and Enter to save and exit. If the pasted code gets extra spaces, type :set paste first, then i)

```bash
vi Server.java
vi Client.java
vi notes.txt
```

4. Compile

```bash
javac *.java
```

5. Terminal 1: start the server (in the folder that has notes.txt)

```bash
java Server
```

6. Terminal 2: run the client and type notes.txt (exists)

   - Open a NEW terminal tab with Ctrl+Shift+T (it opens in the same folder; if not, cd into the folder again)

```bash
java Client
```

7. Run the client again and type a missing file, e.g. report.pdf

```bash
java Client
```

8. When finished, stop the server: click its terminal and press Ctrl+C

## Output
```text
===== Terminal 1: java Server =====
FTP server started on port 2121
Client requested: notes.txt
File sent
Client requested: report.pdf
File not found

===== Terminal 2: java Client   (file exists) =====
Enter file name to download: notes.txt
File downloaded as downloaded_notes.txt

===== cat downloaded_notes.txt =====
This is notes.txt stored on the FTP server.
It was downloaded by the FTP client.

===== Terminal 2: java Client   (file does NOT exist) =====
Enter file name to download: report.pdf
Error: File not found on server
```

## Troubleshooting
- **javac: command not found**: Java is not installed: sudo apt install -y default-jdk
- **Address already in use**: An old server is still running. Press Ctrl+C in its terminal, or run: pkill java
- **Connection refused**: Start the server first (Terminal 1), then the client.
- **Could not find or load main class**: You are in the wrong folder, or did not compile. cd into the folder and run javac *.java again.
