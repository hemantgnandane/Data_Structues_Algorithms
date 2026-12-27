class Solution {
    public int candy(int[] arr) {
        int n = arr.length;
        int[] aL = new int[n];
        int[] aR = new int[n];
        Arrays.fill(aL, 1);
        Arrays.fill(aR, 1);
        
        for(int i = 1; i<n; i++)
            if(arr[i-1] < arr[i]) aL[i] = aL[i-1] + 1;

        for(int i = n-2; i>=0; i--){
            if(arr[i] > arr[i+1]) aR[i] = aR[i+1] + 1;
        }

        int sum = 0;
        for(int i = 0; i<n; i++)
            sum = sum + Math.max(aL[i], aR[i]);

        return sum;
    }
}