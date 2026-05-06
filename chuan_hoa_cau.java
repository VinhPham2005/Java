import java.util.*;

public class chuan_hoa_cau {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            StringBuilder temp = new StringBuilder();
            while(sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                temp.append(line);
                if(!".!?".contains(line.substring(line.length() - 1))) {
                    temp.append("\n");
                }
                
            }
            int idx = 0;
            String line = temp.toString().toLowerCase().trim();
            StringBuilder pattern = new StringBuilder();
            for(char c : line.toCharArray()) {
                if("\n.!?".indexOf(c) >= 0) {
                    pattern.append(c);
                }
            }
            String[] sentences = line.split("[\n.?!]");
            for(String sentence : sentences) {
                sentence = sentence.trim();
                if(sentence.isEmpty())
                    continue;

                String[] words = sentence.split("\\s+");
                StringBuilder x = new StringBuilder();
                for(String word : words) {
                    x.append(word).append(" ");
                }
                StringBuilder ans = new StringBuilder(x.toString().trim());

                if(idx < pattern.length()) {
                    if(pattern.charAt(idx) == '\n') {
                        ans.append('.');
                    }
                    else ans.append(pattern.charAt(idx));
                }
                String res = ans.substring(0, 1).toUpperCase() + ans.substring(1);
                System.out.println(res);
                idx++;
            }
        }
    }
}