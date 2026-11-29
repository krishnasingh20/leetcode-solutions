class Solution {
    static final int MOD = 1000000007;
    public int countValidStrings(int n, int k) {
        int[] arr = new int[n];
        int[] dp = new int[n];
        Arrays.fill(dp, -1);
        return count(n, arr, k, 0, dp);
    }
    public int count(int n, int[] arr, int k, int i, int[] dp) {
        if(i == n) {
            return 1;
        }

        if(dp[i] != -1) {
            return dp[i];
        }

        int ans = 0;
        for(int j = 0; j < 26; j++) {
            arr[i] = j;
            if(i-k < 0) {
                ans = (ans + count(n, arr, k, i+1, dp)) % MOD;
            }
            else {
                if(arr[i] != arr[i-k]) {
                    ans = (ans + count(n, arr, k, i+1, dp)) % MOD;
                }
            }
        }
        return dp[i] = ans;
    }
}