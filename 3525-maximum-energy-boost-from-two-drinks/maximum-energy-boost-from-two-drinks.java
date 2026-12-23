class Solution {
    public long maxEnergyBoost(int[] A, int[] B) {
        return bottomUp(A, B);
    }
    public long bottomUp(int[] A, int[] B) {
        int n = A.length;
        long[][] dp1 = new long[3][n+1];

        for(int i = n - 1; i > 0; i--) {
            for(int turn = 1; turn < 3; turn++) {
                long ans = 0;
                
                if(turn == 1) {
                    long a = A[i] + dp1[1][i+1];
                    long change = dp1[2][i+1];
                    ans = Math.max(a, change);
                }
                else {
                    long b = B[i] + dp1[2][i+1];
                    long change = dp1[1][i+1];
                    ans = Math.max(b, change);
                }

                dp1[turn][i] = ans;
            }
        }

        return Math.max(A[0]+dp1[1][1], B[0]+dp1[2][1]);
    }
}