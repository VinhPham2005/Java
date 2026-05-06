import java.util.*;

public class tong_uoc_so_2 {
    static int tongUoc(int n) {
        int res = 0;
        for(int i = 2; i < Math.sqrt(n); i++) {
            if(n % i == 0) {
                res += i;
                if(i * i != n) {
                    res += n / i;
                }
            }
        }
        return res + 1;
    }
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int a = sc.nextInt(), b = sc.nextInt();
            int ans = 0;
            for(int i = a; i <= b; i++) {
                if(tongUoc(i) > i) ans++;
            }
            System.out.println(ans);
        }
    }
}