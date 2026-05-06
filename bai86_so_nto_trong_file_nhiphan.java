import java.util.*;
import java.io.*;

public class bai86_so_nto_trong_file_nhiphan {
    static boolean[] ls = new boolean[1000001];

    static void sang() {
        for(int i = 0; i <= 1000000; i++) ls[i] = true;
        ls[0] = ls[1] = false;

        for(int i = 2; i <= 1000; i++) {
            if(ls[i]) {
                for(int j = i * i; j <= 1000000; j += i) {
                    ls[j] = false;
                }
            }
        }
    }
    public static void main(String[] args) throws ClassNotFoundException, IOException {
        sang();
        ObjectInputStream oi = new ObjectInputStream(new BufferedInputStream(new FileInputStream("SONGUYEN.in")));
        Map<Integer, Integer> m = new TreeMap<>();
        ArrayList<Integer> arr = (ArrayList<Integer>) oi.readObject();
        for (Integer i : arr) {
            if(ls[i])   
                m.put(i, m.getOrDefault(i, 0) + 1);
        }
        m.forEach((i, j) -> {
            System.out.println(i + " " + j);
        });
    }
}