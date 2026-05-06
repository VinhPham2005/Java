import java.util.*;

public class bai65_bien_so_dep {
    public static boolean check(String s) {
        int cnt = 1;
        for(int i = 1; i < s.length(); i++) {
            if (s.charAt(i) > s.charAt(i - 1)) cnt ++;
        }
        if (cnt == s.length()) return true;

        int cnt2 = 1;
        for(int i = 1; i < s.length(); i++) {
            if(s.charAt(i) == s.charAt(i - 1)) cnt2++;
        }
        if (cnt2 == s.length()) return true;

        int cnt3 = 1;
        for(int i = 1; i < 3; i++) if(s.charAt(i) == s.charAt(i - 1)) cnt3++;
        for(int i = 4; i < 5; i++) if(s.charAt(i) == s.charAt(i - 1)) cnt3++;
        if (cnt3 == s.length() - 1) return true;

        for(int i = 0; i < s.length(); i++) if(s.charAt(i) != '6' && s.charAt(i) != '8') return false;

        return true;
    }
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();

            while(t-- > 0) {
                String[] ss = sc.next().split("[-\\.]");
                System.out.println(check(ss[1] + ss[2]) ? "YES" : "NO");
                
            }
        }
    }
}