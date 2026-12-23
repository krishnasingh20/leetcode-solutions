class Solution {
    long[][] dp;
    public long maxEnergyBoost(int[] A, int[] B) {
        dp = new long[3][A.length];
        for(long[] d: dp) {
            Arrays.fill(d, -1);
        }
        return energy(A, B, 0, 0);
    }
    public long energy(int[] A, int[] B, int i, int turn) {
        if(i >= A.length) {
            return 0;
        }

        if(dp[turn][i] != -1) {
            return dp[turn][i];
        }

        long ans = 0;

        if(turn == 0) {
            long a = A[i] + energy(A, B, i+1, 1);
            long b = B[i] + energy(A, B, i+1, 2);
            ans = Math.max(a, b);
        }
        else if(turn == 1) {
            long a = A[i] + energy(A, B, i+1, 1);
            long change = energy(A, B, i+1, 2);
            ans = Math.max(a, change);
        }
        else {
            long b = B[i] + energy(A, B, i+1, 2);
            long change = energy(A, B, i+1, 1);
            ans = Math.max(b, change);
        }

        return dp[turn][i] = ans;
    }
}