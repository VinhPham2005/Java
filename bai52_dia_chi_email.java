import java.util.*;

public class bai52_dia_chi_email {
    public static Map<String, Integer> m = new HashMap<>();

    public static String solve(String s) {
        String[] words = s.trim().split("\\s+");

        for(int i = 0; i < words.length; i++) {
            words[i] = words[i].toLowerCase();
        }
        String email = words[words.length - 1];
        for(int i = 0; i < words.length - 1; i++) {
            email += words[i].charAt(0);
        }
        m.put(email, m.getOrDefault(email, 0) + 1);

        if (m.get(email) > 1) email += m.get(email).toString();
        email += "@ptit.edu.vn";
        return email;
    }
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            sc.nextLine();

            while(t-- > 0) {
                String s = sc.nextLine();
                System.out.println(solve(s));
            }
        }
    }
}