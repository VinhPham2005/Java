import java.util.*;

public class bai46_chuan_hoa_xau_ho_ten1 {
    public static String chuanHoa(String s) {
        String[] words = s.trim().split("\\s+");
        String name = "";
        for(String word : words) {
            name += word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase() + " ";
        }
        return name.trim();
    }
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            sc.nextLine();
            while(t-- > 0) {
                String s = sc.nextLine();
                System.out.println(chuanHoa(s));
            }
        }
    }
}