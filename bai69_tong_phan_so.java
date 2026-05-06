
import java.util.*;

public class bai69_tong_phan_so {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        phanso x = new phanso(sc.nextLong(), sc.nextLong());
        phanso y = new phanso(sc.nextLong(), sc.nextLong());

        x = x.cong(y);
        x.in();
        sc.close();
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

        void in() {
            System.out.printf("%d/%d", a, b);
        }
    }
}

