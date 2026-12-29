class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if(n==1) return nums[n-1];

        int[] dp = new int[n];

        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);

        for (int i = 2; i < n; i++) {
            System.out.println(Arrays.toString(dp));
            dp[i] = Math.max(dp[i - 2] + nums[i], dp[i - 1]);
        }

        // dp[n] = Math.max(dp[n - 2] + nums[n - 1], dp[n - 1]);
        System.out.println(Arrays.toString(dp));
        return dp[n-1];
    }
}