import java.util.*;

public class bai181_bang_diem_thanh_phan2 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int t = Integer.parseInt(sc.nextLine());
            ArrayList<sinhvien> arr = new ArrayList<>();
            while(t-- > 0) {
                sinhvien a = new sinhvien(sc.nextLine(), sc.nextLine(), sc.nextLine(), Float.parseFloat(sc.nextLine()),Float.parseFloat(sc.nextLine()), Float.parseFloat(sc.nextLine()));
                arr.add(a);
            }
            Collections.sort(arr);
            int d = 0;
            for(sinhvien i : arr) {
                d++;
                System.out.println(d + " " + i);
            }
        }
    }

    static class sinhvien implements Comparable<sinhvien> {
        int stt;
        String ma, ten, lop;
        float a, b, c;
        static int t = 0;

        sinhvien() {}
        sinhvien(String ma, String ten, String lop, float a, float b, float c) {
            this.ma = ma;
            this.ten = ten;
            this.lop = lop;
            this.a = a;
            this.b = b;
            this.c = c;
        }

        @Override
        public int compareTo(sinhvien b) {
            return this.ten.compareTo(b.ten);
        }

        @Override
        public String toString() {
            return ma + " " + ten + " " + lop + " " + String.format("%.1f %.1f %.1f", a, b, c);
        }
    }
}