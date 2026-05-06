import java.util.*;

public class bai124_so_loc_phat {
    static int n;
    static int[] a;
    static ArrayList<Long> ls;

    static void Try(int i) {
        for(int j = 6; j <= 8; j+= 2) {
            a[i] = j;
            if(i == n - 1) {
                StringBuilder s = new StringBuilder();
                for(int k = 0; k < n; k++) {
                    s.append(a[k]);
                }
                ls.add(Long.parseLong(s.toString()));
            }
            else Try(i + 1);
        }
    }
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            while(t-- > 0) {
                n = sc.nextInt();
                a = new int[n];
                ls = new ArrayList<>();
                while(n > 0) {
                    Try(0);
                    n--;
                }
                Collections.sort(ls, Collections.reverseOrder());
                System.out.println(ls.size());
                for(long s : ls) {
                    System.out.print(s + " ");
                }
                System.out.println();
            }
        }
    }
}