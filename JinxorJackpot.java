import java.io.*;
import java.util.*;

public class JinxorJackpot {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        
        // Read input
        String[] parts = br.readLine().split(" ");
        int n = Integer.parseInt(parts[0]);
        int k = Integer.parseInt(parts[1]);
        
        int[] p = new int[n];
        parts = br.readLine().split(" ");
        for (int i = 0; i < n; i++) {
            p[i] = Integer.parseInt(parts[i]);
        }
        
        // Count frequencies of each p value
        long[] cnt = new long[101];
        for (int i = 0; i < n; i++) {
            cnt[p[i]]++;
        }
        
        // Precompute powers
        double[][] powV = new double[101][k+2];
        double[][] powB = new double[101][k+1];
        
        for (int v = 0; v <= 100; v++) {
            powV[v][0] = 1.0;
            for (int w = 1; w <= k+1; w++) {
                powV[v][w] = powV[v][w-1] * v;
            }
            
            int b = 100 - v;
            powB[v][0] = 1.0;
            for (int l = 1; l <= k; l++) {
                powB[v][l] = powB[v][l-1] * b;
            }
        }
        
        // Compute S and T arrays
        double[][] S = new double[k+1][k+1];
        double[][] T = new double[k+1][k+1];
        
        for (int v = 0; v <= 100; v++) {
            if (cnt[v] == 0) continue;
            double mult = cnt[v];
            
            for (int w = 0; w <= k; w++) {
                for (int l = 0; w + l <= k; l++) {
                    double vPow = powV[v][w];
                    double bPow = powB[v][l];
                    S[w][l] += mult * vPow * bPow;
                    
                    double vPowNext = powV[v][w+1];
                    T[w][l] += mult * vPowNext * bPow;
                }
            }
        }
        
        // DP array
        double[][] dp = new double[k+2][k+2];
        for (int i = 0; i <= k+1; i++) {
            Arrays.fill(dp[i], 1.0);
        }
        
        // Fill DP in reverse order
        for (int total = k-1; total >= 0; total--) {
            for (int w = 0; w <= total; w++) {
                int l = total - w;
                if (S[w][l] > 0) {
                    double P = T[w][l] / (100.0 * S[w][l]);
                    double A0 = P * dp[w+1][l] + (1-P) * dp[w][l+1];
                    double A1 = 2 * P * dp[w+1][l];
                    dp[w][l] = Math.max(A0, A1);
                }
            }
        }
        
        double profit = 1000.0 * (dp[0][0] - 1.0);
        pw.printf("%.10f\n", profit);
        pw.close();
    }
}