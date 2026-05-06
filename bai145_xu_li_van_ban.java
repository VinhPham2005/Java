import java.util.*;

public class bai145_xu_li_van_ban {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            StringBuilder x = new StringBuilder();
            while(sc.hasNext()) {
                x.append(sc.next().toLowerCase()).append(" ");
            }           
            String[] s = x.toString().split("[\\.!?]");
            for(String i : s) {
                String t = i.trim();
                if(!t.isEmpty()) {
                    System.out.println(t.substring(0, 1).toUpperCase() + t.substring(1));
                }
            }
            // System.out.println(x);
        }
    }
}