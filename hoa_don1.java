import java.util.*;
import java.io.*;

public class hoa_don1 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc1 = new Scanner(new File("DATA1.in"));
        Scanner sc2 = new Scanner(new File("DATA2.in"));
        Map<String, sp> sps = new HashMap<>();
        ArrayList<hd> arr = new ArrayList<>();

        while(sc1.hasNextLine()) {
            int t = Integer.parseInt(sc1.nextLine());
            while(t-- > 0) {
                String ma = sc1.nextLine();
                sp a = new sp(ma, sc1.nextLine(), Long.parseLong(sc1.nextLine()), Long.parseLong(sc1.nextLine()));

                sps.put(ma, a);
            }
        }

        while(sc2.hasNextLine()) {
            int t = Integer.parseInt(sc2.nextLine());
            while(t-- > 0) {
                String[] s = sc2.nextLine().trim().split("\\s+");
                hd a = new hd(s[0], Integer.parseInt(s[1]), sps.get(s[0].substring(0, 2)), s[0].charAt(2) - '0');
                arr.add(a);
            }
        }

        arr.forEach(i -> {
            System.out.println(i);
        });
    }

    static class sp {
        String ma, ten;
        long gia1, gia2;

        sp (String ma, String ten, long gia1, long gia2) {
            this.ma = ma;
            this.ten = ten;
            this.gia1 = gia1;
            this.gia2 = gia2;
        }
    }

    static class hd {
        sp s;
        String ma;
        int sl, loai;
        long giamgia, gia, thanhtien;
        static int sma;

        hd (String ma, int sl, sp s, int loai) {
            sma++;
            this.ma = ma + String.format("-%03d", sma);
            this.s = s;
            this.sl = sl;
            if(loai == 1) {
                this.thanhtien = this.sl * this.s.gia1;
            }
            else {
                this.thanhtien = this.sl * this.s.gia2;
            }
            
            if(50 <= sl && sl < 100) this.giamgia = this.thanhtien * 15 / 100;
            else if(100 <= sl && sl < 150) this.giamgia = this.thanhtien * 3 / 10;
            else if(this.sl >= 150) this.giamgia = this.thanhtien * 5 / 10;

            this.gia = this.thanhtien - this.giamgia;
        }

        @Override
        public String toString() {
            return this.ma + " " + this.s.ten + " " + this.giamgia + " " + this.gia;
        }
    }
}