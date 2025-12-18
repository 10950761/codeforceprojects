import java.io.*;
import java.util.*;

public class HoneyCake {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        
        StringTokenizer st = new StringTokenizer(br.readLine());
        long w = Long.parseLong(st.nextToken());
        long h = Long.parseLong(st.nextToken());
        long d = Long.parseLong(st.nextToken());
        long n = Long.parseLong(br.readLine());
        
        if (n == 1) {
            pw.println("0 0 0");
            pw.close();
            return;
        }
        
        // Get divisors of w that divide n
        List<Long> divW = getCommonDivisors(w, n);
        // Get divisors of h
        List<Long> divH = getDivisors(h);
        // Get divisors of d
        List<Long> divD = getDivisors(d);
        
        Collections.sort(divW);
        Collections.sort(divH);
        Collections.sort(divD);
        
        boolean found = false;
        long ansA = -1, ansB = -1, ansC = -1;
        
        // Try all a (divisor of w and n)
        for (long a : divW) {
            if (a > n) continue;
            
            // Try all b dividing h
            for (long b : divH) {
                if (b > n/a) continue;
                if ((n/a) % b != 0) continue;
                
                long c = n / (a * b);
                
                // Check c divides d
                if (d % c != 0) continue;
                
                // Found
                ansA = a;
                ansB = b;
                ansC = c;
                found = true;
                break;
            }
            if (found) break;
        }
        
        if (found) {
            pw.println((ansA-1) + " " + (ansB-1) + " " + (ansC-1));
        } else {
            pw.println(-1);
        }
        
        pw.close();
    }
    
    static List<Long> getDivisors(long x) {
        List<Long> divisors = new ArrayList<>();
        for (long i = 1; i * i <= x; i++) {
            if (x % i == 0) {
                divisors.add(i);
                if (i != x / i) {
                    divisors.add(x / i);
                }
            }
        }
        return divisors;
    }
    
    static List<Long> getCommonDivisors(long x, long y) {
        List<Long> divisors = new ArrayList<>();
        for (long i = 1; i * i <= x; i++) {
            if (x % i == 0) {
                if (y % i == 0) divisors.add(i);
                long other = x / i;
                if (other != i && y % other == 0) divisors.add(other);
            }
        }
        return divisors;
    }
}