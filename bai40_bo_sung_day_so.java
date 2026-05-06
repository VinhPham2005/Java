import java.util.*;

public class bai40_bo_sung_day_so {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            Set<Integer> a = new HashSet<>();
            boolean ok = true;
            int max = -10000000;
            for(int i = 0; i < n; i++) a.add(sc.nextInt());
            for(Integer i : a) {
                max = Math.max(i, max);
            }
            for(int i = 1; i <= max; i++) {
                if (!a.contains(i)) {
                    System.out.println(i);
                    ok = false;
                }
            }
            if(ok) System.out.println("Excellent!");
        }
    }
}