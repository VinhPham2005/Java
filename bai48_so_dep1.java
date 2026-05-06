import java.util.*;

public class bai48_so_dep1 {
    public static boolean check(String s) {
        int l = 0, r = s.length() - 1;
        while (l < r) {
            if (s.charAt(l) != s.charAt(r)) return false;
            if ((int)(s.charAt(l) - '0') % 2 != 0 || (int)(s.charAt(r) - '0') % 2 != 0) return false;
            l++;
            r--;
        }
        return true;
    }
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            sc.nextLine();
            while(t-- > 0) { 
                String s = sc.nextLine();
                System.out.println(check(s) ? "YES" : "NO");
            }
        }
    }
}