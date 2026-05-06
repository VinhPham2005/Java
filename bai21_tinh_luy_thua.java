import java.util.*;

public class bai21_tinh_luy_thua {
    static final int MOD = 1_000_000_007;

    public static long power(long a, long b) {
        long res = 1;
        a %= MOD;

        while (b > 0) {
            if (b % 2 == 1) {
                res *= a % MOD;
                res %= MOD;
            }
            b /= 2;
            a *= a % MOD;
            a %= MOD;
        }
        return res;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            long a = sc.nextLong();
            long b = sc.nextLong();
            if(a == b && b == 0) break;

            System.out.println(power(a, b));
        }
        sc.close();
    }
}