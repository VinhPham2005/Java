import java.util.*;
import java.io.*;

public class bai80_so_khac_nhau_trong_file {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DATA.in"));
        Map<Integer, Integer> m = new TreeMap<>();
        while(sc.hasNext()) {
            int tmp = Integer.parseInt(sc.next());;
            m.put(tmp, m.getOrDefault(tmp, 0) + 1);
        }
        for(Map.Entry<Integer, Integer> i : m.entrySet()) {
            System.out.println(i.getKey() + " " + i.getValue());
        }
        sc.close();
    }
}