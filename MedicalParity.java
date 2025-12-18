import java.io.*;
import java.util.*;

public class MedicalParity {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        
        int t = Integer.parseInt(br.readLine());
        while (t-- > 0) {
            String x = br.readLine();
            String y = br.readLine();
            int n = x.length();
            
            int[][] dp = new int[n+1][2];
            for (int i = 0; i <= n; i++) {
                dp[i][0] = dp[i][1] = Integer.MAX_VALUE / 2;
            }
            dp[0][0] = 0;
            
            for (int i = 0; i < n; i++) {
                int a_given = x.charAt(i) - '0';
                int b_given = y.charAt(i) - '0';
                
                for (int p = 0; p < 2; p++) {
                    if (dp[i][p] >= Integer.MAX_VALUE / 2) continue;
                    
                    // Try all possibilities for a and b satisfying b = (p + a) mod 2
                    for (int a = 0; a < 2; a++) {
                        int b = (p + a) % 2;
                        
                        int cost_a = (a == a_given) ? 0 : 1;
                        int cost_b = (b == b_given) ? 0 : 1;
                        
                        int total = dp[i][p] + cost_a + cost_b;
                        if (total < dp[i+1][b]) {
                            dp[i+1][b] = total;
                        }
                    }
                }
            }
            
            int ans = Math.min(dp[n][0], dp[n][1]);
            pw.println(ans);
        }
        
        pw.close();
    }
}