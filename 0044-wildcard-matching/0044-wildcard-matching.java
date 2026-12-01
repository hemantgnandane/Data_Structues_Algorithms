class Solution {
    public boolean isMatch(String s, String t) {
        int n = s.length(); 
        int m = t.length();
        Boolean[][] dp = new Boolean[n+1][m+1];

        return solve(s, n-1, t, m-1, dp);
        
    }

    public boolean solve(String s, int n, String t, int m, Boolean[][] dp){
        // if(n==0 && m==0) return true;
        if(n<0 && m<0) return dp[n+1][m+1] = true;
        if(n>=0 && m<0) return dp[n+1][m+1] = false;
        if(n<0 && m>=0) {
            boolean ans = true;
            for(int i =0; i<=m; i++){
                if(t.charAt(i) != '*') ans = false;
            }
            return dp[n+1][m+1] = ans;
        }

        if(dp[n+1][m+1] != null) return dp[n+1][m+1];

        else if(s.charAt(n) == t.charAt(m) || t.charAt(m) == '?') 
            return dp[n+1][m+1] = solve(s, n-1, t, m-1, dp);
        else if(t.charAt(m) == '*'){
            return dp[n+1][m+1] = (solve(s, n-1, t, m, dp) || solve(s, n, t, m-1, dp));
        }
        else return dp[n+1][m+1] = false;

    }
}