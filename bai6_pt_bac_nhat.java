import java.util.Scanner;

public class bai6_pt_bac_nhat {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();

        if(a == 0) {
            if(b == 0) {
                System.out.println("VSN");
            }
            else {
                System.out.println("VN");
            }
        }
        else {
            float f = -b / (float) a;
            System.out.printf("%.2f", f);
        }

        scanner.close();
    }
}