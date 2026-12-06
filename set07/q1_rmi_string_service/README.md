# Set 7: RMI String service (reverse, palindrome, uppercase)

**Aim:** A remote StringService on the server offers reverse, isPalindrome and upper. The client calls them remotely.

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
