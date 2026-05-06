import java.util.*;

public class bai176_danh_sach_gv_theo_bo_mon {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int t = Integer.parseInt(sc.nextLine());
            Map<String, ArrayList<giangvien>> m = new HashMap<>();
            while(t-- > 0) {
                giangvien a = new giangvien(sc.nextLine(), sc.nextLine());
                if(m.containsKey(a.nganh)) {
                    m.get(a.nganh).add(a);
                }
                else {
                    ArrayList<giangvien> arr = new ArrayList<>();
                    arr.add(a);
                    m.put(a.nganh, arr);
                }
            }
            int q = Integer.parseInt(sc.nextLine());
            while(q-- > 0) {
                String s = sc.nextLine();
                giangvien a = new giangvien("a b c", s);
                System.out.println("DANH SACH GIANG VIEN BO MON " + a.nganh + ":");

                for(giangvien i : m.get(a.nganh)) System.out.println(i);
            }
        }
    }

    static class giangvien implements Comparable<giangvien> {
        String ma, ten, nganh;
        static int t = 0;

        giangvien () {}
        giangvien (giangvien b) {
            this.ma = b.ma;
            this.ten = b.ten;
            this.nganh = b.nganh;
        }
        giangvien (String ten, String nganh) {
            t++;
            this.ma = "GV" + String.format("%02d", t);
            this.ten = ten;
            this.nganh = getNganh(nganh);
        }

        String getNganh(String nganh) {
            String[] tmp = nganh.trim().toUpperCase().split("\\s+");
            StringBuilder x = new StringBuilder();
            for(String s : tmp) {
                x.append(s.charAt(0));
            }
            return x.toString();
        }

        String getTen() {
            String[] x = ten.trim().toLowerCase().split("\\s+");
            return x[x.length - 1];
        }

        @Override
        public int compareTo(giangvien b) {
            if(this.getTen().equals(b.getTen())) return this.ma.compareTo(b.ma);
            return this.getTen().compareTo(b.getTen());
        }

        @Override
        public String toString() {
            return ma + " " + ten + " " + nganh;
        }

    }
}