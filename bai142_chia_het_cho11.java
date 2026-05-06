import java.util.*;
import java.math.BigInteger;

public class bai142_chia_het_cho11 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            while(t-- > 0) {
                BigInteger n = new BigInteger(sc.next());
                System.out.println(n.mod(new BigInteger("11")).equals(BigInteger.ZERO) ? "1" : "0");
            }
        }
    }
}