import java.util.*;

public class bai61_dao_tu {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)){
            int t = sc.nextInt();
            sc.nextLine();
            while(t-- > 0) {
                String[] s = sc.nextLine().trim().split("\\s+");
                for(String i : s) {
                    System.out.print(new StringBuilder(i).reverse().toString() +" ");
                }
                System.out.println();
            }
        }
    }
}