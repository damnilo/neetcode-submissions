class PrefixTree {

    HashMap<String, String> map;

    public PrefixTree() {
        this.map = new HashMap<>();
    }

    public void insert(String word) {
        map.put(word, word);
    }

    public boolean search(String word) {
        return map.containsKey(word);
    }

    public boolean startsWith(String prefix) {
        for (String s : map.keySet()) {
            if (s.startsWith(prefix)) return true;
        }

        return false;
    }
}
