import java.util.*;

public class bai153_bai_toan_tinh_cong {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            nhanvien a = new nhanvien(sc.nextLine(), Long.parseLong(sc.nextLine()), Long.parseLong(sc.nextLine()), sc.nextLine());
            a.in();
        }
    }

    static class nhanvien {
        String ma, ten, chucvu;
        long lcb, ngay;
        static long dem = 0;

        nhanvien (String ten, long lcb, long ngay, String chucvu) {
            dem++;
            this.ma = "NV" + String.format("%02d", dem);
            this.ten = ten;
            this.lcb = lcb;
            this.ngay = ngay;
            this.chucvu = chucvu;
        } 

        String luong() {
            long tienluong = lcb * ngay;
            double thuong = 0;
            Map<String, Long> phucap = new HashMap<>();
            phucap.put("GD", 250000L);
            phucap.put("PGD", 200000L);
            phucap.put("TP", 180000L);
            phucap.put("NV", 150000L);
            if(ngay >= 25) thuong = tienluong * 0.2;
            else if(22 <= ngay && ngay < 25) thuong = tienluong * 0.1;
            long thunhap = tienluong + (long) thuong + phucap.get(chucvu);

            return String.format("%d %.0f %d %d", tienluong, thuong, phucap.get(chucvu), thunhap);
        }

        void in() {
            System.out.println(ma + " " + ten + " " + luong());
        }
    }
}