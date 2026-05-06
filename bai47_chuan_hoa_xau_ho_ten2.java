import java.util.*;

public class bai47_chuan_hoa_xau_ho_ten2 {
    public static String chuanHoa(String s) {
        String[] words = s.trim().split("\\s+");
        String name = "";
        for(int i = 0; i < words.length; i++) {
            words[i] = words[i].substring(0, 1).toUpperCase() + words[i].substring(1).toLowerCase();
        }
        for(int i = 1; i < words.length; i++) {
            name += words[i];
            if(i != words.length - 1) name += " ";
        }
        name += ", " + words[0].toUpperCase();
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