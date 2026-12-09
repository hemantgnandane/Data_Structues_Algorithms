class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();
        List<Integer> arr = new ArrayList<>();
        backtrack(nums, list, 0, arr);
        return list;
    }

    public void backtrack(int[] nums, List<List<Integer>> list, int start, List<Integer> arr){
        List<Integer> copy = new ArrayList<>(arr);
        list.add(copy);
        for(int i = start; i<nums.length; i++){
            arr.add(nums[i]);
            backtrack(nums, list, i+1, arr);
            arr.remove(Integer.valueOf(nums[i]));
        }
        return;
    }
}