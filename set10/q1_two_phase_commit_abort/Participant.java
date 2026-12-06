import java.io.*;
import java.net.*;

// Run: java Participant <port> <COMMIT or ABORT>
public class Participant {
    public static void main(String[] args) throws Exception {
        int port = Integer.parseInt(args[0]);
        String vote = args[1];
        ServerSocket ss = new ServerSocket(port);
        System.out.println("Participant on port " + port + " waiting...");
        Socket s = ss.accept();
        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        System.out.println("Received: " + in.readLine());     // PREPARE
        out.println(vote);
        System.out.println("Voted: " + vote);

        System.out.println("Received: " + in.readLine());     // GLOBAL_COMMIT / GLOBAL_ABORT
        s.close();
        ss.close();
    }
}
