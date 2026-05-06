import java.util.*;

public class bai50_so_dep3 {
    public static final int maxN = 1000001;
    public static boolean prime[] =  new boolean[maxN];
    public static void sang() {
        for(int i = 0; i < maxN; i++) {
            prime[i] = true;
        }
        prime[0] = prime[1] = false;
        for(int i = 2; i * i < maxN; i++) {
            if(prime[i]) {
                for(int j = i * i; j < maxN; j += i) {
                    prime[j] = false;
                }   
            }
        }
    }

    public static boolean check(String s) {
        int l = 0, r = s.length() - 1;
        while (l < r) {
            if (s.charAt(l) != s.charAt(r)) return false;
            if (!prime[(int) (s.charAt(l) - '0')] || !prime[(int) (s.charAt(r) - '0')]) return false;
            l++;
            r--;
        }
        return true;
    }
    public static void main(String[] args) {
        sang();
        try(Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            sc.nextLine();
            while(t-- > 0) { 
                String s = sc.nextLine();
                System.out.println(check(s) ? "YES" : "NO");
            }
        }
    }
}