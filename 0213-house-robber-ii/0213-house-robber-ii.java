class Solution {
    public int rob(int[] arr) {
        
        int n = arr.length; 
        if(n==1) return arr[0];
        return Math.max(solve(Arrays.copyOfRange(arr, 0, n-1)), solve(Arrays.copyOfRange(arr, 1, n)));
    }


    public int solve(int[] nums) {
        int n = nums.length;

        if(n==1) return nums[n-1];
      
        nums[1] = Math.max(nums[0], nums[1]);
        int a = nums[0];
        int b = nums[1];
        for (int i = 2; i < n; i++) {
            a = nums[i-2];
            b = nums[i-1];
            nums[i] = Math.max(a + nums[i], b);
        }
        return nums[n-1];
    }
}