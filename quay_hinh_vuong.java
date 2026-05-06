import java.util.*;

public class quay_hinh_vuong {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            while(t-- > 0) {
                int[] a = new int[6];
                int[] b = new int[6];
                for(int i = 0; i < 6; i++) {
                    a[i] = sc.nextInt();
                }

                for(int i = 0; i < 6; i++) {
                    b[i] = sc.nextInt();
                }
                
                Queue<int[]> q = new LinkedList<>();
                Map<String, Integer> d = new HashMap<>();
                d.put(Arrays.toString(a), 0);

                q.add(a);
                while(!q.isEmpty()) {
                    int[] top = q.remove();
                    String tops = Arrays.toString(top);
                    if(check(b, top)) {
                        System.out.println(d.get(tops));
                        break;
                    }

                    int[] larr = left(top);
                    String l = Arrays.toString(larr);
                    if(!d.containsKey(l)) {
                        d.put(l, d.get(tops) + 1);
                        q.add(larr);
                    }

                    int[] rarr = right(top);
                    String r = Arrays.toString(rarr);
                    if(!d.containsKey(r)) {
                        d.put(r, d.get(tops) + 1);
                        q.add(rarr);
                    }
                }               
            }
        }
    }

    static int[] left(int[] a) {
        int[] b = {a[3], a[0], a[2], a[4], a[1], a[5]};
        return b;
    }

    static int[] right(int[] a) {
        int[] b = {a[0], a[4], a[1], a[3], a[5], a[2]};
        return b;
    }

    static boolean check(int[] a, int[] b) {
        return Arrays.equals(a, b);
    }
}
