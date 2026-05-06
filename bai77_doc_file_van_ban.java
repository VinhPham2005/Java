import java.util.*;
import java.io.*;

public class bai77_doc_file_van_ban {
    public static void main(String[] args) {
        try {
            FileInputStream in = new FileInputStream("DATA.in");
            int s;
            while((s = in.read()) != -1) {
                System.out.print((char)s);
            }
            in.close();
        }
        catch(IOException e) {
            e.printStackTrace();
        }
    }
}