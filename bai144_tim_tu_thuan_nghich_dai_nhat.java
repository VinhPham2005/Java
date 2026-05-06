import java.util.*;

public class bai144_tim_tu_thuan_nghich_dai_nhat {
    static boolean check(String s) {
        int l = 0, r = s.length() - 1;
        while(l < r) {
            if(s.charAt(l) != s.charAt(r)) return false;
            l++;
            r--;
        }
        return true;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            Map<String, Integer> m = new LinkedHashMap<>();

            ArrayList<String> ls = new ArrayList<>();
            while(sc.hasNextLine()) {
                String[] s = sc.nextLine().split("\\s+");
                for(String i : s) {
                    if(check(i)) ls.add(i);
                }
            }
            Collections.sort(ls, new Comparator<String> () {
                @Override
                public int compare(String a, String b) {
                    return b.length() - a.length();
                }
            });
            for(String i : ls) {
                m.put(i, m.getOrDefault(i, 0) + 1);
            }
            Integer max = 0;
            for(Map.Entry<String, Integer> entry : m.entrySet()) {
                max = Math.max(max, entry.getKey().length());
            }

            for(Map.Entry<String, Integer> entry : m.entrySet()) {
                if(entry.getKey().length() == max) System.out.println(entry.getKey() + " " + entry.getValue());
            }
        }
    }
}