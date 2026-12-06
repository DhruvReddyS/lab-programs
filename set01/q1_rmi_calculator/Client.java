import java.rmi.registry.*;

public class Client {
    public static void main(String[] args) throws Exception {
        Registry r = LocateRegistry.getRegistry("localhost", 1099);
        Calculator c = (Calculator) r.lookup("calc");
        int a = 20, b = 5;
        System.out.println("a = " + a + ", b = " + b);
        System.out.println("Add: " + c.add(a, b));
        System.out.println("Subtract: " + c.sub(a, b));
        System.out.println("Multiply: " + c.mul(a, b));
        System.out.println("Divide: " + c.div(a, b));
    }
}
