import java.util.*;
import java.io.*;

public class so_nt_lon_nhat_trong_file {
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
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        sang();
        ObjectInputStream oi = new ObjectInputStream(new BufferedInputStream(new FileInputStream("DATA.in")));
        ArrayList<Integer> arr = (ArrayList<Integer>) oi.readObject();

        Map<Integer, Integer> m = new TreeMap<>();
        for (Integer i : arr) {
            if(ls[i]) m.put(i, m.getOrDefault(i, 0) + 1);
        }

        int cnt = 0;
        for(Integer key : ((TreeMap<Integer, Integer>) m).descendingKeySet()) {
            if(cnt++ == 10) break;
            System.out.println(key + " " + m.get(key));
        }
    }
}