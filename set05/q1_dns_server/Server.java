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
