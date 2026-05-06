import java.util.*;

public class bai173_liet_ke_sinh_vien_theo_khoa {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int t = Integer.parseInt(sc.nextLine());
            Map<String, ArrayList<sinhvien>> m = new HashMap<>();
            while(t-- > 0) {
                String ma, ten, lop, email;
                ma = sc.nextLine();
                ten = sc.nextLine();
                lop = sc.nextLine();
                email = sc.nextLine();
                String khoa = "20" + lop.substring(1, 3);
                if (m.containsKey(khoa)) {
                    m.get(khoa).add(new sinhvien(ma, ten, lop, email));
                }
                else {
                    ArrayList<sinhvien> arr = new ArrayList<>();
                    arr.add(new sinhvien(ma, ten, lop, email));
                    m.put(khoa, arr);
                }
            }
            int q = Integer.parseInt(sc.nextLine());
            while(q-- > 0) {
                String khoa = sc.nextLine();
                System.out.println("DANH SACH SINH VIEN KHOA " + khoa + ":");
                if(m.containsKey(khoa)) {
                    ArrayList<sinhvien> arr = m.get(khoa);
                    for (sinhvien i : arr) System.out.println(i);
                }
            }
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