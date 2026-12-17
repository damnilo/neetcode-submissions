class Solution {
    public int search(int[] nums, int target) {
        int l = 0;
        int r = nums.length - 1;

        while (l <= r) {
            int i = l + (r - l) / 2;
            if (nums[i] == target) {
                return i;
            } else if (nums[i] < target) {
                l++;
            } else {
                r--;
            }
        }

        return -1;
    }
}
