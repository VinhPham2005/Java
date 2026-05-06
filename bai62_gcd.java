import java.util.*;
import java.math.BigInteger;

public class bai62_gcd {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            sc.nextLine();
            while(t-- > 0) {
                BigInteger a = new BigInteger(sc.nextLine());
                BigInteger b = new BigInteger(sc.nextLine());
                System.out.println(a.divide(a.gcd(b)).multiply(b));
            }
        }
    }
}