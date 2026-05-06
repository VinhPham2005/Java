import java.util.*;

public class tinh_gia_ban1 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = Integer.parseInt(sc.nextLine());
            while(n-- > 0) {
                String ten = sc.nextLine();
                String donvi = sc.nextLine();
                long pvc = Long.parseLong(sc.nextLine());
                int sl = Integer.parseInt(sc.nextLine());

                mathang a = new mathang(ten, donvi, pvc, sl);
                System.out.println(a);
            }
            
        }
    }

    static class mathang {
        String ma, ten, donvi;
        long pvc, tt, gb;
        static int t = 0;

        mathang(String ten, String donvi, long dgn, int sl) {
            t++;
            this.ma = "MH" + String.format("%02d", t);
            this.ten = ten;
            this.donvi = donvi;
            this.pvc = Math.round(dgn * sl * 0.05);
            this.tt = Math.round(1.0 * dgn * sl + this.pvc);
            this.gb = Math.round(tt * 1.02);
        }

        @Override
        public String toString() {
            return this.ma + " " + this.ten + " " + this.donvi + " " + this.pvc + " " + this.tt + " " + gb;
        }
    }
}