class Solution {
    public int[] productExceptSelf(int[] nums) {
        if (nums.length == 1) return (nums[0] == 0) ? new int[]{0} : new int[]{1}; 
        int[] output = new int[nums.length];
        int total = 1;
        int totalNoZero = 1;
        int zeroCnt = 0;
        
        for (int i : nums) {
            total *= i;
            if (i == 0) {
                zeroCnt++;
                if (zeroCnt == 2) break;
                continue;
            }
            totalNoZero *= i;
        }
        
        if (zeroCnt > 1) return output;
        
        for (int i = 0; i < output.length; i++) {
            if (nums[i] == 0) output[i] = totalNoZero;
            else output[i] = total / nums[i];
        }

        return output;
    }
}  
