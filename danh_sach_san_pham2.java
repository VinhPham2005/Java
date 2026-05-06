import java.util.*;
import java.io.*;

public class danh_sach_san_pham2 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("SANPHAM.in"));
        ArrayList<sp> arr = new ArrayList<>();

        while(sc.hasNextLine()) {
            int t = Integer.parseInt(sc.nextLine());
            while(t-- > 0) {
                sp a = new sp(sc.nextLine(), sc.nextLine(), Integer.parseInt(sc.nextLine()), Integer.parseInt(sc.nextLine()));
                arr.add(a);
            }
        }

        Collections.sort(arr, new Comparator<sp>() {
            public int compare(sp a, sp b) {
                if(a.gia == b.gia) return a.ma.compareTo(b.ma);
                return b.gia - a.gia;
            }
            
        });
        arr.forEach(i -> {
            System.out.println(i);
        });
    }

    static class sp {
        String ma, ten;
        int gia, bh;

        sp (String ma, String ten, int gia, int bh) {
            this.ma = ma;
            this.ten = ten;
            this.gia = gia;
            this.bh = bh;
        }

        @Override 
        public String toString() {
            return this.ma + " " + this.ten + " " + this.gia + " " + this.bh;
        }
    }
}