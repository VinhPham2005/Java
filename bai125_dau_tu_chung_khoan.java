import java.util.*;

public class bai125_dau_tu_chung_khoan {
    static void solve(int n, int[] a) {
        Stack<Integer> st = new Stack<>();
        int[] b = new int[n];
        for(int i = 0; i < n; i++) {
            if(st.empty()) {
                b[i] = 1;
                st.push(i);
            }
            else {
                while(!st.empty() && a[i] >= a[st.peek()]) {
                    st.pop();
                }
                if(st.empty()) {
                    b[i] = i + 1;
                }
                else {
                    b[i] = i - st.peek();
                }
                st.push(i);
            }
        }
        for(int i = 0; i < n; i++) {
            System.out.print(b[i] + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            while(t-- > 0) {
                int n = sc.nextInt();
                int[] a = new int[n];
                for(int i = 0; i < n; i++) a[i] = sc.nextInt();

                solve(n, a);
            }
        }
    }
}