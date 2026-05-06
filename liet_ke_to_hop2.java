import java.util.*;

public class liet_ke_to_hop2 {
    static int n, k;
    static int[] a = new int[100];
    static int cnt = 0;

    public static void tohop(int i) {
        for(int j = a[i - 1] + 1; j <= n - k + i; j++) {
            a[i] = j;
            if(i == k) {
                cnt ++;
                for(int x = 1; x <= k; x++) {
                    System.out.print(a[x]);
                }
                System.out.print(" ");
            }
            else tohop(i + 1);
        }
    }

    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            n = sc.nextInt();
            k = sc.nextInt();
            a[0] = 0;
            tohop(1);
            System.out.println();
            System.out.println("Tong cong co " + cnt + " to hop");            

        }
    }
}
