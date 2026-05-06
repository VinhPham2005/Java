import java.util.*;

public class bai147_ma_hoa_drm {
    static int rotVal(String s) {
        int ans = 0;
        for(char c : s.toCharArray()) {
            ans += c - 'A';
        }
        return ans;
    }
    static void drm(String s) {
        int n = s.length();
        StringBuilder left = new StringBuilder(s.substring(0, n / 2));
        StringBuilder right = new StringBuilder(s.substring(n / 2));
        int lRotVal = rotVal(left.toString());
        int rRotVal = rotVal(right.toString());

        for(int i = 0; i < left.length(); i++) {
            int lval = (left.charAt(i) - 'A' + lRotVal) % 26 + 'A';
            int rval = (right.charAt(i) - 'A' + rRotVal) % 26 + 'A';
            left.setCharAt(i, (char) lval);
            right.setCharAt(i, (char) rval);
        }

        for(int i = 0; i < left.length(); i++) {
            int val = (left.charAt(i) - 'A' + right.charAt(i) - 'A') % 26 + 'A';
            left.setCharAt(i, (char) val);
        }
        System.out.println(left);
    }
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            sc.nextLine();
            while(t-- > 0) {
                String s = sc.nextLine();
                drm(s);
            }
        }
    }
}