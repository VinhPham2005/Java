import java.util.*;

public class bai75_sap_xep_thoi_gian {
    static class pair implements Comparable<pair> {
        int first;
        String second;

        pair(int a, String b) {
            first = a;
            second = b;
        }

        @Override
        public int compareTo(pair o) {
            return this.first - o.first;
        }
    }
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            ArrayList<pair> a = new ArrayList<>();

            for(int i = 0; i < t; i++) {
                StringBuilder x = new StringBuilder();
                int h = sc.nextInt();
                int p = sc.nextInt();
                int g = sc.nextInt();
                int tt = h * 3600 + 60 * p + g;
                x.append(h + " ").append(p + " ").append(g);
                a.add(new pair(tt, x.toString()));
            }

            Collections.sort(a);
            for(pair i : a) {
                System.out.println(i.second);
            }
        }
    }
}