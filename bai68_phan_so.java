import java.util.Scanner;

public class bai68_phan_so {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            long a = sc.nextLong(), b = sc.nextLong();
            phanso c = new phanso(a, b);
            c.rutgon();
            c.in();
        }
    }
}

class phanso {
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

    phanso tong(phanso p) {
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