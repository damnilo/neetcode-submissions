class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
    
        for (int i = 0; i < matrix.length; i++) {
            int l = 0;
            int r = matrix[i].length - 1;

            if (matrix[i][l] <= target && matrix[i][r] >= target) {
                while (l <= r) {
                    int m = l + (r - l) / 2;
                    if (matrix[i][m] == target) return true;
                    else if (matrix[i][m] < target) l++;
                    else r--;
                }
            }
        }

        return false;
    }
}
