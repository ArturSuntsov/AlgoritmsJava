package practice4;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Task1 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int rows = Integer.parseInt(st.nextToken());
        int cols = Integer.parseInt(st.nextToken());

        long[] dp = new long[cols];
        for (int i = 0; i < rows; i++) {
            String line = br.readLine().trim();
            for (int j = 0; j < cols; j++) {
                if (line.charAt(j) == '#') {
                    dp[j] = 0;
                } else if (i == 0 && j == 0) {
                    dp[j] = 1;
                } else {
                    long fromUp   = (i > 0) ? dp[j]     : 0;
                    long fromLeft = (j > 0) ? dp[j - 1] : 0;
                    dp[j] = fromUp + fromLeft;
                }
            }
        }
        System.out.println(dp[cols - 1]);
    }
}