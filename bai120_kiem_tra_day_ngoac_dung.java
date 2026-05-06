import java.util.*;

public class bai120_kiem_tra_day_ngoac_dung {
    static boolean solve(String s) {
        Stack<Character> st = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            if(s.charAt(i) == '{' || s.charAt(i) == '(' || s.charAt(i) == '[') {
                st.push(s.charAt(i));
            }
            else {
                if(st.empty()) return false;
                char x = s.charAt(i);
                if(x == '}' && st.peek() == '{' || x == ')' && st.peek() == '(' || x == ']' && st.peek() == '[') {
                    st.pop();
                }
            }
        }
        return st.empty();
    }
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            sc.nextLine();
            while(t-- > 0) {
                String s = sc.nextLine();
                System.out.println(solve(s) ? "YES" : "NO");
            }
            // char x = sc.next().charAt(0);
            // System.out.println((int) c);
        }
    }
}