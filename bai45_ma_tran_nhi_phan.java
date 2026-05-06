import java.util.*;

public class bai45_ma_tran_nhi_phan {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            int[][] a = new int[n][3];
            int ans = 0;
            for(int i = 0; i < n; i++) {
                int o = 0, z = 0;
                for(int j = 0; j < 3; j++) {
                    a[i][j] = sc.nextInt();
                    if(a[i][j] == 1) o++;
                    else z++;
                }
                if(o > z) ans++;
            }
            System.out.println(ans);
        }
    }
}