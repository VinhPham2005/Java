import java.util.*;

public class bai164_danh_sach_doi_tuong_nv {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            sc.nextLine();
            // ArrayList<nhanvien> arr = new ArrayList<>();
            while(t-- > 0) {
                nhanvien a = new nhanvien(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine());
                // arr.add(a);
                System.out.println(a);
            }
            // Collections.sort(arr);
            // for(nhanvien i : arr) System.out.println(i);
        }
    }

    static class nhanvien implements Comparable<nhanvien> {
        String ma, ten, gt, ngaysinh, diachi, mathue, ngayki;
        static int t = 0;

        nhanvien () {}

        nhanvien (nhanvien b) {
            this.ma = new String(b.ma);
            this. ten = new String(b.ten);
            this.ngaysinh = new String(b.ngaysinh);
            this.diachi = new String(b.diachi);
            this.mathue = new String(b.mathue);
            this.ngayki = new String(b.ngayki);
        } 

        nhanvien(String ten, String gt, String ngaysinh, String diachi, String mathue, String ngayki) {
            t++;
            this.ma = String.format("%05d", t);
            this.ten = chuanhoaTen(ten);
            this.gt = gt;
            this.ngaysinh = chuanhoaNgay(ngaysinh);
            this.diachi = diachi;
            this.mathue = mathue;
            this.ngayki = ngayki;
        }

        String chuanhoaNgay(String s) {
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

        String[] ngaysinhSortKey () {
            String[] x = ngaysinh.split("/");
            return x; 
        }

        @Override
        public int compareTo(nhanvien b) {
            String[] x = this.ngaysinhSortKey();
            String[] y = b.ngaysinhSortKey();
            if(x[2] == y[2]) {
                if(x[1] == y[1]) return y[0].compareTo(x[0]);
                return y[1].compareTo(x[1]);
            }
            return x[2].compareTo(y[2]);
        }
    
        @Override
        public String toString() {
            return ma + " " + ten + " " + gt + " " + ngaysinh + " " + diachi + " " + mathue + " " + ngayki;
        }
    }
}