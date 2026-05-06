import java.util.*;

public class bai127_xep_hang {
    static class pair implements Comparable<pair> {
        int t, d;

        pair (int t, int d) {
            this.t = t;
            this.d = d;
        }

        @Override
        public int compareTo(pair b) {
            return this.t - b.t;
        }
    }
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            ArrayList<pair> a = new ArrayList<>();
            for(int i = 0; i < n; i++) {
                a.add(new pair(sc.nextInt(), sc.nextInt()));
            }
            Collections.sort(a);
            int ans = 0;
            for(pair i : a) {
                ans = Math.max(ans, i.t) + i.d;
            }
            System.out.println(ans);
        }
    }
}