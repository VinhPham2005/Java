import java.io.*;
import java.util.*;

public class lop_pair_generic {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(new File("DATA.in"));
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            boolean check = false;
            for(int i = 2; i <= 2*Math.sqrt(n); i++){
                Pair<Integer, Integer> p = new Pair<>(i, n-i);
                if(p.isPrime()){
                    System.out.println(p);
                    check = true;
                    break; 
                }
            }
            if(!check) System.out.println(-1);
        }
    }

    static class Pair<T extends Number, U extends Number> {
        T first;
        U second;

        Pair(T first, U second) {
            this.first = first;
            this.second = second;
        }

        boolean isPrime() {
            return isPrime(first.intValue()) && isPrime(second.intValue());
        }

        boolean isPrime(int n) {
            if(n < 2) return false;
            for(int i = 2; i <= Math.sqrt(n); i++) {
                if(n % i == 0) return false;
            }

            return true;
        }

        @Override 
        public String toString() {
            return first + " " + second;
        }
    } 
}