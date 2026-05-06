import java.util.*;

public class bai143_xau_con_lon_nhat {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String s = sc.nextLine();
            StringBuilder x = new StringBuilder();
            Stack<Character> st = new Stack<>();
            for(char i : s.toCharArray()) {
                if(st.empty()) st.push(i);
                else {
                    while(!st.empty() && st.peek() < i) {
                        st.pop();
                    }
                    st.push(i);
                }
            }
            while(!st.empty()) {
                x.append(st.peek());
                st.pop();
            }
            System.out.print(x.reverse());
        }
    }
}