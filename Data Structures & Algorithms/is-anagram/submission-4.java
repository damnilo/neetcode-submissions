class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;

        int[] resS = new int[26];
        int[] resT = new int[26];
        for (int i = 0; i < s.length(); i++) {
            resS[(int) s.charAt(i) - 'a'] = (resS[(int) s.charAt(i) - 'a'] == 0) ? 1 : resS[(int) s.charAt(i) - 'a'] + 1;
            resT[(int) t.charAt(i) - 'a'] = (resT[(int) t.charAt(i) - 'a'] == 0) ? 1 : resT[(int) t.charAt(i) - 'a'] + 1;
        }

        for (int i = 0; i < resS.length; i++) {
            if (resS[i] != resT[i]) return false;
        }

        return true;
    }
}
