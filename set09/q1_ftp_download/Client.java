import java.io.*;
import java.net.*;
import java.util.*;

public class Client {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter file name to download: ");
        String fileName = sc.nextLine();

        Socket s = new Socket("localhost", 2121);
        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        out.println(fileName);

        if (in.readLine().equals("NOT_FOUND")) {
            System.out.println("Error: File not found on server");
        } else {
            PrintWriter file = new PrintWriter("downloaded_" + fileName);
            String line;
            while ((line = in.readLine()) != null) file.println(line);
            file.close();
            System.out.println("File downloaded as downloaded_" + fileName);
        }
        s.close();
    }
}
