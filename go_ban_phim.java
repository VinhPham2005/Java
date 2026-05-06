import java.util.*;

public class go_ban_phim {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String s = sc.nextLine();
            Stack<Character> s1 = new Stack<>(), s2 = new Stack<>();
            for(int i = 0; i < s.length(); i++) {
                if(s.charAt(i) == '<') {
                    if(!s1.empty()) {
                        s2.add(s1.peek());
                        s1.pop();
                    }
                }
                else if(s.charAt(i) == '>') {
                    if(!s2.empty()) {
                        s1.add(s2.peek());
                        s2.pop();
                    }
                }
                else if(s.charAt(i) == '-') {
                    if(!s1.empty()) {
                        s1.pop();
                    }
                }
                else s1.add(s.charAt(i));
            }

            StringBuilder res = new StringBuilder();
            while(!s1.empty()) {
                res.append(s1.peek());
                s1.pop();
            }
            res.reverse();
            while(!s2.empty()) {
                res.append(s2.peek());
                s2.pop();
            }

            System.out.println(res);
        }
    }
}