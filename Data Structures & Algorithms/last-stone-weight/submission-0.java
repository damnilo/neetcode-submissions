class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(stones.length, (x, y) -> y - x);

        for (int s : stones) {
            pq.add(s);
        }

        while (pq.size() > 1) {
            int max1 = pq.poll();
            int max2 = pq.poll();

            if (max1 == max2) continue;

            pq.add(max1 - max2);
        }

        return (pq.size() == 0) ? 0 : pq.peek();
    }
}
