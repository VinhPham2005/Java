import java.util.*;

public class bai29_dem_do_lan_xuat_hien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        int ts = 0;
        while(ts < t) {
            int n = sc.nextInt();
            Map<Integer, Integer> m = new LinkedHashMap<>();
            for(int i = 0; i < n; i++) {
                int x = sc.nextInt();
                m.put(x, m.getOrDefault(x, 0) + 1);
            }

            System.out.println("Test " + (ts + 1) + ":");
            for(Map.Entry<Integer, Integer> entry : m.entrySet()) {
                System.out.printf("%d xuat hien %d lan\n", entry.getKey(), entry.getValue());
            }
            ts++;
        }
        sc.close();
    }
}