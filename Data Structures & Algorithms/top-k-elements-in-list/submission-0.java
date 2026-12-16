class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i : nums) {
            map.put(i, map.getOrDefault(i, 0) + 1);
        }

        int[] ret = new int[k];
        for (int i = 0; i < k; i++) {
            ret[i] = map.entrySet().stream().max(Map.Entry.comparingByValue()).map(Map.Entry::getKey).orElse(null);
            map.remove(ret[i], Collections.max(map.values()));
        }

        return ret;
    }
}
