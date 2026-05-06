import java.util.*;

public class bai172_liet_ke_sinh_vien_theo_lop {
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
                if (m.containsKey(lop)) {
                    m.get(lop).add(new sinhvien(ma, ten, lop, email));
                }
                else {
                    ArrayList<sinhvien> arr = new ArrayList<>();
                    arr.add(new sinhvien(ma, ten, lop, email));
                    m.put(lop, arr);
                }
            }
            int q = Integer.parseInt(sc.nextLine());
            while(q-- > 0) {
                String lop = sc.nextLine();
                System.out.println("DANH SACH SINH VIEN LOP " + lop + ":");
                if(m.containsKey(lop)) {
                    ArrayList<sinhvien> arr = m.get(lop);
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