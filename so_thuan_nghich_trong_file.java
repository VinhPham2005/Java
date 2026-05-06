import java.util.*;
import java.io.*;

public class so_thuan_nghich_trong_file {
    static boolean check(int n) {
        String s = Integer.toString(n);
        if(s.length() % 2 == 0 || s.length() == 1) return false;

        int l = 0, r = s.length() - 1;
        while(l <= r) {
            if((s.charAt(l) - '0') % 2 == 0 || (s.charAt(r) - '0') % 2 == 0) return false;
            if(s.charAt(l) != s.charAt(r)) return false;
            l++;
            r--;
        }
        return true;
    }
    public static void main(String[] args) throws ClassNotFoundException, IOException {
        ObjectInputStream oi1 = new ObjectInputStream(new BufferedInputStream(new FileInputStream("DATA1.in")));
        ObjectInputStream oi2 = new ObjectInputStream(new BufferedInputStream(new FileInputStream("DATA2.in")));

        ArrayList<Integer> arr1 = (ArrayList<Integer>) oi1.readObject();
        ArrayList<Integer> arr2 = (ArrayList<Integer>) oi2.readObject();

        Map<Integer, Integer> m = new TreeMap<>();

        for(Integer i : arr1) {
            if(check(i) && arr2.contains(i)) {
                m.put(i, m.getOrDefault(i, 0) + 1);
            }
        }

        for(Integer i : arr2) {
            if(m.containsKey(i)) {
                m.put(i, m.get(i) + 1);
            }
        }

        int n = 0;
        for(Map.Entry<Integer, Integer> entry : m.entrySet()) {
            if(n++ == 10) break;
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
    }
}