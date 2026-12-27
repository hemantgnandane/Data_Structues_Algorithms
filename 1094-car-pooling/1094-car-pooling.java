class Solution {
    public boolean carPooling(int[][] trip, int capacity) {
        Arrays.sort(trip, (a, b) ->Integer.compare(a[1], b[1]));
        int n = trip.length;
        int cap = 0;
        System.out.println(Arrays.deepToString(trip));


        int m = 1001;
        cap = cap + trip[0][0];
        int[] arr = new int[m+1];

        for(int i = 0; i<n; i++){
            arr[trip[i][1]] = arr[trip[i][1]] + trip[i][0];
            arr[trip[i][2]] = arr[trip[i][2]] - trip[i][0];
        }
        cap = 0;
        System.out.println(Arrays.toString(arr));
        for(int i = 0; i< m; i++){
            cap = cap + arr[i];
            System.out.println(cap);
            if(cap < 0 || cap > capacity) return false;
        }

        
        if(cap < 0 || cap > capacity) return false;
        return true;

       




















        // for(int i = 1; i<n; i++){
        //    if(trips[i-1][2] <= trips[i][1]) cap = 0;
        //     cap = cap + trips[i][0];

        //     System.out.println(cap + " " + i);

        //     //if(trips[i-1][1] < trips[i][1]) cap = cap - trips[i-1][0];
        //    if(cap > capacity) return false;
        // }
        // if(cap > capacity) return false;
        // return true;
    }
}