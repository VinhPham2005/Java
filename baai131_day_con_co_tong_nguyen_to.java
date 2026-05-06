import java.util.*;

public class baai131_day_con_co_tong_nguyen_to {
    static int n;
    static ArrayList<ArrayList<Integer>> s;
    static Integer[] a;

    static boolean check(int n) {
        if(n < 2) return false;
        for(int i = 2; i * i <= n; i++) {
            if(n % i == 0) return false;
        } 
        return true;
    }

    static void Try(int i, ArrayList<Integer> tmp, int sum) {
        if(check(sum)) {
            s.add(new ArrayList<Integer>(tmp));
        }
        for(int j = i; j < n; j++) {
            tmp.add(a[j]);
            Try(j + 1, tmp, sum + a[j]);
            tmp.remove(tmp.size() - 1);
        }
    }
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int t = sc.nextInt();
            while(t-- > 0) {
                n = sc.nextInt();
                a = new Integer[n];
                s = new ArrayList<>();
                for(int i = 0; i < n; i++) a[i] = sc.nextInt();
                Arrays.sort(a, Collections.reverseOrder());

                ArrayList<Integer> tmp = new ArrayList<>();
                Try(0, tmp, 0);

                Collections.sort(s, new Comparator<ArrayList<Integer>> () {
                    @Override
                    public int compare(ArrayList<Integer> a, ArrayList<Integer> b) {
                        for(int i = 0; i < Math.min(a.size(), b.size()); i++) {
                            if(!a.get(i).equals(b.get(i))) {
                                return a.get(i) - b.get(i);
                            }
                        }   
                        return a.size() - b.size();
                    }
                });
                for(ArrayList<Integer> i : s) {
                    for(Integer j : i) {
                        System.out.print(j + " ");
                    }
                    System.out.println();
                }
            }
        }
    }
}