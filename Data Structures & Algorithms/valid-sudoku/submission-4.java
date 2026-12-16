class Solution {
    public boolean isValidSudoku(char[][] board) {
        String[] rows = new String[]{"", "", "", "", "", "", "", "", ""};
        String[] cols = new String[]{"", "", "", "", "", "", "", "", ""};
        String[] boxes = new String[]{"", "", "", "", "", "", "", "", ""};

        for (int i = 0; i < board.length; i++) {
            rows[i] = String.valueOf(board[i]);

            for (int j = 0; j < board.length; j++) {
                cols[j] = cols[j] + rows[i].charAt(j);
                boxes[j] = boxes[j] + rows[i].substring((j / 3) * 3, (j / 3) * 3 + 3);
            }
        }

        for (int i = 0; i < board.length; i++) {
            boxes[i] = boxes[i].substring((i % 3) * 9, (i % 3) * 9 + 9);
        }

        boolean correct = true;
        for (int i = 0; i < board.length; i++) {
            correct = correct && isValid(boxes[i]) && isValid(rows[i]) && isValid(cols[i]);

            if (!correct) return false;
        }
        
        return correct;
    }

    public boolean isValid(String s) {
        Map<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '.') continue;
            if (map.containsKey(s.charAt(i))) {
                return false;
            } else {
                map.put(s.charAt(i), 1);
            }
        }

        return true;
    }
}
