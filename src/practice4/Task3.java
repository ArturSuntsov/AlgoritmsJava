package practice4;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

public class Task3 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int W = Integer.parseInt(st.nextToken());

        int[] weight = new int[n];
        long[] value = new long[n];
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            weight[i] = Integer.parseInt(st.nextToken());
            value[i]  = Long.parseLong(st.nextToken());
        }

        long[][] dp = new long[n + 1][W + 1];
        for (int i = 1; i <= n; i++) {
            int wi = weight[i - 1];
            long vi = value[i - 1];
            for (int w = 0; w <= W; w++) {
                dp[i][w] = dp[i - 1][w];
                if (wi <= w) {
                    dp[i][w] = Math.max(dp[i][w], dp[i - 1][w - wi] + vi);
                }
            }
        }

        List<Integer> chosen = new ArrayList<>();
        int w = W;
        for (int i = n; i >= 1; i--) {
            if (dp[i][w] != dp[i - 1][w]) {
                chosen.add(i - 1);
                w -= weight[i - 1];
            }
        }
        Collections.reverse(chosen);

        StringBuilder sb = new StringBuilder();
        for (int k = 0; k < chosen.size(); k++) {
            if (k > 0) sb.append(' ');
            sb.append(chosen.get(k));
        }
        System.out.println(dp[n][W]);
        System.out.println(sb);
    }
}