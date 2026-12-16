class Solution {

    public String encode(List<String> strs) {
        String ret = "";
        for (String s : strs) {
            ret = ret + Integer.toString(s.length()) + "#" + s;
        }

        return ret;
    }

    public List<String> decode(String str) {
        List<String> list = new ArrayList<>();
        int i = 0;

        while (i < str.length()) {
            int j = i;
            while (str.charAt(j) != '#') {
                j += 1;
            }

            String parse = "";
            for (int k = i; k < j; k++) {
                parse = parse + str.charAt(k);
            }
            int length = Integer.parseInt(parse);
            
            String s = "";
            for (int k = j + 1; k < j + 1 + length; k++) {
                s = s + str.charAt(k);
            }

            list.add(s);
            i = j + 1 + length;
        }

        return list;
    }
}
