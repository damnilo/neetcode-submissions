class Solution {
    List<List<Integer>> ret = new ArrayList<>();

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        helper(candidates, target, new ArrayList<>(), 0, 0);
        return ret;
    }

    private void helper(int[] candidates, int target, List<Integer> subset, int curr, int i) {
        if (curr == target) {
            ret.add(new ArrayList<>(subset));
            return;
        }

        for (int j = i; j < candidates.length; j++) {
            if (j > i && candidates[j] == candidates[j - 1]) continue;

            if (curr + candidates[j] > target) break;

            subset.add(candidates[j]);
            helper(candidates, target, subset, curr + candidates[j], j+1);
            subset.remove(subset.size() - 1);
        }
    }
}
