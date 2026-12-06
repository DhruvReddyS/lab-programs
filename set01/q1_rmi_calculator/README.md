# Set 1: RMI Calculator (add, subtract, multiply, divide)

**Aim:** A remote Calculator object lives on the server. The client looks it up in the RMI registry and calls add, sub, mul and div as if they were local methods.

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

4. Terminal 2: run the client

```bash
java Client
```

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
