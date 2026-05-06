import java.util.*;

public class bai16_tong_uoc_so1 {
    static final int maxN = 1000001;
    static boolean[] ls = new boolean[maxN + 1];
    static ArrayList<Integer> prime = new ArrayList<>();

    public static void sang() {
        for(int i = 0; i < maxN; i++) {
            ls[i] = true;
        } 
        ls[0] = ls[1] = false;

        for(int i = 2; i <= Math.sqrt(maxN); i++) {
            if(ls[i]) {
                for(int j = i * i; j <= maxN; j += i) {
                    ls[j] = false;
                }
            }
        }
        for(int i = 0; i <= maxN; i++) {
            if(ls[i]) {
                prime.add(i);
            }
        }
    }

    public static void main(String[] args) {
        sang();
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        long s = 0;

        while(t-- > 0) {
            int n = sc.nextInt();
            for(int i = 0; i < prime.size() && (long) prime.get(i) * prime.get(i) <= n; i++) {
                while (n % prime.get(i) == 0) {
                    s += (long) prime.get(i);
                    n /= prime.get(i);
                }
            }

            if(n > 1) {
                s += n;
            }
        } 
        System.out.println(s);
        sc.close();
    }
}