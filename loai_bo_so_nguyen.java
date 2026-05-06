import java.util.*;
import java.io.*;

public class loai_bo_so_nguyen {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DATA.in"));
        ArrayList<String> arr = new ArrayList<>();
        while(sc.hasNext()) {
            String tok = sc.next();
            try {
                int n = Integer.parseInt(tok);
            } catch (Exception e) {
                arr.add(tok);
            }
        }

        Collections.sort(arr);

        arr.forEach(i -> {
            System.out.print(i + " ");
        });
    }
}