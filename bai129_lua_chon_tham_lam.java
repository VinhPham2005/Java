import java.util.*;

public class bai129_lua_chon_tham_lam {
    static void solve(int n, int s) {
        if ((s == 0 && n > 1) || (s > n * 9) ) {
            System.out.println(-1 + " " + -1);
            return;
        }
        else {
            StringBuilder nMax = new StringBuilder();
            int tmps = s;
            for(int i = 0; i < n; i++) {
                int d = Math.min(tmps, 9);
                nMax.append(d);
                tmps -= d;
            }

            tmps = s - 1;
            StringBuilder nMin = new StringBuilder();
            int[] digits = new int[n];
            for(int i = n - 1; i >= 0; i--) {
                int d = Math.min(tmps, 9);
                digits[i] = d;
                tmps -= d;
            }
            digits[0] += 1;

            for(int d : digits) {
                nMin.append(d);
            }
            System.out.print(nMin + " " + nMax);
        }
    }
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            int s = sc.nextInt();

            solve(n, s);
        }
    }
}