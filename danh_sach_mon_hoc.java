import java.util.*;
import java.io.*;

public class danh_sach_mon_hoc {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("MONHOC.in"));   
        ArrayList<MH> arr = new ArrayList<>();
        while(sc.hasNextLine()) {
            int n = Integer.parseInt(sc.nextLine());
            while(n-- > 0) {
                MH a = new MH(sc.nextLine(), sc.nextLine(), Integer.parseInt(sc.nextLine()));
                arr.add(a);
            }
        }
        Collections.sort(arr);
        arr.forEach(i -> {
            System.out.println(i);
        });
    }

    static class MH implements Comparable<MH> {
        String ma, ten;
        int sotin;

        MH (String ma, String ten, int sotin) {
            this.ma = ma;
            this.ten = ten;
            this.sotin = sotin;
        }

        @Override
        public int compareTo(MH b) {
            return this.ten.compareTo(b.ten);
        }

        @Override
        public String toString() {
            return this.ma + " " + this.ten + " " + this.sotin;
        }
    }
}