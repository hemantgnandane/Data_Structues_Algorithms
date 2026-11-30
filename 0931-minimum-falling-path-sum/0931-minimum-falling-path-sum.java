class Solution {
    public int minFallingPathSum(int[][] arr) {
        int n = arr.length;

        int[][] dp = new int[n][n];

        for (int i = 0; i < n; i++) {
            dp[0][i] = arr[0][i];
        }

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int num = Integer.MAX_VALUE;
                if (j == 0) {
                    num = Math.min(dp[i - 1][j], dp[i - 1][j + 1]);
                } else if (j == n - 1) {
                    num = Math.min(dp[i - 1][j], dp[i - 1][j - 1]);
                } else {
                    num = Math.min(Math.min(dp[i - 1][j - 1], dp[i - 1][j + 1]), dp[i - 1][j]);
                }
                dp[i][j] = num + arr[i][j];
            }
        }
        int ans = Integer.MAX_VALUE;

        System.out.println(Arrays.deepToString(dp));

        for (int i = 0; i < n; i++) {
            ans = Math.min(ans, dp[n - 1][i]);
        }

        return ans;
    }

}