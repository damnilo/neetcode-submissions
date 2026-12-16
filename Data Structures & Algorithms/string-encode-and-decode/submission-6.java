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

        for (int i = 0; i < str.length(); i++) {
           if (str.charAt(i) >= '0' && str.charAt(i) <= '9') {
                String parse = "";
                char c = str.charAt(i);
                while (c != '#' && c >= '0' && c <= '9') {
                    parse = parse + c;
                    i++;
                    c = str.charAt(i);
                }

                int cnt = Integer.parseInt(parse);
                int tmp = 0;
                String s = "";
                while (tmp != cnt) {
                    s = s + str.charAt(i + tmp + 1);
                    tmp++;
                }

                list.add(s);
                i += cnt;
            }
        }

        return list;
    }
}
