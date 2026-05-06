import java.util.*;

public class bai146_so_la_ma {
    static void solve(String s) {
        Map<Character, Integer> valOf = new HashMap<>();
        valOf.put('I', 1);
        valOf.put('V', 5);
        valOf.put('X', 10);
        valOf.put('L', 50);
        valOf.put('C', 100);
        valOf.put('D', 500);
        valOf.put('M', 1000);

        int val = valOf.get(s.charAt(s.length() - 1));
        for(int i = s.length() - 2; i >= 0; i--) {
            if(valOf.get(s.charAt(i)) < valOf.get(s.charAt(i + 1))) val -= valOf.get(s.charAt(i));
            else val += valOf.get(s.charAt(i));
        }
        System.out.println(val);
    }
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            sc.nextLine();
            while(t-- > 0) {
                String s = sc.nextLine();
                solve(s);
            }
        }
    }
}