# Set 9: FTP client and server: download a file (with file-not-found)

**Aim:** The client asks for a file name. If the file exists on the server it is sent and saved as downloaded_<name>; otherwise the server replies NOT_FOUND and the client prints an error.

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

3. Terminal 1: start the server (in the folder that has notes.txt)

```bash
java Server
```

4. Terminal 2: run the client and type notes.txt (exists)

```bash
java Client
```

5. Run the client again and type a missing file, e.g. report.pdf

```bash
java Client
```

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
