import java.rmi.*;
import java.rmi.registry.*;
import java.rmi.server.*;

public class Server extends UnicastRemoteObject implements StringService {
    Server() throws RemoteException { }

    public String reverse(String s) { return new StringBuilder(s).reverse().toString(); }
    public boolean isPalindrome(String s) { return s.equalsIgnoreCase(reverse(s)); }
    public String upper(String s) { return s.toUpperCase(); }

    public static void main(String[] args) throws Exception {
        Registry r = LocateRegistry.createRegistry(1099);
        r.rebind("str", new Server());
        System.out.println("String server ready");
    }
}
