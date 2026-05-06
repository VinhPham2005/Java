import java.util.*;

public class bai12_tong_giai_thua {
    public static long gt(int n) {
        if(n == 1) return 1;
        return n * gt(n - 1);
    }

    public static long solve(int n) {
        if (n == 1) return 1;
        return gt(n) + solve(n - 1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        System.out.println(solve(n));

        sc.close();
    }
}