class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int[] pre = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            pre[v] |= (1 << u);
        }

        int total = 1 << n;

        int[] dp = new int[total];

        Arrays.fill(dp, Integer.MIN_VALUE);

        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == Integer.MIN_VALUE) {
                continue;
            }

            int pos = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    continue;
                }

                if ((pre[i] & mask) != pre[i]) {
                    continue;
                }

                int newMask = mask | (1 << i);

                int newProfit = dp[mask] + score[i] * pos;

                dp[newMask] = Math.max(dp[newMask], newProfit);
            }
        }

        return dp[total - 1];
    }
}
