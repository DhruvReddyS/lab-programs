import java.rmi.*;

public interface StringService extends Remote {
    String reverse(String s) throws RemoteException;
    boolean isPalindrome(String s) throws RemoteException;
    String upper(String s) throws RemoteException;
}
