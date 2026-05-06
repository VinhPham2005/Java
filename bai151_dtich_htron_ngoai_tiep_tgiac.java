import java.util.*;

public class bai151_dtich_htron_ngoai_tiep_tgiac {
    static double edge(double x1, double y1, double x2, double y2) {
        return Math.sqrt((x1 - x2) * (x1 - x2) + (y1 - y2) * (y1 - y2));
    }
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            while(t-- > 0) {
                double a = sc.nextDouble(), b = sc.nextDouble(), c = sc.nextDouble(), d = sc.nextDouble(), e = sc.nextDouble(), f = sc.nextDouble();
                double x = edge(a, b, c, d);
                double y = edge(c, d, e, f);
                double z = edge(a, b, e, f);

                if(x + y <= z || x + z <= y || y + z <= x) {
                    System.out.println("INVALID");
                    continue;
                }
                else {
                    double s =  1.0 / 4 * Math.sqrt((x + y + z) * (x + y - z) * (x - y + z) * (-x + y + z));
                    double r = 1.0 * x * y * z / (4 * s);
                    System.out.printf("%.3f\n", Math.PI * r * r);
                }
            }
        }
    }
}