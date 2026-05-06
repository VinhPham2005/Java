import java.util.*;

public class bai11phan_tich_thua_so_nt {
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

    public static void phantich(int n) {
        Map<Integer, Integer> m = new LinkedHashMap<>();
        for(int i = 0; prime.get(i) * prime.get(i) <= n; i++) {
            int cnt = 0;
            while (n % prime.get(i) == 0) {
                cnt++;
                n /= prime.get(i);
            }

            if (cnt > 0) {
                m.put(prime.get(i), cnt);
            }
        }
        if(n > 1) {
            m.put(n, m.getOrDefault(n, 0) + 1);
        }

        for(Map.Entry<Integer, Integer> entry : m.entrySet()) {
            System.out.printf("%d(%d) ", entry.getKey(), entry.getValue());
        }
        System.out.println();
    }

    public static void main(String[] args) {
        sang();
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        for(int ts = 0; ts < t; ts++){
            int n = sc.nextInt();
            System.out.printf("Test %d: ", ts + 1);
            phantich(n);
        }
        sc.close();
    }
}