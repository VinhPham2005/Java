import java.util.*;

public class bai76_danh_sach_mat_hang {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            ArrayList<hanghoa> a = new ArrayList<>();
            int t = Integer.parseInt(sc.nextLine()); 

            while(t-- > 0) {
                String ten = sc.nextLine();
                String donvi = sc.nextLine();
                int mua = Integer.parseInt(sc.nextLine());
                int ban = Integer.parseInt(sc.nextLine());
                a.add(new hanghoa(ten, donvi, mua, ban));
            }

            Collections.sort(a);
            for(hanghoa i : a) {
                i.in();
            }
        }
    }

    static class hanghoa implements Comparable<hanghoa> {
        String ma, ten, donvi;
        int mua, ban;
        static int dem = 0;

        hanghoa (String ten, String donvi, int mua, int ban) {
            dem++;
            this.ma = "MH" + String.format("%03sd", dem);
            this.ten = ten;
            this.donvi = donvi;
            this.mua = mua;
            this.ban = ban;
        }

        int loiNhuan() {
            return ban - mua;
        }

        void in() {
            System.out.printf("%s %s %s %d %d %d\n", ma, ten, donvi, mua, ban, loiNhuan());
        }

        @Override
        public int compareTo(hanghoa b) {
            if (this.loiNhuan() == b.loiNhuan()) return this.ma.compareTo(b.ma);
            return b.loiNhuan() - this.loiNhuan();
        }
    }
}