import java.util.Scanner;

public class bai7_so_nguyen_to {
    public static boolean isPrime(int n) {
        for(int i = 2; i * i <= n; i++) {
            if(n % i == 0) {
                return false;
            }
        }
        return n > 1;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while(t > 0) {
            int n = scanner.nextInt();
            String ans = isPrime(n) ? "YES" : "NO";
            System.out.println(ans);
            t--;
        }

        scanner.close();
    }
}