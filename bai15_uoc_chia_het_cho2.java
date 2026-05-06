import java.util.*;

public class bai15_uoc_chia_het_cho2 {
    public static int solve(int n) {
        int ans = 0;
        
        for(int i = 1; i * i <= n; i++) {
            if(n % i == 0) {
                if (i % 2 == 0) ans ++;

                if (i != n / i && (n / i) % 2 == 0) ans ++;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0) {
            int n = sc.nextInt();
            System.out.println(solve(n));
        }
        
        sc.close();
    }
}