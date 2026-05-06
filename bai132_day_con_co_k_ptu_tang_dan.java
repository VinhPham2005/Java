import java.util.*;

public class bai132_day_con_co_k_ptu_tang_dan {
    static int n, k;
    static int[] a, x;
    
    static void Try(int i) {
        for(int j = x[i - 1] + 1; j <= n - k + i; j++) {
            x[i] = j;
            if(i == k) {
                for(int h = 1; h <= k; h++) {
                    System.out.print(a[x[h]] + " ");
                }
                System.out.println();
            }
            else Try(i + 1);
        }
    } 
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            while(t-- > 0) {
                n = sc.nextInt();
                k = sc.nextInt();
                a = new int[n + 1];
                x = new int[n + 1];
                for(int i = 1; i <= n; i++) a[i] = sc.nextInt();
                x[0] = 0;
                a[0] = 0;

                Arrays.sort(a);
                Try(1);
            }
        }
    }
}