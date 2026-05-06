import java.util.*;
import java.math.BigInteger;

public class bai140_tong_so_nguyen_lon {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            while(t-- > 0) {
                BigInteger a = new BigInteger(sc.next());
                BigInteger b = new BigInteger(sc.next());

                System.out.println(a.add(b));
            }
        }
    }
}