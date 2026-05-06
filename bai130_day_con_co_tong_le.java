import java.util.*;

public class bai130_day_con_co_tong_le {
    static int n;
    static ArrayList<ArrayList<Integer>> s;
    static Integer[] a;

    static void Try(int i, ArrayList<Integer> tmp, int sum) {
        if(sum % 2 == 1) {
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
                        // if(a.size() != b.size()) return a.size() - b.size();
                        
                        for(int i = 0; i < Math.min(a.size(), b.size()); i++) {
                            if(!a.get(i).equals(b.get(i))) {
                                return a.get(i) - b.get(i);
                            }
                        }
                        // return 0;
                        return a.size() - b.size();
                    } 
                });
                for(ArrayList<Integer> i : s) {
                    for(int j : i) {
                        System.out.print(j + " ");
                    }
                    System.out.println();
                }
            }
        }
    }
}