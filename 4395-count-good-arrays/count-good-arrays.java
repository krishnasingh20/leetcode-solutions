class Solution {
    static final int MOD = 1000000007;
    int[][] dp;
    public int countGoodArrays(int[] nums) {
        int max = 0;
        for(int num: nums) {
            max = Math.max(max, num);
        }
        dp = new int[nums.length][max+1];
        for(int[] d: dp) {
            Arrays.fill(d, -1);
        }
        return count(nums, 0, 0);
    }
    private int count(int[] nums, int i, int prev) {
        if(i == nums.length) {
            return 1;
        }

        if(dp[i][prev] != -1) {
            return dp[i][prev];
        }

        int ans = 0;
        if(i == 0) {
            for(int j = 1; j <= nums[i]; j++) {
                ans = (ans + count(nums, i+1, j)) % MOD;
            }
        }
        else {
            int start = Math.max(1, prev-1);
            int end = prev+1;
            for(int j = start; j <= end; j++) {
                if(nums[i] >= j) {
                    ans = (ans + count(nums, i+1, j)) % MOD;
                }
            }
        }

        return dp[i][prev] = ans;
    }
}