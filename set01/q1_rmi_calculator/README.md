# Set 1: RMI Calculator (add, subtract, multiply, divide)

**Aim:** A remote Calculator object lives on the server. The client looks it up in the RMI registry and calls add, sub, mul and div as if they were local methods.

> **Get the files:** `git clone https://github.com/DhruvReddyS/lab-programs.git && cd lab-programs/set01/q1_rmi_calculator` downloads every file for this program.

## Code

### Calculator.java
```java
import java.rmi.*;

public interface Calculator extends Remote {
    int add(int a, int b) throws RemoteException;
    int sub(int a, int b) throws RemoteException;
    int mul(int a, int b) throws RemoteException;
    int div(int a, int b) throws RemoteException;
}
```

### Server.java
```java
import java.rmi.*;
import java.rmi.registry.*;
import java.rmi.server.*;

public class Server extends UnicastRemoteObject implements Calculator {
    Server() throws RemoteException { }

    public int add(int a, int b) { return a + b; }
    public int sub(int a, int b) { return a - b; }
    public int mul(int a, int b) { return a * b; }
    public int div(int a, int b) { return a / b; }

    public static void main(String[] args) throws Exception {
        Registry r = LocateRegistry.createRegistry(1099);
        r.rebind("calc", new Server());
        System.out.println("Calculator server ready");
    }
}
```

### Client.java
```java
import java.rmi.registry.*;

public class Client {
    public static void main(String[] args) throws Exception {
        Registry r = LocateRegistry.getRegistry("localhost", 1099);
        Calculator c = (Calculator) r.lookup("calc");
        int a = 20, b = 5;
        System.out.println("a = " + a + ", b = " + b);
        System.out.println("Add: " + c.add(a, b));
        System.out.println("Subtract: " + c.sub(a, b));
        System.out.println("Multiply: " + c.mul(a, b));
        System.out.println("Divide: " + c.div(a, b));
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
mkdir set01_q1
cd set01_q1
```

3. Create each file with the exact name shown and paste its code (vi: press i to start typing, paste with Ctrl+Shift+V, then press Esc and type :wq and Enter to save and exit. If the pasted code gets extra spaces, type :set paste first, then i)

```bash
vi Calculator.java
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
Calculator server ready

===== Terminal 2: java Client =====
a = 20, b = 5
Add: 25
Subtract: 15
Multiply: 100
Divide: 4
```

## Troubleshooting
- **javac: command not found**: Java is not installed: sudo apt install -y default-jdk
- **Address already in use**: An old server is still running. Press Ctrl+C in its terminal, or run: pkill java
- **Connection refused**: Start the server first (Terminal 1), then the client.
- **Could not find or load main class**: You are in the wrong folder, or did not compile. cd into the folder and run javac *.java again.
