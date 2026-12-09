class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();
        List<Integer> arr = new ArrayList<>();
        solve(list, nums, 0, arr);
        return list;
    }
    public void solve(List<List<Integer>> list, int[] nums, int start, List<Integer> arr){
        arr.sort(null);
        if(!list.contains(arr)) list.add(new ArrayList<>(arr));

        for(int i = start; i< nums.length; i++){
            arr.add(nums[i]);
            solve(list, nums, i+1, arr);
            arr.remove(Integer.valueOf(nums[i]));
        }
    }
}