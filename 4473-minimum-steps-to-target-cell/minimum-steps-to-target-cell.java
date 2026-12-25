class Solution {
    static int[] dx = {-1, 0, 1, 0};
    static int[] dy = {0, 1, 0, -1};
    public int minStepsToTarget(int[][] grid, int[] target) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] steps = new int[m][n];
        Queue<int[]> q = new LinkedList<>();
        for(int[] s: steps) {
            Arrays.fill(s, Integer.MAX_VALUE);
        }

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                for(int k = 0; k < 4; k++) {
                    if((grid[i][j] & (1 << k)) != 0) {
                        int newI = i+dx[k];
                        int newJ = j+dy[k];
                        if(newI < 0  || newI == m || newJ < 0 || newJ == n) {
                            steps[i][j] = 1;
                            q.add(new int[]{i, j});
                        }
                    }
                }
            }
        }

        if(steps[target[0]][target[1]] != Integer.MAX_VALUE) {
            return 1;
        }

        while(!q.isEmpty()) {
            int[] rv = q.poll();
            for(int k = 0; k < 4; k++) {
                if((grid[rv[0]][rv[1]] & (1 << k)) == 0) {
                    continue;
                }
                int newX = rv[0] + dx[k];
                int newY = rv[1] + dy[k];
                int currStep = steps[rv[0]][rv[1]] + 1;
                if(newX < 0 || newX == m | newY < 0 | newY == n || steps[newX][newY] <= currStep) {
                    continue;
                }
                steps[newX][newY] = currStep;
                q.add(new int[]{newX, newY});
            }
        }

        return steps[target[0]][target[1]] != Integer.MAX_VALUE ? steps[target[0]][target[1]] : -1;
    }
}