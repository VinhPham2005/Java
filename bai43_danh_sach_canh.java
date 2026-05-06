import java.util.*;

public class bai43_danh_sach_canh {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            int[][] a = new int[n][n];

            for(int i = 0; i < n; i++) {
                for(int j = 0; j < n; j++) {
                    a[i][j] = sc.nextInt();
                }
            }

            StringBuilder sb = new StringBuilder();
            for(int i = 0; i < n - 1; i++) {
                for(int j = i + 1; j < n; j++) {
                    if(a[i][j] == 1) {
                        sb.append("(").append(i + 1).append(",").append(j + 1).append(")\n");
                    }
                }
            }
            System.out.print(sb.toString());
        }
    }
}