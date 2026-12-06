# Set 2: Multi-client chat server (broadcast)

**Aim:** The server accepts many clients (one thread each). Whatever one client sends is broadcast to every connected client.

> **Shortcut:** `git clone https://github.com/DhruvReddyS/lab-programs.git && cd lab-programs/set02/q1_multiclient_chat` gives you all the files ready.

## Code

### Server.java
```java
import java.io.*;
import java.net.*;
import java.util.*;

public class Server {
    static List<PrintWriter> clients = new ArrayList<>();

    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5050);
        System.out.println("Chat server started on port 5050");
        while (true) {
            Socket s = ss.accept();
            System.out.println("New client connected");
            PrintWriter out = new PrintWriter(s.getOutputStream(), true);
            clients.add(out);
            new Thread(() -> {
                try {
                    BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
                    String msg;
                    while ((msg = in.readLine()) != null) {
                        System.out.println("Broadcast: " + msg);
                        for (PrintWriter c : clients) c.println(msg);   // send to everyone
                    }
                } catch (Exception e) { }
                clients.remove(out);
            }).start();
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
        Socket s = new Socket("localhost", 5050);
        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        new Thread(() -> {                       // keeps printing messages from server
            try {
                String msg;
                while ((msg = in.readLine()) != null) System.out.println(msg);
            } catch (Exception e) { }
        }).start();

        while (sc.hasNextLine()) out.println(name + ": " + sc.nextLine());
        s.close();
    }
}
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
mkdir set02_q1
cd set02_q1
```

3. Create each file with the EXACT same name and paste its code (vi: press i to start typing, paste with Ctrl+Shift+V, then press Esc and type :wq and Enter to save and exit. If the pasted code gets extra spaces, type :set paste first, then i)

```bash
vi Server.java
vi Client.java
```

4. Compile

```bash
javac *.java
```

5. Terminal 1: start the server

```bash
java Server
```

6. Terminals 2, 3, 4: start clients, type a name, then type messages

   - Open a NEW terminal tab with Ctrl+Shift+T (it opens in the same folder; if not, cd into the folder again)

```bash
java Client
```

7. When finished, stop the server: click its terminal and press Ctrl+C

## Output
```text
===== Terminal 1: java Server =====
Chat server started on port 5050
New client connected
New client connected
New client connected
Broadcast: Alice: Hi everyone!
Broadcast: Bob: Hello Alice!
Broadcast: Charlie: Hey Alice and Bob

===== Terminal 2: java Client =====
Enter your name: Alice
Hi everyone!
Alice: Hi everyone!
Bob: Hello Alice!
Charlie: Hey Alice and Bob

===== Terminal 3: java Client =====
Enter your name: Bob
Alice: Hi everyone!
Hello Alice!
Bob: Hello Alice!
Charlie: Hey Alice and Bob

===== Terminal 4: java Client =====
Enter your name: Charlie
Alice: Hi everyone!
Bob: Hello Alice!
Hey Alice and Bob
Charlie: Hey Alice and Bob

(Every message typed in one client appears in ALL clients = broadcast.)
```

## If something goes wrong
- **javac: command not found**: Java is not installed: sudo apt install -y default-jdk
- **Address already in use**: An old server is still running. Press Ctrl+C in its terminal, or run: pkill java
- **Connection refused**: Start the server first (Terminal 1), then the client.
- **Could not find or load main class**: You are in the wrong folder, or did not compile. cd into the folder and run javac *.java again.
