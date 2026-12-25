class Solution {
    public int twoCitySchedCost(int[][] cost) {
        int n = cost.length;
        int[][] ans = new int[n][2];
        for(int i = 0; i<n; i++){
            ans[i][0] = i;
            ans[i][1] = cost[i][1] - cost[i][0];
        }
        int k = n/2;
        Arrays.sort(ans, (a, b)->Integer.compare(b[1], a[1]));
        System.out.println(Arrays.deepToString(ans));
        int sum = 0;
        for(int i = 0;i<k; i++){
            int j = ans[i][0];
            sum = sum + cost[j][0];
        }

        for(int i = k; i<n; i++){
            int j = ans[i][0];
            sum = sum  + cost[j][1];
        }

        return sum;

    }
}