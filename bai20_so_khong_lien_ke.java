import java.util.*;

public class bai20_so_khong_lien_ke {
    public static boolean check(String s) {
        int ans = (s.charAt(0) - '0');
        for(int i = 1; i < s.length(); i++) {
            if(Math.abs((s.charAt(i) - '0') - (s.charAt(i - 1) - '0')) != 2) {
                return false;
            }
            ans += (s.charAt(i) - '0');
        }
        return ans % 10 == 0;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-- > 0) {
            String s = sc.nextLine();
            System.out.println(check(s) ? "YES" : "NO");
        }
        sc.close();
    }
}