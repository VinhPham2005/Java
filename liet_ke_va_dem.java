import java.util.*;

public class liet_ke_va_dem {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            Map<String, Integer> m = new LinkedHashMap<>();
            
            while(sc.hasNextLine()) {
                String[] nums = sc.nextLine().trim().split("\\s+");
                for(String num : nums) {
                    if(check(num)) {
                        m.put(num, m.getOrDefault(num, 0) + 1);
                    }
                }
            }

            List<Map.Entry<String, Integer>> ls = new ArrayList<>(m.entrySet());

            ls.sort((a, b) -> {
                int cmp = b.getValue().compareTo(a.getValue());
                return cmp;
            });

            for (Map.Entry<String, Integer> e : ls) {
                System.out.println(e.getKey() + " " + e.getValue());
            }
        }
    }

    static boolean check(String num) {
        for(int i = 1; i < num.length(); i++) {
            if(num.charAt(i) < num.charAt(i - 1)) return false;
        }
        return true;
    }
}