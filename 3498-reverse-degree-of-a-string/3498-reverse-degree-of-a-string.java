class Solution {
    public int reverseDegree(String s) {
        int ans = 0;
        for(int i = 0; i<s.length(); i++){
            char c = s.charAt(i);
            int a = c - 'a' + 1;
            int b = 27 - a;
            // System.out.println(c + " " +a + " " + b);
            ans = ans + (i+1)*b;
        }

        return ans;
    }
}