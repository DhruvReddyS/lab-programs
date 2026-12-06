# Set 5: DNS server and client (UDP)

**Aim:** The server keeps a table of 5 domain names → IP addresses. The client sends a domain name over UDP and the server replies with the IP (or 'Domain not found').

> **Get the files:** `git clone https://github.com/DhruvReddyS/lab-programs.git && cd lab-programs/set05/q1_dns_server` downloads every file for this program.

## Code

### Server.java
```java
import java.net.*;
import java.util.*;

public class Server {
    public static void main(String[] args) throws Exception {
        HashMap<String, String> dns = new HashMap<>();
        dns.put("www.google.com", "142.250.183.36");
        dns.put("www.yahoo.com", "98.137.11.163");
        dns.put("www.facebook.com", "157.240.16.35");
        dns.put("www.amazon.com", "54.239.28.85");
        dns.put("www.wikipedia.org", "103.102.166.224");

        DatagramSocket ds = new DatagramSocket(9876);
        System.out.println("DNS server started on port 9876");
        while (true) {
            byte[] buf = new byte[1024];
            DatagramPacket req = new DatagramPacket(buf, buf.length);
            ds.receive(req);
            String domain = new String(req.getData(), 0, req.getLength());
            String ip = dns.getOrDefault(domain, "Domain not found");
            System.out.println(domain + " -> " + ip);
            byte[] reply = ip.getBytes();
            ds.send(new DatagramPacket(reply, reply.length, req.getAddress(), req.getPort()));
        }
    }
}
```

### Client.java
```java
import java.net.*;
import java.util.*;

public class Client {
    public static void main(String[] args) throws Exception {
        DatagramSocket ds = new DatagramSocket();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("Enter domain (or exit): ");
            String domain = sc.nextLine();
            if (domain.equals("exit")) break;

            byte[] data = domain.getBytes();
            ds.send(new DatagramPacket(data, data.length, InetAddress.getByName("localhost"), 9876));

            byte[] buf = new byte[1024];
            DatagramPacket reply = new DatagramPacket(buf, buf.length);
            ds.receive(reply);
            System.out.println("IP Address: " + new String(reply.getData(), 0, reply.getLength()));
        }
        ds.close();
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
mkdir set05_q1
cd set05_q1
```

3. Create each file with the exact name shown and paste its code (vi: press i to start typing, paste with Ctrl+Shift+V, then press Esc and type :wq and Enter to save and exit. If the pasted code gets extra spaces, type :set paste first, then i)

```bash
vi Server.java
vi Client.java
```

4. Compile

```bash
javac *.java
```

5. Terminal 1: start the DNS server

```bash
java Server
```

6. Terminal 2: run the client and type domain names

   - Open a NEW terminal tab with Ctrl+Shift+T (it opens in the same folder; if not, cd into the folder again)

```bash
java Client
```

7. When finished, stop the server: click its terminal and press Ctrl+C

## Output
```text
===== Terminal 1: java Server =====
DNS server started on port 9876
www.google.com -> 142.250.183.36
www.yahoo.com -> 98.137.11.163
www.facebook.com -> 157.240.16.35
www.amazon.com -> 54.239.28.85
www.wikipedia.org -> 103.102.166.224
www.abc.com -> Domain not found

===== Terminal 2: java Client =====
Enter domain (or exit): www.google.com
IP Address: 142.250.183.36
Enter domain (or exit): www.yahoo.com
IP Address: 98.137.11.163
Enter domain (or exit): www.facebook.com
IP Address: 157.240.16.35
Enter domain (or exit): www.amazon.com
IP Address: 54.239.28.85
Enter domain (or exit): www.wikipedia.org
IP Address: 103.102.166.224
Enter domain (or exit): www.abc.com
IP Address: Domain not found
Enter domain (or exit): exit
```

## Troubleshooting
- **javac: command not found**: Java is not installed: sudo apt install -y default-jdk
- **Address already in use**: An old server is still running. Press Ctrl+C in its terminal, or run: pkill java
- **Connection refused**: Start the server first (Terminal 1), then the client.
- **Could not find or load main class**: You are in the wrong folder, or did not compile. cd into the folder and run javac *.java again.
