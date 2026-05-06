import java.util.*;

public class danh_sach_thuc_tap {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            Map<String, ArrayList<thuctap>> m = new HashMap<>();
            int n = Integer.parseInt(sc.nextLine());
            while(n-- > 0) {
                String ma = sc.nextLine();
                String ten = sc.nextLine();
                String lop = sc.nextLine();
                String email = sc.nextLine();
                String dn = sc.nextLine();
                // arr.add(new thuctap(ma, ten, lop, email, dn));

                if(m.containsKey(dn)) {
                    m.get(dn).add(new thuctap(ma, ten, lop, email, dn));
                }
                else {
                    ArrayList<thuctap> arr = new ArrayList<>();
                    arr.add(new thuctap(ma, ten, lop, email, dn));
                    m.put(dn, arr);
                }
            }

            int q = Integer.parseInt(sc.nextLine());
            while(q-- > 0) {
                String s = sc.nextLine();
                ArrayList<thuctap> arr = m.get(s);
                Collections.sort(arr);
                for(thuctap i : arr) System.out.println(i);
            } 

        }
    }

    static class thuctap implements Comparable<thuctap> {
        static int t = 0;
        int stt;
        String ma, ten, lop, email, dn;
        
        thuctap (String ma, String ten, String lop, String email, String dn) {
            t++;
            this.stt = t;
            this.ma = ma;
            this.ten = ten;
            this.lop = lop;
            this.email = email;
            this.dn = dn;
        }

        @Override
        public int compareTo(thuctap b) {
            if(this.ten.equals(b.ten))
                return this.stt - b.stt;
            return this.ten.compareTo(b.ten);
        }

        @Override
        public String toString() {
            return this.stt + " " + this.ma + " " + this.ten + " " + this.lop + " " + this.email + " " + this.dn;
        }
        
    }
}