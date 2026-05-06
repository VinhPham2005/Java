import java.util.*;

public class bai71_khai_bao_sinh_vien {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String ten = sc.nextLine(), lop = sc.nextLine(), ngaysinh = sc.nextLine();
            double a = sc.nextDouble();
            sinhvien sv = new sinhvien(ten, lop, ngaysinh, a);
            System.out.println(sv);
            // StringBuilder s = new StringBuilder(ngaysinh);
            // if(s.charAt(1) == '/') s.insert(0, "0");
            // if(s.charAt(4) == '/') s.insert(3, "0"); 
            // System.out.printf("%s %s %s %s %.2f", "B20DCCN001", ten, lop, s, a);
        }
    }

    static class sinhvien {
        String ma, ten, lop, ngaysinh;
        double gpa;

        sinhvien (String ten, String lop, String ngaysinh, double gpa) {
            this.ma = "B20DCCN001";
            this.ten = ten;
            this.lop = lop;
            this.ngaysinh = chuanhoangay(ngaysinh);
            this.gpa = gpa;
        }

        String chuanhoangay (String ngay) {
            StringBuilder x = new StringBuilder(ngay);
            if(x.charAt(1) == '/') x.insert(0, 0);
            if(x.charAt(4) == '/') x.insert(3, 0);
            return x.toString();
        }

        @Override
        public String toString() {
            return this.ma + " " + this.ten + " " + this.lop + " " + this.ngaysinh + " " + String.format("%.2f", gpa);
        }
    }
}