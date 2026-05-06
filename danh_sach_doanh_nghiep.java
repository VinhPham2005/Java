import java.util.*;
import java.io.*;

public class danh_sach_doanh_nghiep {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("data.in"));
        ArrayList<dn> arr = new ArrayList<>();
        while(sc.hasNext()) {
            int n = Integer.parseInt(sc.nextLine());
            while(n-- > 0) {
                dn a = new dn(sc.nextLine(), sc.nextLine(), Integer.parseInt(sc.nextLine()));
                arr.add(a);
            }
        }
        Collections.sort(arr);
        arr.forEach(i -> {
            System.out.println(i);
        });
    }

    static class dn implements Comparable<dn> {
        String ma, ten;
        int sl;

        dn (String ma, String ten, int sl) {
            this.ma = ma;
            this.ten = ten;
            this.sl = sl;
        }

        @Override
        public int compareTo(dn b) {
            return this.ma.compareTo(b.ma);
        }

        @Override 
        public String toString() {
            return this.ma + " " + this.ten + " " + this.sl;
        }
    }
}