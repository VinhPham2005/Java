import java.util.*;

public class bai34_sap_xep_noi_bot {
    public static void sort(int n, int[] a) {
        for(int i = 0; i < n; i++) {
            boolean ok = true;
            for (int j = 0; j < n - 1; j++) {
                if (a[j] > a[j + 1]) {
                    a[j] = a[j] ^ a[j + 1];
                    a[j + 1] = a[j] ^ a[j + 1];
                    a[j] = a[j] ^ a[j + 1];
                    ok = false;
                }
            }
            if (ok) break;
            System.out.printf("Buoc %d: ", (i + 1));
            for(int j = 0; j < n; j++) {
                System.out.printf("%d ", a[j]);
            }
            System.out.println();
        }
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];

        for(int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        sort(n, a);
        sc.close();
    }

}