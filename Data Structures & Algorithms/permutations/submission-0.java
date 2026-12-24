class Solution {
    List<List<Integer>> ret = new ArrayList<>();

    public List<List<Integer>> permute(int[] nums) {
        helper(nums, 0);
        return ret;    
    }

    private void helper(int[] nums, int curr) {
        if (curr == nums.length) {
            List<Integer> perm = new ArrayList<>();
            for (int num : nums) perm.add(num);
            ret.add(perm);
            return;
        }

        for (int i = curr; i < nums.length; i++) {
            swap(nums, curr, i);
            helper(nums, curr + 1);
            swap(nums, curr, i);
        }
    }

    private void swap(int[] nums, int i, int j) {
        int tmp = nums[i];
        nums[i] = nums[j];
        nums[j] = tmp;
    }
}
