import java.util.*;
import java.io.*;

public class bai82_so_khac_nhau_trong_file3 {
    public static void main(String[] args) throws FileNotFoundException, IOException, ClassNotFoundException {
        ObjectInputStream di = new ObjectInputStream(new FileInputStream("DATA.in"));
        Map<Integer, Integer> m = new TreeMap<>();
        ArrayList<Integer> arr = (ArrayList<Integer>) di.readObject();
        arr.forEach(i -> {
            m.put(i, m.getOrDefault(i, 0) + 1);
        });
        m.forEach((i, j) -> {
            System.out.println(i + " " + j);
        });
    }
}