import java.util.*;

public class bai174_liet_ke_sinh_vien_theo_nganh {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            Map<String, String> nganh = new HashMap<>();
            nganh.put("ke toan", "DCKT");
            nganh.put("cong nghe thong tin", "DCCN");
            nganh.put("an toan thong tin", "DCAT");
            nganh.put("vien thong", "DCVT");
            nganh.put("dien tu", "DCDT");
            
            int t = Integer.parseInt(sc.nextLine());
            Map<String, ArrayList<sinhvien>> m = new HashMap<>();
            while(t-- > 0) {
                String ma, ten, lop, email;
                ma = sc.nextLine();
                ten = sc.nextLine();
                lop = sc.nextLine();
                email = sc.nextLine();
                String manganh = ma.substring(3, 7);
                if (lop.substring(0, 1).equals("E") && (manganh.equals("DCCN") || manganh.equals("DCAT"))) {
                    continue;
                }
                if (m.containsKey(manganh)) {
                    m.get(manganh).add(new sinhvien(ma, ten, lop, email));
                }
                else {
                    ArrayList<sinhvien> arr = new ArrayList<>();
                    arr.add(new sinhvien(ma, ten, lop, email));
                    m.put(manganh, arr);
                }
            }
            int q = Integer.parseInt(sc.nextLine());
            while(q-- > 0) {
                String manganh = sc.nextLine().toLowerCase();
                System.out.println("DANH SACH SINH VIEN NGANH " + manganh.toUpperCase() + ":");
                if(m.containsKey(nganh.get(manganh))) {
                    ArrayList<sinhvien> arr = m.get(nganh.get(manganh));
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