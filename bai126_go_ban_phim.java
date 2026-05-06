import java.util.*;

public class bai126_go_ban_phim {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String s = sc.nextLine();
            Stack<Character> st1 = new Stack<>();
            Stack<Character> st2 = new Stack<>();
            StringBuilder x = new StringBuilder();
            for(int i = 0; i < s.length(); i++) {
                if(s.charAt(i) == '<') {
                    if(!st1.empty()) {
                        st2.push(st1.peek());
                        st1.pop();
                    }
                }
                else if(s.charAt(i) == '>') {
                    if(!st2.empty()) {
                        st1.push(st2.peek());
                        st2.pop();
                    }
                }
                else if(s.charAt(i) == '-') {
                    if(!st1.empty()) {
                        st1.pop();
                    }
                }
                else {
                    st1.push(s.charAt(i));
                }
            }
            while(!st2.empty()) {
                st1.push(st2.peek());
                st2.pop();
            }
            while(!st1.empty()) {
                x.append(st1.peek());
                st1.pop();
            }
            System.out.println(x.reverse());
        }
    }
}