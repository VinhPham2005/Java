import java.util.*;

public class bai60_rut_gon_xau_ki_tu {
    public static String solve(String s) {
        Stack<Character> ans = new Stack<>();
        for(int i = 0; i < s.length(); i++) {
            if(ans.empty()) ans.push(s.charAt(i));
            else {
                char top = ans.peek();
                if(top == s.charAt(i)) ans.pop();
                else ans.push(s.charAt(i));
            }
        }
        if (ans.size() == 0) return "Empty String";
        StringBuilder res = new StringBuilder();
        while(!ans.empty()) {
            res.append(ans.peek());
            ans.pop();
        }
        return res.reverse().toString();
    }
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            String s = sc.next();
            System.out.println(solve(s));
        }
    }
}