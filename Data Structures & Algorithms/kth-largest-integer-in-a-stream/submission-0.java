class KthLargest {

    List<Integer> list;
    int index;

    public KthLargest(int k, int[] nums) {
        this.index = k;
        this.list = Arrays.stream(nums).boxed().collect(Collectors.toList());
    }
    
    public int add(int val) {
        list.add(val);
        list.sort((x, y) -> x - y);
        return list.get(list.size() - index);
    }
}
