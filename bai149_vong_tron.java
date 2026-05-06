import java.util.*;

public class bai149_vong_tron {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            String s = sc.nextLine();
            int ans = 0;
            for(int i = 0; i < s.length(); i += 2) {
                if(s.charAt(i) != s.charAt(i + 1)) ans += 1;
            }
            System.out.println(ans / 2);
        }
    }
}