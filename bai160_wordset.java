import java.util.*;

public class bai160_wordset {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        WordSet s1 = new WordSet(in.nextLine());
        WordSet s2 = new WordSet(in.nextLine());
        System.out.println(s1.union(s2));
        System.out.println(s1.intersection(s2));
    }

    static class WordSet {
        Set<String> a;

        WordSet (WordSet b) {
            this.a = new TreeSet<>(b.a);
        }
        
        WordSet (String s) {
            this.a = new TreeSet<>();
            String[] x = s.trim().toLowerCase().split("\\s+");
            for(int i = 0; i < x.length; i++) {
                a.add(x[i]);
            }
        }

        WordSet union(WordSet b) {
            WordSet u = new WordSet(this);
            u.a.addAll(b.a);
            return u;
        } 

        WordSet intersection(WordSet b) {
            WordSet i = new WordSet(this);
            i.a.retainAll(b.a);
            return i;
        }

        WordSet different(WordSet b) {
            WordSet d = new WordSet(this);
            d.a.removeAll(b.a);
            return d;
        }

        @Override
        public String toString() {
            StringBuilder x = new StringBuilder();
            for (String i : a) {
                x.append(i).append(" ");
            }
            return x.toString();
        }
    }
}