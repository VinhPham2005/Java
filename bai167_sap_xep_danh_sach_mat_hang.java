import java.util.*;

public class bai167_sap_xep_danh_sach_mat_hang {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            int t = Integer.parseInt(sc.nextLine());
            ArrayList<hanghoa> arr = new ArrayList<>();
            while(t-- > 0) {
                hanghoa a = new hanghoa(sc.nextLine(), sc.nextLine(), Double.parseDouble(sc.nextLine()), Double.parseDouble(sc.nextLine()));
                arr.add(a);
            }
            Collections.sort(arr);
            for(hanghoa i : arr) System.out.println(i);
        }
    }

    static class hanghoa implements Comparable<hanghoa>{
        String ma, ten, loai;
        double mua, ban;
        double loinhuan;
        static int t = 0;

        hanghoa () {}

        hanghoa (hanghoa b) {
            this.ma = new String(b.ma);
            this.ten = new String(b.ten);
            this.loai = new String(b.loai);
            this.mua = b.mua;
            this.ban = b.ban;
        }

        hanghoa (String ten, String loai, double mua, double ban) {
            t++;
            this.ma = String.format("%d", t);
            this.ten = ten;
            this.loai = loai;
            this.mua = mua;
            this.ban = ban;
            this.loinhuan = ban - mua;
        }

        @Override
        public int compareTo(hanghoa b) {
            return Double.compare(b.loinhuan, this.loinhuan);
        }

        @Override
        public String toString() {
            return ma + " " + ten + " " + loai + " " + String.format("%.2f", loinhuan);
        }

    }
}