import java.util.*;

public class bai152_bon_diem_tren_mat_phang {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            Point3D p1 = new Point3D(sc.nextInt(),sc.nextInt(),sc.nextInt());
            Point3D p2 = new Point3D(sc.nextInt(),sc.nextInt(),sc.nextInt());
            Point3D p3 = new Point3D(sc.nextInt(),sc.nextInt(),sc.nextInt());
            Point3D p4 = new Point3D(sc.nextInt(),sc.nextInt(),sc.nextInt());
            
            if(Point3D.check(p1,p2,p3,p4)){
                System.out.println("YES");
            } else{
                System.out.println("NO");
            }
        }
        sc.close();
    }
    static class Point3D {
        int a, b, c;

        Point3D (int a, int b, int c) {
            this.a = a;
            this.b = b;
            this.c = c;
        }

        static Point3D vector(Point3D p1, Point3D p2) {
            return new Point3D(p2.a - p1.a, p2.b - p1.b, p2.c - p1.c);
        }
        
        static Point3D crossProduct (Point3D p1, Point3D p2) {
            return new Point3D(p1.b*p2.c - p1.c*p2.b, p1.c*p2.a - p1.a*p2.c, p1.a*p2.b - p1.b*p2.a); 
        }

        static long dotProduct (Point3D p1, Point3D p2) {
            return (long) p1.a * p2.a + p1.b * p2.b + p1.c * p2.c;
        }

        static boolean check(Point3D p1, Point3D p2, Point3D p3, Point3D p4) {
            return dotProduct(vector(p1, p2), crossProduct(vector(p1, p3), vector(p1, p4))) == 0;
        }
    }

}