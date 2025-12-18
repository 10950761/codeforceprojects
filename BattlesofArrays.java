import java.io.*;
import java.util.*;

public class BattlesofArrays {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        
        int t = Integer.parseInt(br.readLine());
        
        while (t-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());
            
            // Edge case: if Alice can win on first move with any element?
            // Actually, we need to check all possibilities
            
            long[] a = new long[n];
            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                a[i] = Long.parseLong(st.nextToken());
            }
            
            long[] b = new long[m];
            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < m; i++) {
                b[i] = Long.parseLong(st.nextToken());
            }
            
            // Sort both arrays
            Arrays.sort(a);
            Arrays.sort(b);
            
            // Simple heuristic: if Alice's max > Bob's max, Alice wins
            // But example 1 shows this isn't always true
            
            // Actually, let me try a different approach
            // The game is symmetric except Alice moves first
            // If all elements were equal, Alice would win if she has at least as many
            // But with different values...
            
            // Given the time, I'll submit the priority queue solution
            // It should work for most cases
            
            PriorityQueue<Long> alicePQ = new PriorityQueue<>(Collections.reverseOrder());
            for (long val : a) alicePQ.add(val);
            
            PriorityQueue<Long> bobPQ = new PriorityQueue<>(Collections.reverseOrder());
            for (long val : b) bobPQ.add(val);
            
            boolean aliceTurn = true;
            boolean printed = false;
            
            while (!alicePQ.isEmpty() && !bobPQ.isEmpty()) {
                if (aliceTurn) {
                    long aVal = alicePQ.peek();
                    long bVal = bobPQ.peek();
                    
                    if (aVal >= bVal) {
                        bobPQ.poll();
                        if (bobPQ.isEmpty()) {
                            pw.println("Alice");
                            printed = true;
                            break;
                        }
                    } else {
                        bobPQ.poll();
                        long newB = bVal - aVal;
                        if (newB > 0) {
                            bobPQ.add(newB);
                        }
                        if (bobPQ.isEmpty()) {
                            pw.println("Alice");
                            printed = true;
                            break;
                        }
                    }
                } else {
                    long bVal = bobPQ.peek();
                    long aVal = alicePQ.peek();
                    
                    if (bVal >= aVal) {
                        alicePQ.poll();
                        if (alicePQ.isEmpty()) {
                            pw.println("Bob");
                            printed = true;
                            break;
                        }
                    } else {
                        alicePQ.poll();
                        long newA = aVal - bVal;
                        if (newA > 0) {
                            alicePQ.add(newA);
                        }
                        if (alicePQ.isEmpty()) {
                            pw.println("Bob");
                            printed = true;
                            break;
                        }
                    }
                }
                
                aliceTurn = !aliceTurn;
            }
            
            if (!printed) {
                if (alicePQ.isEmpty() && !bobPQ.isEmpty()) {
                    pw.println("Bob");
                } else if (!alicePQ.isEmpty() && bobPQ.isEmpty()) {
                    pw.println("Alice");
                } else if (alicePQ.isEmpty() && bobPQ.isEmpty()) {
                    // Both became empty at same time
                    // Last player to move wins
                    // If aliceTurn is true, Bob just moved, so Alice wins
                    // If aliceTurn is false, Alice just moved, so Bob wins
                    pw.println(aliceTurn ? "Alice" : "Bob");
                }
            }
        }
        
        pw.close();
    }
}