class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();
        List<Integer> arr = new ArrayList<>();
        solve(list, nums, 0, arr);
        return list;
    }

    public void solve(List<List<Integer>> list, int[] nums, int n, List<Integer> arr){

        if(arr.size() == nums.length) list.add(new ArrayList<>(arr));
        for(int i = 0; i<nums.length; i++){
            if(!arr.contains(nums[i])){
            arr.add(nums[i]);
            solve(list, nums, i+1, arr );
            arr.remove(Integer.valueOf(nums[i]));}
        }
    }
}