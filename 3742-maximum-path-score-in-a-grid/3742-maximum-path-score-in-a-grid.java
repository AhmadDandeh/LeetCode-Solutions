class Solution {
    public int maxPathScore(int[][] grid, int k) {
        int m = grid.length, n = grid[0].length;
        int[][][] dp = new int[m][n][k + 1];
        for (int[][] row : dp) {
            for (int[] costLayer : row) {
                Arrays.fill(costLayer, -1);
            }
        }

        dp[0][0][0] = 0;
        for(int i = 0; i<m; i++){
            for(int j = 0; j<n; j++){
                for(int c= 0; c<=k; c++){
                    if (dp[i][j][c] == -1) continue;
                    int ni = i + 1;
                    
                    if (ni < m) {
                        int nextCellVal = grid[ni][j];
                        int nextCost = c + getCost(nextCellVal);
                        int nextScore = dp[i][j][c] + getScore(nextCellVal);
                        if (nextCost <= k) {
                            dp[ni][j][nextCost] = Math.max(dp[ni][j][nextCost], nextScore);
                        }
                    }
                    int nj = j + 1;
                    if (nj < n) {
                        int nextCellVal = grid[i][nj];
                        int nextCost = c + getCost(nextCellVal);
                        int nextScore = dp[i][j][c] + getScore(nextCellVal);
                        if (nextCost <= k) {
                            dp[i][nj][nextCost] = Math.max(dp[i][nj][nextCost], nextScore);
                        }
                    }
                }
            }
        }

        int maxResult = -1;
        for (int c = 0; c <= k; c++) {
            maxResult = Math.max(maxResult, dp[m - 1][n - 1][c]);
        }

        return maxResult;
    }

    private int getCost(int val) {
        if (val == 0) return 0;
        return 1;
    }

    private int getScore(int val) {
        return val;
    }
}