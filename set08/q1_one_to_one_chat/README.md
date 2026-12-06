# Set 8: One-to-one chat (server + two clients)

**Aim:** The server waits for exactly two clients and forwards each client's messages to the other one.

> **Shortcut:** `git clone https://github.com/DhruvReddyS/lab-programs.git && cd lab-programs/set08/q1_one_to_one_chat` gives you all the files ready.

## Code

### Server.java
```java
import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(6000);
        System.out.println("Server started. Waiting for 2 clients...");
        Socket c1 = ss.accept();
        System.out.println("Client 1 connected");
        Socket c2 = ss.accept();
        System.out.println("Client 2 connected");
        relay(c1, c2);
        relay(c2, c1);
    }

    // forward every message from one client to the other
    static void relay(Socket from, Socket to) {
        new Thread(() -> {
            try {
                BufferedReader in = new BufferedReader(new InputStreamReader(from.getInputStream()));
                PrintWriter out = new PrintWriter(to.getOutputStream(), true);
                String msg;
                while ((msg = in.readLine()) != null) {
                    System.out.println(msg);
                    out.println(msg);
                }
            } catch (Exception e) { }
        }).start();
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
        Socket s = new Socket("localhost", 6000);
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
mkdir set08_q1
cd set08_q1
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

6. Terminals 2 and 3: start the two clients, type a name, then chat

   - Open a NEW terminal tab with Ctrl+Shift+T (it opens in the same folder; if not, cd into the folder again)

```bash
java Client
```

7. When finished, stop the server: click its terminal and press Ctrl+C

## Output
```text
===== Terminal 1: java Server =====
Server started. Waiting for 2 clients...
Client 1 connected
Client 2 connected
Ravi: Hi Sita, how are you?
Sita: I am fine Ravi
Ravi: Great, see you in the lab

===== Terminal 2: java Client =====
Enter your name: Ravi
Hi Sita, how are you?
Sita: I am fine Ravi
Great, see you in the lab

===== Terminal 3: java Client =====
Enter your name: Sita
Ravi: Hi Sita, how are you?
I am fine Ravi
Ravi: Great, see you in the lab

(Messages typed by one client go only to the other client.)
```

## If something goes wrong
- **javac: command not found**: Java is not installed: sudo apt install -y default-jdk
- **Address already in use**: An old server is still running. Press Ctrl+C in its terminal, or run: pkill java
- **Connection refused**: Start the server first (Terminal 1), then the client.
- **Could not find or load main class**: You are in the wrong folder, or did not compile. cd into the folder and run javac *.java again.
