import java.util.*;

public class bai177_tim_kiem_giang_vien {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int t = Integer.parseInt(sc.nextLine());
            ArrayList<giangvien> arr = new ArrayList<>();
            while(t-- > 0) {
                giangvien a = new giangvien(sc.nextLine(), sc.nextLine());
                arr.add(a);
            }
            int q = Integer.parseInt(sc.nextLine());
            while(q-- > 0) {
                String s = sc.nextLine();
                System.out.println("DANH SACH GIANG VIEN THEO TU KHOA " + s + ":");
                
                for (giangvien i : arr) {
                    if(i.ten.toLowerCase().contains(s.toLowerCase())) System.out.println(i);
                }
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