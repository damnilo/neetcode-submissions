class Solution {
    List<List<Integer>> ret = new ArrayList<>();

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        helper(nums, new ArrayList<>(), 0);

        return ret;    
    }

    private void helper(int[] nums, List<Integer> subset, int curr) {
        if (curr == nums.length) {
            ret.add(new ArrayList<>(subset));
            return;
        }

        subset.add(nums[curr]);
        helper(nums, subset, curr+1);
        subset.remove(subset.size() - 1);

        while (curr+1 < nums.length && nums[curr] == nums[curr+1]) curr++;

        helper(nums, subset, curr+1);
    }
}
