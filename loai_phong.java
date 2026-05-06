import java.util.*;
import java.io.*;

public class loai_phong {
    public static void main(String[] args) throws IOException {
        ArrayList<LoaiPhong> ds = new ArrayList<>();
        Scanner in = new Scanner(new File("PHONG.in"));
        int n = Integer.parseInt(in.nextLine());
        while(n-->0){
            ds.add(new LoaiPhong(in.nextLine()));
        }
        Collections.sort(ds);
        for(LoaiPhong tmp : ds){
            System.out.println(tmp);
        }
    }

    static class LoaiPhong implements Comparable<LoaiPhong> {
        String ma, ten;
        int gia;
        double phi;

        LoaiPhong (String info) {
            String[] tt = info.split("\\s+");
            this.ma = tt[0];
            this.ten = tt[1];
            this.gia = Integer.parseInt(tt[2]);
            this.phi = Double.parseDouble(tt[3]);
        }

        @Override
        public int compareTo(LoaiPhong b) {
            return this.ten.compareTo(b.ten);
        }

        @Override
        public String toString() {
            return this.ma + " " + this.ten + " " + this.gia + " " + this.phi;
        }
    }
}