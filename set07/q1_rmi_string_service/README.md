# Set 7: RMI String service (reverse, palindrome, uppercase)

**Aim:** A remote StringService on the server offers reverse, isPalindrome and upper. The client calls them remotely.

> **Get the files:** `git clone https://github.com/DhruvReddyS/lab-programs.git && cd lab-programs/set07/q1_rmi_string_service` downloads every file for this program.

## Code

### StringService.java
```java
import java.rmi.*;

public interface StringService extends Remote {
    String reverse(String s) throws RemoteException;
    boolean isPalindrome(String s) throws RemoteException;
    String upper(String s) throws RemoteException;
}
```

### Server.java
```java
import java.rmi.*;
import java.rmi.registry.*;
import java.rmi.server.*;

public class Server extends UnicastRemoteObject implements StringService {
    Server() throws RemoteException { }

    public String reverse(String s) { return new StringBuilder(s).reverse().toString(); }
    public boolean isPalindrome(String s) { return s.equalsIgnoreCase(reverse(s)); }
    public String upper(String s) { return s.toUpperCase(); }

    public static void main(String[] args) throws Exception {
        Registry r = LocateRegistry.createRegistry(1099);
        r.rebind("str", new Server());
        System.out.println("String server ready");
    }
}
```

### Client.java
```java
import java.rmi.registry.*;

public class Client {
    public static void main(String[] args) throws Exception {
        Registry r = LocateRegistry.getRegistry("localhost", 1099);
        StringService s = (StringService) r.lookup("str");
        String[] words = {"madam", "hello"};
        for (String w : words) {
            System.out.println("Word: " + w);
            System.out.println("Reverse: " + s.reverse(w));
            System.out.println("Palindrome: " + s.isPalindrome(w));
            System.out.println("Uppercase: " + s.upper(w));
            System.out.println();
        }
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
mkdir set07_q1
cd set07_q1
```

3. Create each file with the exact name shown and paste its code (vi: press i to start typing, paste with Ctrl+Shift+V, then press Esc and type :wq and Enter to save and exit. If the pasted code gets extra spaces, type :set paste first, then i)

```bash
vi StringService.java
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

6. Terminal 2: run the client

   - Open a NEW terminal tab with Ctrl+Shift+T (it opens in the same folder; if not, cd into the folder again)

```bash
java Client
```

7. When finished, stop the server: click its terminal and press Ctrl+C

## Output
```text
===== Terminal 1: java Server =====
String server ready

===== Terminal 2: java Client =====
Word: madam
Reverse: madam
Palindrome: true
Uppercase: MADAM

Word: hello
Reverse: olleh
Palindrome: false
Uppercase: HELLO
```

## Troubleshooting
- **javac: command not found**: Java is not installed: sudo apt install -y default-jdk
- **Address already in use**: An old server is still running. Press Ctrl+C in its terminal, or run: pkill java
- **Connection refused**: Start the server first (Terminal 1), then the client.
- **Could not find or load main class**: You are in the wrong folder, or did not compile. cd into the folder and run javac *.java again.
