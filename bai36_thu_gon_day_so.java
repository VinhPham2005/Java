import java.util.*;

public class bai36_thu_gon_day_so {
    public static int solve(int n, int[] a) {
        Stack<Integer> st = new Stack<>();
        for(int i = 0; i < n; i++) {
            if(st.empty()) {
                st.push(a[i]);
            }   
            else {
                int top = st.peek(); 
                
                if ((top + a[i]) % 2 == 0) {
                    st.pop();
                }
                else st.push(a[i]);
            }
        }
        return st.size();
    }
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            int[] a = new int[n];
            for(int i = 0; i < n; i++) a[i] = sc.nextInt();
            System.out.println(solve(n, a));
        }
    }
}