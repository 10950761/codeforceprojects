import java.io.*;
import java.util.*;

public class FragmentNim {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        
        int t = Integer.parseInt(br.readLine());
        
        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine());
            int[] a = new int[n];
            
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                a[i] = Integer.parseInt(st.nextToken());
            }
            
            Arrays.sort(a);
            
            // Special case: all piles are 1
            if (a[n-1] == 1) {
                if (n % 2 == 1) {
                    pw.println("Alice");
                } else {
                    pw.println("Bob");
                }
                continue;
            }
            
            // Count how many 1's
            int ones = 0;
            for (int i = 0; i < n && a[i] == 1; i++) {
                ones++;
            }
            
            if (ones == 0) {
                // No 1's - Alice wins
                pw.println("Alice");
            } else if (ones % 2 == 1) {
                // Odd number of 1's - Bob wins
                pw.println("Bob");
            } else {
                // Even number of 1's - Alice wins
                pw.println("Alice");
            }
        }
        
        pw.flush();
        pw.close();
    }
}