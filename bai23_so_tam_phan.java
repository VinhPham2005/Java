import java.util.*;

public class bai23_so_tam_phan {
    public static boolean check(String s) {
        for(Character c : s.toCharArray()) {
            if (c != '1' && c != '2' && c != '0') return false; 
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