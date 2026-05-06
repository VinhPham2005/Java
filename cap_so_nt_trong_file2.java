import java.util.*;
import java.io.*;

public class cap_so_nt_trong_file2 {
    static boolean ls[] = new boolean[1000001];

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
        ObjectInputStream oi1 = new ObjectInputStream(new BufferedInputStream(new FileInputStream("DATA1.in")));
        ObjectInputStream oi2 = new ObjectInputStream(new BufferedInputStream(new FileInputStream("DATA2.in")));

        ArrayList<Integer> arr1 = (ArrayList<Integer>) oi1.readObject();
        ArrayList<Integer> arr2 = (ArrayList<Integer>) oi2.readObject();

        Map<Integer, Integer> m = new TreeMap<>();
        for(Integer i : arr1) {
            if(ls[i] && ls[1000000 - i] && arr1.contains(1000000 - i) && i < (1000000 - i) && !arr2.contains(i) && !arr2.contains(1000000 - i)) {
                m.put(i, 1000000 - i);
            }
        }
        m.forEach((i, j) -> {
            System.out.println(i + " " + j);
        });
    }
}