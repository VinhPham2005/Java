import java.util.*;

public class bien_doi_st {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            while(t-- > 0) {
                int a = sc.nextInt(), b = sc.nextInt();
                System.out.println(solve(a, b));
            }
        }
    }

    static int solve(int a, int b) {
        Queue<Integer> q = new LinkedList<>();
        Map<Integer, Integer> d = new HashMap<>();
        q.add(a);
        d.put(a, 0);

        while(!q.isEmpty()) {
            int top = q.remove();

            if(top * 2 == b || top - 1 == b) return d.get(top) + 1;
            if(top == b) return d.get(top);

            if(!d.containsKey(top * 2) && top * 2 <= b * 2) {
                q.add(top * 2);
                d.put(top * 2, d.get(top) + 1);
            }

            if(!d.containsKey(top - 1) && top - 1 > 0) {
                q.add(top - 1);
                d.put(top - 1, d.get(top) + 1);
            }
        }
        return 0;
    }
}