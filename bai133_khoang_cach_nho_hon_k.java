import java.util.*;

public class bai133_khoang_cach_nho_hon_k {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            while(t-- > 0) {
                int n = sc.nextInt();
                long k = sc.nextLong();
                int[] a = new int[n];
                for(int i = 0; i < n; i++) a[i] = sc.nextInt();

                Arrays.sort(a);
                long cnt = 0;
                int j = 0;
                for(int i = 0; i < n; i++) {
                    while(j < n && a[j] - a[i] < k) j++;
                    cnt += j - i - 1;
                }
                System.out.println(cnt);
            }
        }
    }
}