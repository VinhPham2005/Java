import java.util.*;

public class bai35_diem_can_bang {
    public static int solve(int n, int[] a) {
        int[] preSum = new int[n];
        preSum[0] = a[0];
        for(int i = 1; i < n; i++) {
            preSum[i] = preSum[i - 1] + a[i];
        } 

        for(int i = 1; i < n - 1; i++) {
            int left = preSum[i - 1];
            int right = preSum[n - 1] - preSum[i];
            if(left == right) {
                return i + 1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            for(int i = 0; i < n; i++) a[i] = sc.nextInt();
            
            System.out.println(solve(n, a));
        }
        sc.close();
    }
}