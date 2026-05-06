import java.util.*;

public class bai119_cap_so_co_tong_bang_k {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            while(t-- > 0) {
                int n = sc.nextInt(), k = sc.nextInt();
                Map<Long, Long> m = new TreeMap<>();
                long ans = 0;
                for (int i = 0; i < n; i++) {
                    long tmp = sc.nextLong();

                    long x = k - tmp;
                    if (m.containsKey(x)) {
                        ans += m.get(x);
                    }
                    m.put(tmp, m.getOrDefault(tmp, 0L) + 1);

                }
                System.out.println(ans);
            }
        }
    }
}