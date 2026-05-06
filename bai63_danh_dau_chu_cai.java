import java.util.*;

public class bai63_danh_dau_chu_cai {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        StringBuilder ans = new StringBuilder();
        for(char c : s.toCharArray()) {
            if(!ans.toString().contains(String.valueOf(c))) ans.append(c);
        }
        System.out.println(ans.length());
        sc.close();
    }
}