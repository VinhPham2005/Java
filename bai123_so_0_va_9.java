import java.util.*;

public class bai123_so_0_va_9 {
    static Long solve(int n) {
        Queue<Long> q = new LinkedList<>();
        q.add(9L);
        while(!q.isEmpty()) {
            Long top = q.poll();

            if (top % n == 0) return top;
            q.add(top * 10);
            q.add(top * 10 + 9);
        }
        return -1L;
    }
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            while(t-- > 0) {
                int n = sc.nextInt();
                System.out.println(solve(n));
            }
        }
    }
}