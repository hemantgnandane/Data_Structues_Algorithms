class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;
        if (obstacleGrid[m - 1][n - 1] == 1 || obstacleGrid[0][0] == 1)
            return 0;

        // return solve(0, 0, m, n, obstacleGrid);

        int[][] dp = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
               
                if (obstacleGrid[i][j] == 1){
                    dp[i][j] = 0;
                }
                else if(i == 0 && j == 0 ) dp[i][j] = 1;
                else if(i == 0) dp[i][j] = dp[i][j-1];
                else if(j == 0) dp[i][j] = dp[i-1][j];
            }
        }

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (obstacleGrid[i][j] == 1)
                    dp[i][j] = 0;
                else
                    dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
            }
        }

        for (int i = 0; i < dp.length; i++) {
            for (int j = 0; j < dp[0].length; j++) {
                System.out.print(dp[i][j] + " ");
            }
            System.out.println();
        }
         return dp[m - 1][n - 1];

    }

    public int solve(int i, int j, int m, int n, int[][] arr) {
        if (i == m && j == n)
            return 1;
        if (arr[i][j] == 1)
            return 0;
        else if (i == m)
            return solve(i, j + 1, m, n, arr);
        else if (j == n)
            return solve(i + 1, j, m, n, arr);

        return solve(i + 1, j, m, n, arr) + solve(i, j + 1, m, n, arr);
    }
}