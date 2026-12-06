import java.rmi.registry.*;

public class Client {
    public static void main(String[] args) throws Exception {
        Registry r = LocateRegistry.getRegistry("localhost", 1099);
        StringService s = (StringService) r.lookup("str");
        String[] words = {"madam", "hello"};
        for (String w : words) {
            System.out.println("Word: " + w);
            System.out.println("Reverse: " + s.reverse(w));
            System.out.println("Palindrome: " + s.isPalindrome(w));
            System.out.println("Uppercase: " + s.upper(w));
            System.out.println();
        }
    }
}
