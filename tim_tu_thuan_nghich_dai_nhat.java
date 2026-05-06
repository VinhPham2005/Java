import java.util.*;

public class tim_tu_thuan_nghich_dai_nhat {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            Map<String, Integer> freq = new LinkedHashMap<>();
            int maxLen = 0;
            while(sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                String[] words = line.split("\\s+");
                for(String word : words) {
                    if(palindCheck(word)) {
                        maxLen = Math.max(maxLen, word.length());
                        freq.put(word, freq.getOrDefault(word, 0) + 1);
                    }
                }
            }

            for (Map.Entry<String, Integer> entry : freq.entrySet()) {
                if(entry.getKey().length() == maxLen) {
                    System.out.println(entry.getKey() + " " + entry.getValue());
                }
            }
        }
    }

    static boolean palindCheck(String s) {
        int l = 0, r = s.length() - 1;
        while(l < r) {
            if(s.charAt(l) != s.charAt(r)) return false;
            l++;
            r--;
        }
        return true;
    }
}
