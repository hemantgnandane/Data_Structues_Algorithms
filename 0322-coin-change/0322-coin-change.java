class Solution {
    public int coinChange(int[] coins, int amt) {
        if (amt == 0)
            return 0;
        int[] dp = new int[amt + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        System.out.println(Arrays.toString(dp));
        dp[0] = 0;
        for (int i = 1; i < amt + 1; i++) {
            
            for (int j = 0; j < coins.length; j++) {
                if (i - coins[j] >= 0 && dp[i - coins[j]] != Integer.MAX_VALUE)
                dp[i] = Math.min(dp[i], 1 + dp[i - coins[j]]);
            }
        }
        System.out.println(Arrays.toString(dp));
        if(dp[amt] == Integer.MAX_VALUE) return -1;
      return dp[amt];
    }
}