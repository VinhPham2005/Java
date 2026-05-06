import java.util.*;

public class bai139_ma_tran_xoan_oc_tang_dan {
    static void solve(int n, int[] a) {
        int h1 = 0, h2 = n - 1, c1 = 0, c2 = n - 1;
        int[][] b = new int[n][n];
        int m = 0;
        while(h1 <= h2 && c1 <= c2) {
            for(int i = c1; i <= c2; i++) {
                b[h1][i] = a[m];
                m++;
            }
            h1++;

            for(int i = h1; i <= h2; i++) {
                b[i][c2] = a[m];
                m++;
            }
            c2--;

            for(int i = c2; i >= c1; i--) {
                b[h2][i] = a[m];
                m++;
            }
            h2--;

            for(int i = h2; i >= h1; i--) {
                b[i][c1] = a[m];
                m++;
            } 
            c1++;
        }

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                System.out.print(b[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            int[] a = new int[n * n];
            for(int i = 0; i < n * n; i++) {
                a[i] = sc.nextInt();
            }
            Arrays.sort(a);
            solve(n, a);
        }
    }
}