import java.util.*;

public class bai19_so_lien_ke {
    public static boolean check(String s) {
        for(int i = 1; i < s.length(); i++) {
            if(Math.abs((s.charAt(i) - '0') - (s.charAt(i - 1) - '0')) != 1) {
                return false;
            }
        }
        return true;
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