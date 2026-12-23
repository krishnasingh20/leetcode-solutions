class Solution {
    int[][] events;
    int[][] trans;
    int[] decay;
    int n;
    long[][][] dp;
    public long maxScore(int[][] events, int[][] transitionCost, int[] decay) {
        this.n = events.length;
        this.events = events;
        this.trans = transitionCost;
        this.decay = decay;
        dp = new long[3][n][n];

        for(long[][] d: dp) {
            for(long[] d1: d) {
                Arrays.fill(d1, -1);
            }
        }

        return score(0, 0, 0);
    }
    private long score(int i, int prev, int k) {
        if(i == n) {
            return 0;
        }

        if(dp[prev][i][k] != -1) {
            return dp[prev][i][k];
        }

        long ans = Long.MIN_VALUE;

        for(int cur = 0; cur < 3; cur++) {
            int newK = cur == prev ? k + 1 : 1;
            long cost = events[i][cur] + score(i+1, cur, newK);
            if(i != 0) {
                if(cur == prev) {
                    cost -= (decay[cur] * k);
                }
                else {
                    cost -= trans[prev][cur];
                }
            }
            ans = Math.max(ans, cost);
        }

        return dp[prev][i][k] = ans;
    }
}