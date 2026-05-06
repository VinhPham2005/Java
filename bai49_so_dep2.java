import java.util.*;

public class bai49_so_dep2 {
    public static boolean check(String s) {
        int l = 0, r = s.length() - 1;
        int sum = 0;
        while (l < r) {
            if (s.charAt(l) != s.charAt(r)) return false;
            if (s.charAt(0) != '8' || s.charAt(0) != '8') return false;
            sum += (int)(s.charAt(l) - '0') + (int)(s.charAt(r) - '0');
            l++;
            r--;
        }
        return sum % 10 == 0;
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