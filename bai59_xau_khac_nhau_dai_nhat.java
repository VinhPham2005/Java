import java.util.*;

public class bai59_xau_khac_nhau_dai_nhat {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            while(t-- > 0) {
                String a = sc.next();
                String b = sc.next();

                if(a.length() == b.length()) {
                    if(!a.equals(b)) System.out.println(a.length());
                    else System.out.println("-1");
                }
                else {
                    int ans = Math.max(a.length(), b.length());
                    System.out.println(ans);
                }
            }
        }
    }
}