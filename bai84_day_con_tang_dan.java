import java.util.*;
import java.io.*;

public class bai84_day_con_tang_dan {
    static int n;
    static ArrayList<Integer> a, x;
    static Set<String> s;
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DATA.in"));
        while(sc.hasNext()) {
            // try {
                n = Integer.parseInt(sc.nextLine());
                a = new ArrayList<>();
                x = new ArrayList<>();
                s = new TreeSet<>();
                String[] tmp = sc.nextLine().split("\\s+");
                for(String i : tmp) {
                    a.add(Integer.parseInt(i));
                }
                solve(0);
                for(String i : s){
                    System.out.println(i);
                };
            // } catch(Exception e) {
            //     System.out.println(e);
            // }
        }
    }

    static void solve(int i) {
        for(int j = i; j < n; j++) {
            x.add(a.get(j));
            if (check()) {
                // System.out.println(x);
                StringBuilder tmp = new StringBuilder();
                for(Integer k : x) {
                    tmp.append(k).append(" ");
                }
                s.add(tmp.toString().trim());
            }
            if(j < n) solve(j + 1);
            x.remove(x.size() - 1);
        }
    }

    static boolean check() {
        for(int i = 1; i < x.size(); i++) {
            if(x.get(i) < x.get(i - 1)) 
                return false;
        }
        return x.size() >= 2;
    }
}