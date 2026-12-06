import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(2121);
        System.out.println("FTP server started on port 2121");
        Socket s = ss.accept();
        System.out.println("Client connected");

        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        String fileName = in.readLine();                       // first line = file name
        PrintWriter file = new PrintWriter("received_" + fileName);
        String line;
        while (!(line = in.readLine()).equals("EOF")) {        // file content till "EOF"
            file.println(line);
        }
        file.close();

        System.out.println("File saved as received_" + fileName);
        out.println("Server: " + fileName + " received successfully");
        s.close();
        ss.close();
    }
}
