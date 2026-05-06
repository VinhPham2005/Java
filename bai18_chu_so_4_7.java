import java.util.*;

public class bai18_chu_so_4_7 {
    public static boolean check(String s) {
        int ans = 0;
        for(Character c : s.toCharArray()) {
            if (c == '7' || c == '4') ans++; 
        }
        return ans == 7 || ans == 4;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(check(s) ? "YES" : "NO");
        sc.close();

    }
}