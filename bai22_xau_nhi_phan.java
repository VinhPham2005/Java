import java.util.*;

public class bai22_xau_nhi_phan {
    static long[] fibo = new long[93];
    
    public static void sang() {
        fibo[1] = fibo[2] = 1;
        for(int i = 3; i < 93; i++) {
            fibo[i] = fibo[i - 1] + fibo[i - 2];
        }
    }

    public static int solve(int n, long k) {
        if (n == 1) return 0;
        if (n == 2) return 1;
        long m = fibo[n - 2];
        if (k <= m) return solve(n - 2, k);
        return solve(n - 1, k - m);
    }
    public static void main(String[] args) {
        sang();
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0) {
            int n = sc.nextInt();
            long k = sc.nextLong();
            System.out.println(solve(n, k));
        }
        sc.close();
    }
}

/*
1 = 0
2 = 1
3 = 01
4 = 101
5 = 
6 = 01101011
*/ 