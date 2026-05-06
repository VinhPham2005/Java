import java.util.*;

public class bai13_cat_doi {
    public static String check(String s) {
        Map<Character, Integer> m = new HashMap<>();
        m.put('0', 0);
        m.put('1', 1);
        m.put('8', 0);
        m.put('9', 0);

        StringBuilder ans = new StringBuilder();

        for (char c : s.toCharArray()) {
            if (!m.containsKey(c)) {
                return "INVALID";
            } else {
                ans.append(m.get(c));
            }
        }
        return ans.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        sc.nextLine(); // bỏ dòng thừa sau khi nhập số t

        while (t-- > 0) {
            String n = sc.nextLine();
            String result = check(n);

            if (!result.equals("INVALID") && !result.isEmpty()) {
                System.out.println(Long.parseLong(result) == 0 ? "INVALID" : Long.parseLong(result));
            } else {
                System.out.println("INVALID");
            }
        }


        sc.close();
    }
}
