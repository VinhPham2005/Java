import java.util.*;

public class bai24_hinh_vuong {
    public static int solve(int[] p1, int[] p2) {
        if (p1[0] <= p2[0] && p1[1] <= p2[1] && p2[2] <= p1[2] && p2[3] <= p1[3]) {
            int e = Math.max((p1[3] - p1[1]), (p1[2] - p1[0]));
            return e * e;
        }
        if (p2[0] <= p1[0] && p2[1] <= p1[1] && p1[2] <= p2[2] && p1[3] <= p2[3]) {
            int e = Math.max((p2[3] - p2[1]), (p2[2] - p2[0]));
            return e * e;
        }   
        int[] p = new int[] {
            Math.min(p1[0], p2[0]),
            Math.min(p1[1], p2[1]),
            Math.max(p1[2], p2[2]),
            Math.max(p1[3], p2[3])
        };
        
        int e = Math.max((p[3] - p[1]), (p[2] - p[0]));
        return e * e;
    }
    public static void main(String[] args) {
        int[] p1 = new int[4];
        int[] p2 = new int[4];
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < 4; i++) p1[i] = sc.nextInt();
        for(int i = 0; i < 4; i++) p2[i] = sc.nextInt();
        sc.close();
        System.out.println(solve(p1, p2));
    }
}