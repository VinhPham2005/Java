import java.util.*;

public class bai171_sap_xep_theo_ma_sinh_vien {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            ArrayList<sinhvien> arr = new ArrayList<>();
            while(sc.hasNextLine()) {
                arr.add(new sinhvien(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine()));
            }
            Collections.sort(arr);
            for(sinhvien i : arr) System.out.println(i);
        }
    }

    static class sinhvien implements Comparable<sinhvien> {
        String ma, ten, lop, email;

        sinhvien () {}

        sinhvien(String ma, String ten, String lop, String email) {
            this.ma = ma;
            this.ten = ten;
            this.lop = lop;
            this.email = email;
        }

        sinhvien(sinhvien b) {
            this.ma = b.ma;
            this.ten = b.ten;
            this.lop = b.lop;
            this.email = b.email;
        }

        @Override
        public int compareTo(sinhvien b) {
            return this.ma.compareTo(b.ma);
        }

        @Override
        public String toString() {
            return this.ma + " " + this.ten + " " + this.lop + " " + this.email;
        }

    }
}