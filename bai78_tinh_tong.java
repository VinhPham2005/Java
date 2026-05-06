import java.util.*;
import java.io.*;

public class bai78_tinh_tong {
    public static void main(String[] args) {
        try {
            File file = new File("DATA.in");
            long s = 0;
            Scanner sc = new Scanner(file);
            while(sc.hasNext()) {
                try {
                    String t = sc.next();
                    s += Integer.parseInt(t);
                }
                catch(Exception e) {

                }
            }
            System.out.println(s);
        }
        catch(Exception e) {

        }
    }
}