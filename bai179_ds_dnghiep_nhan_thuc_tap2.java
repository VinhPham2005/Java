import java.util.*;

public class bai179_ds_dnghiep_nhan_thuc_tap2 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int t = Integer.parseInt(sc.nextLine());
            ArrayList<doanhnghiep> arr = new ArrayList<>();
            while (t-- > 0) {
                doanhnghiep a = new doanhnghiep(sc.nextLine(), sc.nextLine(), Integer.parseInt(sc.nextLine()));
                arr.add(a);
            }
            int q = sc.nextInt();
            while(q-- > 0) {
                int a = sc.nextInt(), b = sc.nextInt();
                int l = Math.min(a, b), r = Math.max(a, b);
                System.out.printf("DANH SACH DOANH NGHIEP NHAN TU %d DEN %d SINH VIEN:\n", l, r);
                
                ArrayList<doanhnghiep> x = new ArrayList<>();
                for(doanhnghiep i : arr) {
                    if(l <= i.sl && i.sl <= r) {
                        x.add(i);                        
                    }
                }
                Collections.sort(x);
                for(doanhnghiep i : x) {
                    System.out.println(i);
                }
            }
        }
    }

    static class doanhnghiep implements Comparable<doanhnghiep> {
        String ma, ten;
        int sl;

        doanhnghiep () {}
        doanhnghiep (doanhnghiep b) {
            this.ma = b.ma;
            this.ten = b.ten;
            this. sl = b.sl;
        }
        doanhnghiep(String ma, String ten, int sl) {
            this.ma = ma;
            this.ten = ten;
            this.sl = sl;
        }

        @Override
        public int compareTo(doanhnghiep b) {
            if(this. sl == b.sl) return this.ma.compareTo(b.ma);
            return b.sl - this.sl;
        }

        @Override
        public String toString() {
            return ma + " " + ten + " " + String.format("%d", sl);
        }

    }
}