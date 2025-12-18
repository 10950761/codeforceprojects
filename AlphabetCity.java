//Code force project AlphabetCity 
import java.io.*;
import java.util.*;

public class AlphabetCity {
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        int n = fs.nextInt();
        long m = fs.nextLong();

        String[] s = new String[n];
        for (int i = 0; i < n; i++) s[i] = fs.next();

        long[][] freq = new long[n][26];
        long[] total = new long[26];

        for (int i = 0; i < n; i++) {
            for (char ch : s[i].toCharArray()) {
                int c = ch - 'A';
                freq[i][c]++;
                total[c]++;
            }
        }

        StringBuilder out = new StringBuilder();

        for (int l = 0; l < n; l++) {
            long ans = Long.MAX_VALUE;

            for (int c = 0; c < 26; c++) {
                long available = m * (total[c] - freq[l][c]);
                long perK = total[c] - freq[l][c];
                long needL = freq[l][c];

                if (needL > available) {
                    ans = -1;
                    break;
                }

                if (perK > 0) {
                    long k = (available - needL) / perK;
                    if (k < ans) ans = k;
                }
            }

            if (ans < 0) out.append("-1 ");
            else out.append(ans).append(" ");
        }

        System.out.print(out.toString().trim());
    }

    static class FastScanner {
        private final byte[] buffer = new byte[1 << 16];
        private int ptr = 0, len = 0;
        private final InputStream in;

        FastScanner(InputStream in) {
            this.in = in;
        }

        private int read() throws IOException {
            if (ptr >= len) {
                len = in.read(buffer);
                ptr = 0;
                if (len <= 0) return -1;
            }
            return buffer[ptr++];
        }

        String next() throws IOException {
            StringBuilder sb = new StringBuilder();
            int c;
            while ((c = read()) <= ' ' && c != -1) ;
            while (c > ' ') {
                sb.append((char) c);
                c = read();
            }
            return sb.toString();
        }

        int nextInt() throws IOException {
            int c, sgn = 1, res = 0;
            while ((c = read()) <= ' ' && c != -1) ;
            if (c == '-') {
                sgn = -1;
                c = read();
            }
            while (c > ' ') {
                res = res * 10 + (c - '0');
                c = read();
            }
            return res * sgn;
        }

        long nextLong() throws IOException {
            int c, sgn = 1;
            long res = 0;
            while ((c = read()) <= ' ' && c != -1) ;
            if (c == '-') {
                sgn = -1;
                c = read();
            }
            while (c > ' ') {
                res = res * 10 + (c - '0');
                c = read();
            }
            return res * sgn;
        }
    }
}