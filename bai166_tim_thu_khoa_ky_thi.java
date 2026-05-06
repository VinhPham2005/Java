import java.util.*;

public class bai166_tim_thu_khoa_ky_thi {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            int t = Integer.parseInt(sc.nextLine());
            ArrayList<thisinh> arr = new ArrayList<>();
            while(t-- > 0)  {
                thisinh a = new thisinh(sc.nextLine(), sc.nextLine(), Double.parseDouble(sc.nextLine()), Double.parseDouble(sc.nextLine()), Double.parseDouble(sc.nextLine()));
                arr.add(a);
            }
            Collections.sort(arr);
            for(thisinh i : arr) {
                if(i.compareTo(arr.get(0)) == 0) 
                    System.out.println(i);
            }
        }
    }

    static class thisinh implements Comparable<thisinh> {
        String ma, ten, ngaysinh;
        double toan, li, hoa;
        static int t = 0;

        thisinh (String ten, String ngaysinh, double toan, double li, double hoa) {
            t++;
            this.ma = String.format("%d", t);
            this.ten = ten;
            this.ngaysinh = ngaysinh;
            this.toan = toan;
            this.li = li;
            this.hoa = hoa;
        }

        double getUuTien() {
            Map<String, Double> m = new HashMap<>();
            m.put("KV1", 0.5);
            m.put("KV2", 1.0);
            m.put("KV3", 2.5);
            return m.get(ma.substring(0,3));
        }

        String format(double diem) {
            return String.format("%.1f",diem).replaceAll("\\.0$", "");
        }

        String trangthai() {
            double diem = toan + li + hoa;
            double uutien = getUuTien();
            String trung = diem + uutien >= 24 ? "TRUNG TUYEN" : "TRUOT";
            return format(uutien) + " " + format(diem) + " " + trung;
        }

        double diemthi() {
            return toan + li + hoa;
        }

        @Override
        public String toString() {
            return ma + " " + ten + " " + ngaysinh + " " + diemthi();
        }

        @Override
        public int compareTo(thisinh b) {
            return Double.compare(b.diemthi(), this.diemthi());
        }

    }
}