import java.util.*;

public class bai57_so_uu_the {
    public static String check(String s) {
        int n = s.length();
        int odd = 0, even = 0;
        for (int i = 0; i < n; i++) {
            if('0' > s.charAt(i) || s.charAt(i) > '9') return "INVALID";
            if((int) (s.charAt(i) - '0') % 2 == 0) even++;
            else odd++;
        }   
        if (odd < even) return "YES";
        return "NO";
    }
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            while(t-- > 0) {
                String s = sc.next();
                System.out.println(check(s));
            }
        }
    }
}