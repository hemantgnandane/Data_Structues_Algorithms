class Solution {
    public int eraseOverlapIntervals(int[][] arr) {
        int count = 0;
        Arrays.sort(arr, (a, b) -> Integer.compare(a[1], b[1]));
        System.out.println(Arrays.deepToString(arr));
        for(int i = 1; i<arr.length; i++){
            if(arr[i][0] < arr[i-1][1]){
                count++;
                arr[i] = arr[i-1];
            }
        }

        return count;
    }
}