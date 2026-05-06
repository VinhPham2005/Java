import java.util.*;

public class bai74_tinh_thu_nhap_giao_vien {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            giaovien a = new giaovien(sc.nextLine(), sc.nextLine(), sc.nextLong());
            a.in();
        }
    }

    static class giaovien {
        String ma, ten;
        long lcb;

        giaovien(String ma, String ten, long lcb) {
            this.ma = ma;
            this.ten = ten;
            this.lcb = lcb;
        }

        int getHeSo() {
            return Integer.parseInt(ma.substring(2));
        }

        long getPhuCap() {
            Map<String, Long> phucap = new HashMap<>();
            phucap.put("HT", 2000000L);
            phucap.put("HP", 900000L);
            phucap.put("GV", 500000L);
            return phucap.get(ma.substring(0, 2));
        }

        long getLuong() {
            return lcb * getHeSo() + getPhuCap();
        }

        void in() {
            System.out.printf("%s %s %d %d %d\n", ma, ten, getHeSo(), getPhuCap(), getLuong());
        }
    }
}