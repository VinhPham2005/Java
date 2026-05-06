import java.util.*;
import java.io.*;

public class bai83_liet_ke_tu_khac_nhau {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DATA.in"));
        Set<String> s = new TreeSet<>();
        while(sc.hasNext()) {
            s.add(sc.next().toLowerCase());
        }
        s.forEach(i -> {
            System.out.println(i);
        });
    }
}