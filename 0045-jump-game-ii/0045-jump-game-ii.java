class Solution {
    public int jump(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];
        dp[n-1] = 0;

        for(int i = n-2; i>=0; i--){
            if((n-i-1)<=nums[i]) dp[i] = 1;
            else if(nums[i] == 0) dp[i] =  Integer.MAX_VALUE - 1001;
            else{
                int min = Integer.MAX_VALUE;
                for(int j = 1; j<=nums[i]; j++){
                    min = Math.min(min, dp[i+j] + 1); 
                }
                dp[i] = min;
            }
        }
        System.out.println(Arrays.toString(dp));
        return dp[0];

    }
}