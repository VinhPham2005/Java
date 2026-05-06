import java.util.*;

public class bai148_xau_day_du {
    static boolean check(int k, String s) {
        Set<Character> ss = new HashSet<>();
        for(Character c : s.toCharArray()) {
            ss.add(c);
        }
        return 26 - ss.size() <= k;
    }
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            while(t-- > 0) {
                sc.nextLine();
                String s = sc.nextLine();
                int k = sc.nextInt();
                System.out.println(check(k, s) ? "YES" : "NO");
            }
        }
    }
}