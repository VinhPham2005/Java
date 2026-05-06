import java.util.*;

public class bai66_khai_bao_lop_point {
    public static void main(String[] args ){
        try (Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            while(t-- > 0) {
                point a = new point(sc.nextDouble(), sc.nextDouble());
                point b = new point(sc.nextDouble(), sc.nextDouble());

                System.out.printf("%.4f\n", a.distance(b));
            }
        }
    }
     
    static class point {
        double x;
        double y;

        point () {}

        point (double x, double y) {
            this.x = x;
            this.y = y;
        }

        point (point p) {
            this.x = p.x;
            this.y = p.y;
        }

        double getX() {
            return this.x;
        }

        double getY() {
            return this.y;
        }

        double distance(point p) {
            return Math.sqrt((this.x - p.x) * (this.x - p.x) + (this.y - p.y) * (this.y - p.y));
        }
        
        double distance(point p1, point p2) {
            return Math.sqrt((p1.x - p2.x) * (p1.x - p2.x) + (p1.y - p2.y) * (p1.y - p2.y));
        }
    }
}

