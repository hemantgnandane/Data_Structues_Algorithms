class Solution {

    public int coinChange(int[] coins, int amt) {
        int n = coins.length;
        int[] dp = new int[amt + 1];
        // Arrays.fill(dp, -1);
        return solve(coins, amt, dp);
    }

    public int solve(int[] coins, int amt, int[] dp) {
    

        if (amt == 0)
            return 0;
        if (amt < 0)
            return -1;
        int min = Integer.MAX_VALUE;

    if(dp[amt] != 0) return dp[amt];

        for (int i = 0; i < coins.length; i++) {
            int a = solve(coins, amt - coins[i], dp);
            if (a != -1)
                min = Math.min(min, 1 + a);
            // else min = Integer.MAX_VALUE;
        }

        // System.out.println(min);

        if (min == Integer.MAX_VALUE) {
    return dp[amt] = -1;
} else {
    return dp[amt] = min;
}
    }
}