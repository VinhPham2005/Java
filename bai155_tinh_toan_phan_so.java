import java.util.*;

public class bai155_tinh_toan_phan_so {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            while(t-- > 0) {
                phanso a = new phanso(sc.nextLong(), sc.nextLong());
                phanso b = new phanso(sc.nextLong(), sc.nextLong());
                phanso c = a.cong(b).nhan(a.cong(b));
                phanso d = a.nhan(c).nhan(b);
                c.in();
                System.out.print(" ");
                d.in();
                System.out.println();
            }
        }
    }

    static class phanso {
        long a, b;

        phanso() {}
        phanso(long a, long b) {
            this.a = a;
            this.b = b;
        }

        long gcd(long a, long b) {
            if (b == 0) return a;
            return gcd(b, a % b);
        }

        void rutgon(){
            long chung = gcd(a, b);
            this.a /= chung;
            this.b /= chung;
        }

        phanso cong(phanso p) {
            phanso c = new phanso();
            c.a = this.a * p.b + this.b * p.a;
            c.b = this.b * p.b;
            c.rutgon();
            return c;
        }

        phanso nhan(phanso p) {
            phanso c = new phanso();
            c.a = this.a * p.a;
            c.b = this.b * p.b;
            c.rutgon();
            return c;
        }

        void in() {
            System.out.printf("%d/%d", a, b);
        }
    }
}