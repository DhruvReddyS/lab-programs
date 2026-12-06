import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] args) throws Exception {
        String fileName = "sample.txt";
        Socket s = new Socket("localhost", 2121);
        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        BufferedReader file = new BufferedReader(new FileReader(fileName));

        out.println(fileName);
        String line;
        while ((line = file.readLine()) != null) {
            out.println(line);
        }
        out.println("EOF");
        file.close();

        System.out.println("Uploaded " + fileName);
        System.out.println(in.readLine());
        s.close();
    }
}
