import java.util.*;

public class bai70_khai_bao_lop_thi_sinh {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String ten = sc.nextLine(), ngaysinh = sc.nextLine();
            double a = sc.nextDouble(), b = sc.nextDouble(), c = sc.nextDouble();
            a += b + c;
            System.out.printf("%s %s %.1f", ten, ngaysinh, a);
        }
    }
}