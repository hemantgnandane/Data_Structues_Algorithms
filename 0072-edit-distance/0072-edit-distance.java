class Solution {
    public int minDistance(String s, String t) {
        int i = s.length();
        int j = t.length();

        int[][] dp = new int[i][j];

        for(int k = 0; k<dp.length; k++){
            for(int l = 0; l<dp[0].length; l++){
                dp[k][l] = -1;
            }
        }

        return helper(s, t, i-1, j-1, dp);
    }
    public int helper(String s, String t, int i, int j, int[][] dp){

        if(i<0) return j + 1;
        if(j<0) return i + 1;
        if(dp[i][j] != -1) return dp[i][j];
        if(s.charAt(i) == t.charAt(j)) return dp[i][j] = helper(s, t, i-1, j-1, dp);
        int a = helper(s, t, i-1, j, dp); // delete
        int b = helper(s, t, i, j-1, dp); //insery
        int c = helper(s, t, i-1, j-1, dp); //replace 
        return dp[i][j] = 1 + Math.min(c, Math.min(a, b));
    }
}