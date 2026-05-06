import java.util.*;

public class bai118_hinh_sao {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = Integer.parseInt(sc.nextLine());

            Map<Integer, Integer> m = new HashMap<>();
            for(int i = 0; i < n - 1; i++) {
                int x = sc.nextInt(), y = sc.nextInt();

                m.put(x, m.getOrDefault(x, 0) + 1);
                m.put(y, m.getOrDefault(y, 0) + 1);
            }

            int root = 0, leaf = 0;
            for(Map.Entry<Integer, Integer> entry : m.entrySet()) {
                if(entry.getValue() == n - 1) root += 1;
                else if(entry.getValue() == 1) leaf += 1;
            }

            if(root == 1 && leaf == n - 1) System.out.println("Yes");
            else System.out.println("No");
        }
    }
}