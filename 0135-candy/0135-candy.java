class Solution {
    public int candy(int[] arr) {
        int n = arr.length;
        int ans = n;
        int i = 1;

        while(i < n){
            if(arr[i-1] == arr[i]){
                i++;
                continue;
            }

            int up = 0;
            while(i < n && arr[i-1] < arr[i]){
                up = up + 1;
                ans = ans + up;
                i++;
            }

            int down = 0;
            while(i<n && arr[i-1] > arr[i]){
                down++;
                ans = ans + down;
                i++;
            }

            ans = ans - Math.min(up, down);
        }

        return ans;
    }
}