class Solution {
    public int minInsertions(String s) {
        StringBuilder t = new StringBuilder(s);
        String r = t.reverse().toString();
        int n = r.length();
        return n - LCS(s, r, n);
    }

    public int LCS(String t, String s, int n){
        int[][] dp = new int[n+1][n+1];
        for(int i = 0;i<=n;i++)dp[i][0] = 0;
        for(int j = 0; j<=n; j++) dp[0][j] = 0;


        for(int i =1; i<=n;i++){
            for(int j =1; j<=n ;j++){
                if(t.charAt(i-1)==s.charAt(j-1)) dp[i][j] = 1 + dp[i-1][j-1];
                else dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);
            }
        }

        return dp[n][n];
     }
}