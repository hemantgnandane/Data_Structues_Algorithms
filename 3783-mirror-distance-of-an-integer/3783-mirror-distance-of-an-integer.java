class Solution {
    public int mirrorDistance(int num) {
      
int rev = Integer.parseInt(
    new StringBuilder(String.valueOf(num)).reverse().toString()
);

    return Math.abs(rev - num);
    }
}