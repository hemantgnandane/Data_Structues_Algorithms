class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> list = new ArrayList<>();
        List<Integer> arr = new ArrayList<>();
        backtrack(list, n, 1, k, arr);
        return list;
    }

    public void backtrack(List<List<Integer>> list, int n, int start, int k, List<Integer> arr){
        if(arr.size() == k){
        list.add(new ArrayList<>(arr)); return;}
    
        for(int i = start; i<=n; i++){
            arr.add(i);
            backtrack(list, n, i+1, k, arr);
            arr.remove(Integer.valueOf(i));
        }


    }
}