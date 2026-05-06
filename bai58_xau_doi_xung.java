import java.util.*;

public class bai58_xau_doi_xung {
    public static boolean check(String s) {
        int l = 0, r = s.length() - 1;
        int cnt = 0;
        while(l < r) {
            if(s.charAt(l) != s.charAt(r)) cnt++;
            l++;
            r--;
        }
        return cnt == 1 || cnt == 0 && s.length() % 2 == 1;
    }

    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            while(t-- > 0) {
                String s = sc.next();
                System.out.println(check(s) ? "YES" : "NO");
            }
        }
    }
}