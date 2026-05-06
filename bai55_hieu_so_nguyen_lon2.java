import java.util.*;
import java.math.BigInteger;

public class bai55_hieu_so_nguyen_lon2 {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            BigInteger a = new BigInteger(sc.next());
            BigInteger b = new BigInteger(sc.next());
            System.out.println(a.subtract(b));
        }
    }
}