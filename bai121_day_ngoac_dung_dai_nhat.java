import java.util.*;

public class bai121_day_ngoac_dung_dai_nhat {
    static int solve(String s) {
        Stack<Integer> st = new Stack<>();
        st.push(-1);
        int cnt = 0;
        int max = -10000000;
        for (int i = 0; i < s.length(); i++) {
            if(s.charAt(i) == '(') {
                st.push(i);
            }
            else {
                st.pop();
                if(!st.empty()){
                    cnt = i - st.peek();
                    max = Math.max(max, cnt);
                }
                else st.push(i);
            }
        }
        return max;
    }
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            sc.nextLine();
            while(t-- > 0) {
                String s = sc.nextLine();
                System.out.println(solve(s));
            }
        }
    }
}