import java.util.*;

public class bai183_tre_nhat_gia_nhat {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int t = Integer.parseInt(sc.nextLine());
            ArrayList<nguoi> arr = new ArrayList<>();
            while(t-- > 0) {
                arr.add(new nguoi(sc.next(), sc.next()));
            }
            Collections.sort(arr);
            // for(nguoi i : arr) System.out.println(i.ten + " " + i.ngaysinh);
            System.out.println(arr.get(0).ten);
            System.out.println(arr.get(arr.size() - 1).ten);
        }
    }

    static class nguoi implements Comparable<nguoi> {
        String ten, ngaysinh;

        nguoi() {}
        nguoi(String ten, String ngaysinh) {
            this.ten = ten;
            this.ngaysinh = ngaysinh;
        }

        @Override
        public int compareTo(nguoi b) {
            String[] x = this.ngaysinh.split("/");
            String[] y = b.ngaysinh.split("/");
            String c = x[2] + x[1] + x[0];
            String d = y[2] + y[1] + y[0];
            return d.compareTo(c);
        }
    }
}