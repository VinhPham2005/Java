import java.util.*;

public class bai163_danh_sach_doi_tuong_sv3 {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            int t = Integer.parseInt(sc.nextLine());

            ArrayList<sinhvien> arr = new ArrayList<>();
            while(t-- > 0) {
                sinhvien a = new sinhvien(sc.nextLine(), sc.nextLine(), sc.nextLine(), Double.parseDouble(sc.nextLine()));
                arr.add(a);                
            }
            Collections.sort(arr);

            for(sinhvien i : arr) System.out.println(i);
        }
    }

    static class sinhvien implements Comparable<sinhvien> {
        String ma, ten, lop, ngaysinh;
        double gpa;
        static int t = 0;
    
        sinhvien () {}
    
        sinhvien (String ten, String lop, String ngaysinh, double gpa) {
            t++;
            this.ma ="B20DCCN" + String.format("%03d", t);
            this.ten = chuanhoaTen(ten);
            this.lop = lop;
            this.ngaysinh = chuanhoaNgaySinh(ngaysinh);
            this.gpa = gpa;
        }
    
        String chuanhoaNgaySinh(String s) {
            StringBuilder x = new StringBuilder(s);
            if(x.charAt(1) == '/') x.insert(0, 0);
            if(x.charAt(4) == '/') x.insert(3, 0);
            return x.toString();
        }
    
        String chuanhoaTen(String s) {
            String[] x = s.trim().toLowerCase().split("\\s+"); 
            StringBuilder sb = new StringBuilder();
            for(String i : x) {
                sb.append(i.substring(0,1).toUpperCase()).append(i.substring(1)).append(" ");
            }
            return sb.toString().trim();
        }

        @Override
        public int compareTo(sinhvien b) {
            if(this.gpa == b.gpa) return this.ma.compareTo(b.ma);
            return Double.compare(b.gpa, this.gpa);
        }
    
        @Override
        public String toString() {
            return ma + " " + ten + " " + lop + " " + ngaysinh + " " + String.format("%.2f", gpa);
    
        }
    }
}