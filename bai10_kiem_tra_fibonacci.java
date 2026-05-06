import java.util.Scanner;

public class bai10_kiem_tra_fibonacci {
    public static boolean check(long n) {
        if (n == 1 || n == 0) {
            return true;
        }

        int i = 2;
        while(true) {
            mt X = new mt(1, 1, 1, 0);
            X = X.power(X, i - 1);
    
            long tmp = X.x[0][0];
            if(tmp == n) return true;
            if(tmp > n) return false;
            i++;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while(t > 0) {
            long n = sc.nextLong();

            System.out.println(check(n) ? "YES" : "NO");

            t--;
        }

        sc.close();

    }
}

class mt {
    long[][] x = new long[2][2];

    mt () {

    }

    mt(long a, long b, long c, long d) {
        x[0][0] = a; x[0][1] = b;
        x[1][0] = c; x[1][1] = d;
    }

    mt mulMatrix(mt a, mt b) {
        mt c = new mt();
        for(int i = 0; i < 2; i++) {
            for(int j = 0; j < 2; j++) {
                long s = 0;
                for(int k = 0; k < 2; k++) {
                    s += a.x[i][k] * b.x[k][j];
                }
                c.x[i][j] = s;
            }
        }
        return c;
    }

    mt power(mt a, int p) {
        if (p == 0) return new mt(1, 0, 0, 1);
        if (p == 1) {
            return a;
        }

        mt ans = power(a, p / 2);
        if(p % 2 == 1) return mulMatrix(mulMatrix(ans, ans), a);
        return mulMatrix(ans, ans);
    }
}