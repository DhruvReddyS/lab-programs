import java.io.*;
import java.net.*;

public class Coordinator {
    public static void main(String[] args) throws Exception {
        int[] ports = {7001, 7002, 7003};
        Socket[] s = new Socket[3];
        BufferedReader[] in = new BufferedReader[3];
        PrintWriter[] out = new PrintWriter[3];
        boolean allCommit = true;

        System.out.println("--- Phase 1: PREPARE ---");
        for (int i = 0; i < 3; i++) {
            s[i] = new Socket("localhost", ports[i]);
            in[i] = new BufferedReader(new InputStreamReader(s[i].getInputStream()));
            out[i] = new PrintWriter(s[i].getOutputStream(), true);
            out[i].println("PREPARE");
            String vote = in[i].readLine();
            System.out.println("Participant " + (i + 1) + " voted " + vote);
            if (!vote.equals("COMMIT")) allCommit = false;
        }

        String decision = allCommit ? "GLOBAL_COMMIT" : "GLOBAL_ABORT";
        System.out.println("--- Phase 2: " + decision + " ---");
        for (int i = 0; i < 3; i++) {
            out[i].println(decision);
            System.out.println("Sent " + decision + " to Participant " + (i + 1));
            s[i].close();
        }
        System.out.println("Transaction " + (allCommit ? "COMMITTED" : "ABORTED"));
    }
}
