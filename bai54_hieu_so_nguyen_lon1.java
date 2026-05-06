import java.util.*;

public class bai54_hieu_so_nguyen_lon1 {
    public static String solve(String a, String b) {
        int n = a.length();
        StringBuilder x = new StringBuilder(a).reverse();   
        StringBuilder y = new StringBuilder(b).reverse();
        while(y.length() < x.length()) y.append("0");
 
        StringBuilder z = new StringBuilder();
        int m = 0;
        for(int i = 0; i < n; i++) {
            int tmp = 0;
            int dx = (int) (x.charAt(i) - '0');
            int dy = (int) (y.charAt(i) - '0');
            dy += m;

            if(dx < dy) {
                dx += 10;
                m = 1;
            }
            else {
                m = 0;
            }
            
            tmp = dx - dy;
            // tmp = dx < dy ? (dx + 10) - dy : dx - dy;
            // m = dx < dy ? 1 : 0;
            z.append(tmp);
        }
        return z.reverse().toString();
    }
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            sc.nextLine();
            while(t-- > 0) {
                String a = sc.nextLine().trim();
                String b = sc.nextLine().trim();
                if(a.length() > b.length() || (a.length() == b.length() && a.compareTo(b) > 0)) {
                    System.out.println(solve(a, b));
                }
                else {
                    System.out.println(solve(b, a));
                }
                // System.out.println((a.length() > b.length() || ((a.length() == b.length()) && (a.compareTo(b) > 0))) ? solve(a, b) : solve(b, a));
            }
        }
    }
}