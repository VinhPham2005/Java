import java.util.*;

public class bai157_lop_triangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- >0){
            Triangle a = new Triangle(Point.nextPoint(sc), Point.nextPoint(sc), Point.nextPoint(sc));
            if(!a.valid()){
                System.out.println("INVALID");
            } else{
                System.out.println(a.getPerimeter());
            }
        }
    }

    static class Point {
        double x;
        double y;

        Point () {}

        Point (double x, double y) {
            this.x = x;
            this.y = y;
        }

        Point (Point p) {
            this.x = p.x;
            this.y = p.y;
        }

        double getX() {
            return this.x;
        }

        double getY() {
            return this.y;
        }

        double distance(Point p) {
            return Math.sqrt((this.x - p.x) * (this.x - p.x) + (this.y - p.y) * (this.y - p.y));
        }
        
        double distance(Point p1, Point p2) {
            return Math.sqrt((p1.x - p2.x) * (p1.x - p2.x) + (p1.y - p2.y) * (p1.y - p2.y));
        }

        static Point nextPoint(Scanner sc) {
            return new Point(sc.nextDouble(), sc.nextDouble());
        }
    }

    static class Triangle {
        Point a, b, c;

        Triangle () {}

        Triangle (Point a, Point b, Point c) {
            this.a = a;
            this.b = b;
            this.c = c;
        }

        boolean valid() {
            double x = a.distance(b);
            double y = b.distance(c);
            double z = c.distance(a);
            if(x + y <= z || x + z <= y || y + z <= x) return false;
            return true;
        }

        String getPerimeter() {
            double x = a.distance(b);
            double y = b.distance(c);
            double z = c.distance(a);
            return String.format("%.3f", x + y + z);
        }

        double getArea() {
            double x = a.distance(b);
            double y = b.distance(c);
            double z = c.distance(a);
            return 1.0 / 4 * Math.sqrt((x + y + z) * (x + y - z) * (x - y + z) * (-x + y + z));
        }
    }
}