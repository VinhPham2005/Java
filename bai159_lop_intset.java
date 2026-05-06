import java.util.*;

public class bai159_lop_intset {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt(), a[] = new int[n], b[] = new int[m];
        for(int i = 0; i<n; i++) a[i] = sc.nextInt();
        for(int i = 0; i<m; i++) b[i] = sc.nextInt();
        IntSet s1 = new IntSet(a);
        IntSet s2 = new IntSet(b);
        IntSet s3 = s1.union(s2);
        System.out.println(s3);
    }

    static class IntSet {
        Set<Integer> a;

        IntSet (IntSet b) {
            this.a = new TreeSet<>(b.a);
        }
        
        IntSet (int[] a) {
            this.a = new TreeSet<>();
            this.a = new TreeSet<>();
            for(int i = 0; i < a.length; i++) {
                this.a.add(a[i]);
            }
        }

        IntSet union(IntSet b) {
            IntSet u = new IntSet(this);
            u.a.addAll(b.a);
            return u;
        } 

        IntSet intersection(IntSet b) {
            IntSet i = new IntSet(this);
            i.a.retainAll(b.a);
            return i;
        }

        IntSet different(IntSet b) {
            IntSet d = new IntSet(this);
            d.a.removeAll(b.a);
            return d;
        }

        @Override
        public String toString() {
            StringBuilder x = new StringBuilder();
            for (Integer i : a) {
                x.append(i).append(" ");
            }
            return x.toString();
        }
    }
}