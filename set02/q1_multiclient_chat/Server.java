import java.io.*;
import java.net.*;
import java.util.*;

public class Server {
    static List<PrintWriter> clients = new ArrayList<>();

    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5050);
        System.out.println("Chat server started on port 5050");
        while (true) {
            Socket s = ss.accept();
            System.out.println("New client connected");
            PrintWriter out = new PrintWriter(s.getOutputStream(), true);
            clients.add(out);
            new Thread(() -> {
                try {
                    BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
                    String msg;
                    while ((msg = in.readLine()) != null) {
                        System.out.println("Broadcast: " + msg);
                        for (PrintWriter c : clients) c.println(msg);   // send to everyone
                    }
                } catch (Exception e) { }
                clients.remove(out);
            }).start();
        }
    }
}
