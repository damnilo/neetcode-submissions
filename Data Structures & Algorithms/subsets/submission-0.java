class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ret = new ArrayList<>();
        List<Integer> subset = new ArrayList<>();
        helper(nums, 0, subset, ret);

        return ret;   
    }

    private void helper(int[] nums, int i, List<Integer> subset, List<List<Integer>> ret) {
        if (i >= nums.length) {
            ret.add(new ArrayList<>(subset));
            return;
        }

        subset.add(nums[i]);
        helper(nums, i+1, subset, ret);
        subset.remove(subset.size() - 1);
        helper(nums, i+1, subset, ret);
    }
}
