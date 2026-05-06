import java.util.Scanner;

public class bai5_tong_n_so_nguyen_dau_tien {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while(t > 0) {
            int n = scanner.nextInt();
            long s = (long) n * (n + 1) / 2;
    
            System.out.println(s);
            t--;
        }

        scanner.close();
    }   
}