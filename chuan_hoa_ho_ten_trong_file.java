import java.util.*;
import java.io.*;

public class chuan_hoa_ho_ten_trong_file {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DATA.in"));
        while(sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if(line.equals("END")) break;
            System.out.println(chuanhoa(line));
        }
    }

    static String chuanhoa(String s) {
        StringBuilder sb = new StringBuilder();
        String[] words = s.split("\\s+");

        for(String word : words) {
            sb.append(word.substring(0, 1).toUpperCase()).append(word.substring(1).toLowerCase()).append(" ");
        }

        return sb.toString().trim();
    }
}