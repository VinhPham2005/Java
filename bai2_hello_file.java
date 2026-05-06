import java.io.*;
import java.util.*;

public class bai2_hello_file {
    public static void main(String[] args) {
        File f = new File("Hello.txt");
        try {
            Scanner sc = new Scanner(f);
            while (sc.hasNextLine()) {
                System.out.println(sc.nextLine());
            }
            sc.close();
        }
        catch (FileNotFoundException e) {

        }
    }
}