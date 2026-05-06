import java.util.*;
import java.io.*;

public class bai85_danh_sach_sinh_vien_trongfile {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("SV.in"));
        while(sc.hasNextLine()) {
            int n = Integer.parseInt(sc.nextLine());
            for(int i = 0; i < n; i++) {
                String ten = sc.nextLine();
                String lop = sc.nextLine();
                String ngaysinh = sc.nextLine();
                double gpa = Double.parseDouble(sc.nextLine());
                SinhVien a = new SinhVien(ten, lop, ngaysinh, gpa);
                System.out.println(a);
            }
        }
    }

    static class SinhVien {
        String ma, ten, lop, ngaysinh;
        double gpa;
        static int t = 0;

        SinhVien(String ten, String lop, String ngaysinh, double gpa) {
            t++;
            this.ma = "B20DCCN" + String.format("%03d", t);
            this.ten = ten;
            this.lop = lop;
            this.ngaysinh = chuanhoangay(ngaysinh);
            this.gpa = gpa;
        }

        String chuanhoangay(String ngay) {
            StringBuilder sb = new StringBuilder(ngay);
            if(sb.charAt(1) == '/') sb.insert(0, '0');
            if(sb.charAt(4) == '/') sb.insert(3, '0');
            return sb.toString().trim();
        }

        @Override 
        public String toString() {
            return this.ma + " " + this.ten + " " + this.lop + " " + this.ngaysinh + " " + String.format("%.2f", this.gpa);
        }
    }
}