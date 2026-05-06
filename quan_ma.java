import java.util.*;

public class quan_ma {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int t = Integer.parseInt(sc.nextLine());
            while(t-- > 0) {
                String st = sc.next(), ed = sc.next();
                System.out.println(solve(st, ed));
            }
        }
    }

    static int solve(String st, String ed) {
        int[] dx = {-1, 1, 2, 2, 1, -1, -2, -2};
        int[] dy = {2, 2, 1, -1, -2, -2, -1, 1};
        Queue<Pair> q = new LinkedList<>();
        Map<Pair, Integer> d = new HashMap<>();
        Pair s = new Pair(st.charAt(0) - 'a' + 1, st.charAt(1) - '0');
        Pair e = new Pair(ed.charAt(0) - 'a' + 1, ed.charAt(1) - '0');
        q.add(s);
        d.put(s, 0);
        while(!q.isEmpty()) {
            Pair top = q.remove();

            if(top.equals(e)) return d.get(top);

            for(int i = 0; i < 8; i++) {
                int ix = top.first + dx[i];
                int iy = top.second + dy[i];
                Pair temp = new Pair(ix, iy);
                if(1 <= ix && ix <= 8 && 1 <= iy && iy <= 8 && !d.containsKey(temp)) {
                    q.add(temp);
                    d.put(temp, d.get(top) + 1);
                }
            }
        }
        return 0;
    }

    static class Pair {
        int first, second;

        Pair (int a, int b) {
            this.first = a;
            this.second = b;
        }

        public boolean equals(Pair b) {
            return this.first == b.first && this.second == b.second;
        }
    }
}