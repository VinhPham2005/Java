import java.util.*;

public class bai39_so_xa_cach {
    static int n;
    static int[] a;
    static boolean[] check;
    public static boolean checks() {
        for(int i = 2; i <= n; i++) {
            if(Math.abs(a[i - 1] - a[i]) == 1) return false;
        }
        return true;
    }

    public static void hoanvi(int i) {
        for(int j = 1; j <= n; j++) {
            if(!check[j]) {
                check[j] = true;
                a[i] = j;
                if(i == n && checks()) {
                    for(int k = 1; k <= n; k++) System.out.print(a[k]);
                    System.out.println();
                } 
                else hoanvi(i + 1);
                check[j] = false;
            }   

        }
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            while(t-- > 0) {
                n = sc.nextInt();
                a = new int[n + 1];
                check = new boolean[n + 1];
                for(int i = 1; i <= n; i++) check[i] = false;
                hoanvi(1);
            }
        }
    }
}