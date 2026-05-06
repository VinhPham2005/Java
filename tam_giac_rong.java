import java.util.*;

public class tam_giac_rong {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            for(int i = 0; i < n - 1; i++) {
                for(int j = 0; j < n - i - 1; j++) {
                    System.out.print(" ");
                }
                System.out.print("*");
                if(i != 0) {
                    for(int j = n - i; j < n + i - 1; j++) {
                        System.out.print(" ");
                    }
                    System.out.print("*");
                }
                
                System.out.println();
            }
            for(int i = 0; i < 2 * n - 1; i++) {
                System.out.print("*");
            }
        }
    }
}