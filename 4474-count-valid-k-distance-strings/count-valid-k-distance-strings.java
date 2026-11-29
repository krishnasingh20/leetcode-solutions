class Solution {
    static final int MOD = 1000000007;
    int[] arr;
    int[] dp;
    public int countValidStrings(int n, int k) {
        arr = new int[k];
        dp = new int[n];
        Arrays.fill(arr, -1);
        Arrays.fill(dp, -1);

        return count(n, k, 0);
    }

    private int count(int n, int k, int i) {
        if(i == n) {
            return 1;
        }
        if(dp[i] != -1) {
            return dp[i];
        }

        int ans = 0;
        int idx = i%k;
        int curr = arr[idx];
        for(int j = 0; j < 26; j++) {
            if(curr != j) {
                arr[idx] = j;
                ans = (ans + count(n, k, i+1)) % MOD;
            }
        }
        arr[idx] = curr;
        return dp[i] = ans;
    }
}