import java.util.*;

public class bai156_so_phuc {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            while(t-- > 0) {
                sophuc a = new sophuc(sc.nextLong(), sc.nextLong());
                sophuc b = new sophuc(sc.nextLong(), sc.nextLong());
                sophuc c = a.cong(b).nhan(a);
                sophuc d = a.cong(b).nhan(a.cong(b));
                c.in();
                System.out.print(", ");
                d.in();
                System.out.println();
            }
        }
    }

    static class sophuc {
        long a, b;

        sophuc () {};

        sophuc (long a, long b) {
            this.a = a;
            this.b = b;
        }

        sophuc cong(sophuc c) {
            sophuc d = new sophuc();
            d.a = this.a + c.a;
            d.b = this.b + c.b;
            return d;
        }

        sophuc nhan(sophuc c) {
            sophuc d = new sophuc();
            d.a = this.a*c.a - this.b*c.b;
            d.b = this.a*c.b + this.b*c.a;
            return d;
        }

        void in() {
            if (b < 0) System.out.printf("%d - %di", a, -b);
            else System.out.printf("%d + %di", a, b);
        }
    }
}