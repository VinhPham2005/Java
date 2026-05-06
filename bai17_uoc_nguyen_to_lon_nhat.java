import java.util.*;

public class bai17_uoc_nguyen_to_lon_nhat {
    static final int maxN = 1000001;
    static boolean[] ls = new boolean[maxN + 1];
    static ArrayList<Integer> prime = new ArrayList<>();

    public static void sang() {
        for(int i = 0; i < maxN; i++) {
            ls[i] = true;
        } 
        ls[0] = ls[1] = false;

        for(int i = 2; i * i <= maxN; i++) {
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

        while(t-- > 0) {
            long n = sc.nextLong();
            long s = 0;
            for(int i = 0; (long) prime.get(i) * prime.get(i) <= n; i++) {
                while (n % prime.get(i) == 0) {
                    s = (long) prime.get(i);
                    n /= prime.get(i);
                }
            }

            if(n > 1) {
                s = n;
            }
            System.out.println(s);
        } 
        sc.close();
    }
}