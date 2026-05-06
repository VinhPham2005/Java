import java.util.*;

public class bai42_tich_ma_tran_voi_chuyen_vi {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            int ts = 1;
            while(ts <= t) {
                int n = sc.nextInt();
                int m = sc.nextInt();
                long[][] a = new long[n][m];
                long[][] b = new long[m][n];
                for(int i = 0; i < n; i++) {
                    for(int j = 0; j < m; j++) {
                        a[i][j] = sc.nextLong();
                        b[j][i] = a[i][j];
                    }
                }
                

                long[][] c = new long[n][n];
                for(int i = 0; i < n; i++){
                    for(int j = 0; j < n; j++) {
                        long s = 0;
                        for(int k = 0; k < m; k++) {
                            s += a[i][k] * b[k][j];
                        }
                        c[i][j] = s;
                    }
                }

                System.out.println("Test " + ts + ":");
                for(int i = 0; i < n; i++) {
                    for(int j = 0; j < n; j++) {
                        System.out.print(c[i][j] + " ");
                    }
                    System.out.println();
                }
                ts ++;
            }
        }
    }
}