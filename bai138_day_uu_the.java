import java.util.*;

public class bai138_day_uu_the {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            sc.nextLine();
            while(t-- > 0) {
                String[] s = sc.nextLine().split("\\s+");
                int odd = 0, even = 0;
                for(int i = 0; i < s.length; i++) {
                    // System.out.println(s[i]);
                    if(Integer.parseInt(s[i]) % 2 == 0) even ++;
                    else odd++;
                }

                if((s.length % 2 == 0 && even > odd) || (s.length % 2 == 1 && even < odd)) System.out.println("YES");
                else System.out.println("NO"); 
            }
        }
    }
}