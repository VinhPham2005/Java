import java.util.Scanner;

public class bai4_hinh_chu_nhat {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int a, b;
        a = scanner.nextInt();
        b = scanner.nextInt();

        if (a <= 0 || b <= 0) {
            System.out.println(0);
        }
        else {
            System.out.printf("%d %d", (a + b) * 2, a * b);
        }

        scanner.close();
    }
}