import java.util.*;

public class bai56_dien_thoai_cuc_gach {
    public static int valOf(char x) {
        if("abc".indexOf(x) >= 0) return 2;
        if("def".indexOf(x) >= 0) return 3;
        if("ghi".indexOf(x) >= 0) return 4;
        if("jkl".indexOf(x) >= 0) return 5;
        if("mno".indexOf(x) >= 0) return 6;
        if("qprs".indexOf(x) >= 0) return 7;
        if("tuv".indexOf(x) >= 0) return 8;
        if("wxyz".indexOf(x) >= 0) return 9;
        return 0;
    }
    public static boolean check(String s) {
        int l = 0, r = s.length() - 1;
        while(l < r) {
            if (valOf(s.charAt(r)) != valOf(s.charAt(l))) {
                return false;
            }
            l++;
            r--;
        }

        return true;
    }
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            while(t-- > 0) {
                String s = sc.next();
                System.out.println(check(s.toLowerCase()) ? "YES" : "NO");
            }
        }
    }
}