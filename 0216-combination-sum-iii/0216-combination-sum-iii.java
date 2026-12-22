class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> list = new ArrayList<>();
        List<Integer> arr = new ArrayList<>();

        // solve(k, n, 1, 0, list, arr);
        recc(k, n, 0, 1, list, arr);
        return list;

    }


    public void recc(int k, int n, int sum, int j, List<List<Integer>> list, List<Integer> arr ){
        if(sum > n || j>10 || arr.size() > k) return;
        if(sum == n && arr.size() == k && !list.contains(arr)) list.add(new ArrayList<>(arr));

        arr.add(j);
        recc(k, n, sum+j, j+1, list, arr);
        arr.remove(Integer.valueOf(j));
        recc(k, n, sum, j+1, list, arr); 
        


    }

    public void solve(int k, int n, int j, int sum, List<List<Integer>> list, List<Integer> arr){
        if(sum>n || arr.size() > k || j > 10) return;
        arr.sort(null);
        if(arr.size() == k && sum == n && !list.contains(arr)) list.add(new ArrayList<>(arr));

        for(int i = j; i<=9; i++){
            arr.add(i);
            solve(k, n, i+1, sum + i, list, arr);
            arr.remove(Integer.valueOf(i));
        }
    }
}