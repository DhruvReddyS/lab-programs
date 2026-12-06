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
