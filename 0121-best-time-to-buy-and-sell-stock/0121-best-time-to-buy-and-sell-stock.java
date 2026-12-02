class Solution {
    public int maxProfit(int[] prices) {
        int[] ans = new int[prices.length];
        int max = 0;
        int max1 = 0;
        for(int i = prices.length-1; i>= 0; i--){
            max = Math.max(max, prices[i] );
            ans[i] =max - prices[i];
            max1 = Math.max(max1, ans[i]);
        }

        System.out.println(Arrays.toString(ans));



        return max1;
    }
}