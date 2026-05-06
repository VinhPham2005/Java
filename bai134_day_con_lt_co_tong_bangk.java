import java.util.*;

public class bai134_day_con_lt_co_tong_bangk {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            while(t-- > 0) {
                int n = sc.nextInt();
                long k = sc.nextLong();
                int[] a = new int[n];
                for(int i = 0; i < n; i++) a[i] = sc.nextInt();

                int l = 0, r = 0;
                long s = 0;
                boolean ok = false;
                while(r < n) { 
                    s += a[r];
                    while(l < r && s > k) {
                        s -= a[l];
                        l++;
                    }
                    if(s == k) {
                        ok = true;
                        break;
                    }
                    r++;
                }

                System.out.println(ok ? "YES" : "NO");
            }
        }
    }
}