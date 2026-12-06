import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(2121);
        System.out.println("FTP server started on port 2121");
        while (true) {
            Socket s = ss.accept();
            BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
            PrintWriter out = new PrintWriter(s.getOutputStream(), true);

            String fileName = in.readLine();
            System.out.println("Client requested: " + fileName);
            File f = new File(fileName);

            if (!f.exists()) {
                out.println("NOT_FOUND");
                System.out.println("File not found");
            } else {
                out.println("FOUND");
                BufferedReader file = new BufferedReader(new FileReader(f));
                String line;
                while ((line = file.readLine()) != null) out.println(line);
                file.close();
                System.out.println("File sent");
            }
            s.close();
        }
    }
}
