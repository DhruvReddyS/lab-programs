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
