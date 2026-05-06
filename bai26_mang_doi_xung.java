import java.util.*;

public class bai26_mang_doi_xung {
    public static boolean check(int n, int[] a) {
        int l = 0, r = n - 1;
        while(l < r) {
            if (a[l] != a[r]) {
                return false;
            }
            l++;
            r--;
        }
        return true;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while(t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];

            for(int i = 0; i < n; i++) a[i] = sc.nextInt();
            System.out.println(check(n, a) ? "YES" : "NO");
        }
        sc.close();
    }
}