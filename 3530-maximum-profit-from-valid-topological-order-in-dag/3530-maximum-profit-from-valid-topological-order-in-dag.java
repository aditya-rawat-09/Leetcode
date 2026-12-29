
class Solution {
    long[] dp;
    int[] need;
    int[] score;
    int n;
    int full;

    public int maxProfit(int n, int[][] edges, int[] score) {
        this.n = n;
        this.score = score;

        need = new int[n];

        // Store prerequisites of every node
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            need[v] |= (1 << u);
        }

        full = (1 << n) - 1;

        dp = new long[1 << n];
        Arrays.fill(dp, -1);

        return (int) dfs(0);
    }

    long dfs(int mask) {

        // All nodes processed
        if (mask == full) {
            return 0;
        }

        // Already calculated
        if (dp[mask] != -1) {
            return dp[mask];
        }

        long ans = 0;

        // Position of the next node
        int pos = Integer.bitCount(mask) + 1;

        for (int i = 0; i < n; i++) {

            // Already processed
            if ((mask & (1 << i)) != 0) {
                continue;
            }

            // Prerequisites not completed
            if ((mask & need[i]) != need[i]) {
                continue;
            }

            // Process this node
            int newMask = mask | (1 << i);

            long profit = (long) score[i] * pos
                        + dfs(newMask);

            ans = Math.max(ans, profit);
        }

        return dp[mask] = ans;
    }
}
