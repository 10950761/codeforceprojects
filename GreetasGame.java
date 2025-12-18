import java.io.*;
import java.util.*;

public class GreetasGame{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        
        int t = Integer.parseInt(br.readLine());
        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine());
            long[] a = new long[n + 1];
            StringTokenizer st = new StringTokenizer(br.readLine());
            long S = 0;
            for (int i = 1; i <= n; i++) {
                a[i] = Long.parseLong(st.nextToken());
                S += a[i];
            }
            
            // Minimum rounds from the sum condition
            long denom = 2L * (n - 1);
            long R_lower = (S + denom - 1) / denom;
            
            if (n % 2 == 1) { // odd n
                // Compute c_n using recurrence
                long c_prev = 0; // c1
                for (int i = 2; i <= n; i++) {
                    c_prev = a[i] - c_prev;
                }
                long c_n = c_prev;
                long x = (a[1] - c_n) / 2; // guaranteed integer
                
                // Compute b_i and their maximum
                long b_prev = x;
                long M = b_prev;
                for (int i = 2; i <= n; i++) {
                    long b_curr = a[i] - b_prev;
                    if (b_curr > M) M = b_curr;
                    b_prev = b_curr;
                }
                long R = Math.max(M, R_lower);
                R = Math.max(R, 1); // at least one round
                pw.println(R);
            } else { // even n
                // Compute statistics of c_i on the fly
                long c_prev = 0; // c1
                long A = c_prev;       // max over odd indices
                long minOdd = c_prev;  // min over odd indices
                long B = Long.MIN_VALUE; // max over even indices
                long minEven = Long.MAX_VALUE; // min over even indices
                
                for (int i = 2; i <= n; i++) {
                    c_prev = a[i] - c_prev; // now c_prev = c_i
                    if (i % 2 == 1) { // odd i
                        if (c_prev > A) A = c_prev;
                        if (c_prev < minOdd) minOdd = c_prev;
                    } else { // even i
                        if (c_prev > B) B = c_prev;
                        if (c_prev < minEven) minEven = c_prev;
                    }
                }
                long c_n = c_prev;
                // Consistency condition (given by problem guarantee)
                // a[1] must equal c_n; if not, no solution, but we trust input.
                
                long L = -minOdd; // lower bound for x
                long U = minEven; // upper bound for x
                
                // Find integer x in [L, U] minimizing max(A+x, B-x)
                double x0 = (B - A) / 2.0;
                long x_floor = (long) Math.floor(x0);
                long x_ceil = (long) Math.ceil(x0);
                
                // Candidate x values
                List<Long> candidates = new ArrayList<>();
                candidates.add(L);
                candidates.add(U);
                if (x_floor >= L && x_floor <= U) candidates.add(x_floor);
                if (x_ceil >= L && x_ceil <= U && x_ceil != x_floor) candidates.add(x_ceil);
                
                long bestM = Long.MAX_VALUE;
                for (long x : candidates) {
                    long Mx = Math.max(A + x, B - x);
                    if (Mx < bestM) bestM = Mx;
                }
                
                long R = Math.max(bestM, R_lower);
                R = Math.max(R, 1); // at least one round
                pw.println(R);
            }
        }
        pw.close();
    }
}