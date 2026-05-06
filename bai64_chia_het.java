import java.util.Scanner;
import java.math.BigInteger;

public class bai64_chia_het {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            while(t-- > 0) {
                BigInteger a = new BigInteger(sc.next());
                BigInteger b = new BigInteger(sc.next());

                System.out.println(a.mod(b).equals(BigInteger.ZERO) || b.mod(a).equals(BigInteger.ZERO) ? "YES" : "NO");

            }
        }
    }
}