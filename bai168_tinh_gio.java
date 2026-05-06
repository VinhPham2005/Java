import java.util.*;

public class bai168_tinh_gio {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            int t = Integer.parseInt(sc.nextLine());
            ArrayList<nguoichoi> arr = new ArrayList<>();
            while(t-- > 0) {
                nguoichoi a = new nguoichoi(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine());
                arr.add(a);
            }
            Collections.sort(arr);
            for(nguoichoi i : arr) System.out.println(i);

        }
    }

    static class nguoichoi implements Comparable<nguoichoi> {
        String  ma, ten, tongthoigian;
        ArrayList<Integer> vao, ra; 
        long thoigian;

        nguoichoi () {
            this.vao = new ArrayList<>();
            this.ra = new ArrayList<>();
        }

        nguoichoi (nguoichoi b) {
            this.ma = b.ma;
            this.vao = new ArrayList<>(b.vao);
            this.ra = new ArrayList<>(b.ra);
            this.ra = b.ra;
            this.tongthoigian = b.tongthoigian;
            this.thoigian = b.thoigian;
        }

        nguoichoi (String ma, String ten, String vao, String ra) {
            this.vao = new ArrayList<>();
            this.ra = new ArrayList<>();
            this.ma = ma;
            this.ten = ten;
            for(String i : vao.split(":")) {
                this.vao.add(Integer.parseInt(i));

            }
            for(String i : ra.split(":")) {
                this.ra.add(Integer.parseInt(i)); 

            }
            this.thoigian = tinhThoiGian();
            this.tongthoigian = String.format("%d gio %d phut", thoigian / 60 , thoigian % 60);
        }

        long tinhThoiGian() {
            long start = vao.get(0) * 60 + vao.get(1);
            long end = ra.get(0) * 60 + ra.get(1);
            return end - start;
        }

        @Override
        public int compareTo(nguoichoi b) {
            return Long.compare(b.thoigian, this.thoigian);
        }

        @Override
        public String toString() {
            return ma + " " + ten + " " + tongthoigian;
        }
    }
}