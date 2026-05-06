import java.util.*;

public class bai51_tap_tu_rieng_cua_2_xau {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            sc.nextLine();
            while(t-- > 0) {
                Set<String> a = new TreeSet<>(Arrays.asList(sc.nextLine().split("\\s+")));
                Set<String> b = new HashSet<>(Arrays.asList(sc.nextLine().split("\\s+")));   
                
                for(String i : a) {
                    if(!b.contains(i)) {
                        System.out.print(i + " ");
                    }
                }
                System.out.println();
            }
        }
    }
}