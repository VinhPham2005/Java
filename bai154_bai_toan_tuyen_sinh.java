import java.util.*;

public class bai154_bai_toan_tuyen_sinh {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            sinhvien a = new sinhvien(sc.nextLine(), sc.nextLine(), sc.nextDouble(), sc.nextDouble(), sc.nextDouble());
            a.in();
        }
    }

    static class sinhvien {
        String ma, ten;
        double toan, li, hoa;

        sinhvien (String ma, String ten, double toan, double li, double hoa) {
            this.ma = ma;
            this.ten = ten;
            this.toan = toan;
            this.li = li;
            this.hoa = hoa;
        }

        double getUuTien() {
            Map<String, Double> m = new HashMap<>();
            m.put("KV1", 0.5);
            m.put("KV2", 1.0);
            m.put("KV3", 2.5);
            return m.get(ma.substring(0,3));
        }

        String format(double diem) {
            return String.format("%.1f",diem).replaceAll("\\.0$", "");
        }

        String trangthai() {
            double diem = toan * 2 + li + hoa;
            double uutien = getUuTien();
            String trung = diem + uutien >= 24 ? "TRUNG TUYEN" : "TRUOT";
            return format(uutien) + " " + format(diem) + " " + trung;
        }

        void in() {
            System.out.println(ma + " " + ten + " " + trangthai());
        }
    }
}