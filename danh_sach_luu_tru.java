import java.util.*;
import java.io.*;
import java.time.*;
import java.time.format.*;
import java.time.temporal.*;

public class danh_sach_luu_tru {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("KHACH.in"));
        ArrayList<khach> arr = new ArrayList<>();

        while(sc.hasNextLine()) {
            int n = Integer.parseInt(sc.nextLine());
            while(n-- > 0) {
                khach a = new khach(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine());
                arr.add(a);
            }
        }
        Collections.sort(arr, (a, b) -> Long.compare(b.luutru, a.luutru));
        arr.forEach(i -> {
            System.out.println(i);
        });
    }

    static class khach {
        String ma, ten, maphong, den, di;
        long luutru;
        static int sma = 0;

        khach (String ten, String maphong, String den, String di) {
            sma++;
            this.ma = "KH" + String.format("%02d", sma);
            this.ten = ten;
            this.maphong = maphong;
            this.den = den;
            this.di = di;
            this.luutru = this.ngayluutru();
        }

        long ngayluutru() {
            DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate d1 = LocalDate.parse(this.den, f);
            LocalDate d2 = LocalDate.parse(this.di, f);
            return ChronoUnit.DAYS.between(d1, d2);
        }        

        @Override
        public String toString() {
            return this.ma + " " + this.ten + " " + this.maphong + " " + this.luutru;
        }
    }
}