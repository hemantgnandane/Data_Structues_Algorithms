class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
     List<List<Integer>> list = new ArrayList<>();
        List<Integer> arr = new ArrayList<>();
        solve(list, nums, 0, arr, 0, target);
        return list;
    }

    public void solve(List<List<Integer>> list, int[] nums, int n, List<Integer> arr, int sum, int target ){

        arr.sort(null);
        if(sum == target && !list.contains(arr)) list.add(new ArrayList<>(arr));
        if(sum >target) return;
        for(int i = 0; i<nums.length; i++){
            
            arr.add(nums[i]);
            solve(list, nums, i+1, arr, sum + nums[i], target);
            arr.remove(Integer.valueOf(nums[i]));
            
        }
    }
}