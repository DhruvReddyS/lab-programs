# Set 4: Two Phase Commit: all participants vote COMMIT

**Aim:** Phase 1: the coordinator sends PREPARE and every participant votes. Phase 2: all voted COMMIT, so the coordinator sends GLOBAL_COMMIT.

## Code

### Coordinator.java
```java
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
```

### Participant.java
```java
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
```

## How to run (Ubuntu)

1. Install Java (once)

```bash
sudo apt update
sudo apt install -y default-jdk
java -version
```

2. Compile

```bash
javac *.java
```

3. Terminals 1, 2, 3: start three participants (all vote COMMIT)

```bash
java Participant 7001 COMMIT
java Participant 7002 COMMIT
java Participant 7003 COMMIT
```

4. Terminal 4: start the coordinator

```bash
java Coordinator
```

## Output
```text
===== Terminal 1: java Participant 7001 COMMIT =====
Participant on port 7001 waiting...
Received: PREPARE
Voted: COMMIT
Received: GLOBAL_COMMIT

===== Terminal 2: java Participant 7002 COMMIT =====
Participant on port 7002 waiting...
Received: PREPARE
Voted: COMMIT
Received: GLOBAL_COMMIT

===== Terminal 3: java Participant 7003 COMMIT =====
Participant on port 7003 waiting...
Received: PREPARE
Voted: COMMIT
Received: GLOBAL_COMMIT

===== Terminal 4: java Coordinator =====
--- Phase 1: PREPARE ---
Participant 1 voted COMMIT
Participant 2 voted COMMIT
Participant 3 voted COMMIT
--- Phase 2: GLOBAL_COMMIT ---
Sent GLOBAL_COMMIT to Participant 1
Sent GLOBAL_COMMIT to Participant 2
Sent GLOBAL_COMMIT to Participant 3
Transaction COMMITTED
```
