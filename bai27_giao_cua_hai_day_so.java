import java.util.*;

public class bai27_giao_cua_hai_day_so {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        Set<Integer> a = new HashSet<>();
        Set<Integer> b = new HashSet<>();
        
        for(int i = 0; i < n; i++) {
            int x = sc.nextInt();
            a.add(x);
        }

        for(int i = 0; i < m; i++) {
            int x = sc.nextInt();
            b.add(x);
        }
        Set<Integer> c = new TreeSet<>(a);
        c.retainAll(b);

        for(Integer i : c) {
            System.out.print(i + " ");
        }

        sc.close();
    }
}   
