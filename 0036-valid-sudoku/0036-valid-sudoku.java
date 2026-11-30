
class Solution {
    public boolean isValidSudoku(char[][] board) {

        boolean[][] row = new boolean[9][9];
        boolean[][] col = new boolean[9][9];
        boolean[][] box = new boolean[9][9];

        for (int i = 0; i < 9; i++) {

            for (int j = 0; j < 9; j++) {

                char ch = board[i][j];

                // Empty cell ko ignore karo
                if (ch == '.') {
                    continue;
                }

                // Character ko number index mein convert karo
                int num = ch - '1';

                // 3 x 3 box ka index
                int boxIndex = (i / 3) * 3 + (j / 3);

                // Duplicate check
                if (row[i][num] || col[j][num] || box[boxIndex][num]) {
                    return false;
                }

                // Number ko mark karo
                row[i][num] = true;
                col[j][num] = true;
                box[boxIndex][num] = true;
            }
        }

        return true;
    }
}
