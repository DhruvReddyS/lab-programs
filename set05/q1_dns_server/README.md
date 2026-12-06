# Set 5: DNS server and client (UDP)

**Aim:** The server keeps a table of 5 domain names → IP addresses. The client sends a domain name over UDP and the server replies with the IP (or 'Domain not found').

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

3. Terminal 1: start the DNS server

```bash
java Server
```

4. Terminal 2: run the client and type domain names

```bash
java Client
```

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
