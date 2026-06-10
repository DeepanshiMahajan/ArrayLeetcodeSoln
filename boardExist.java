public class boardExist {
    
    // Directions: Up, Down, Left, Right
    int[] r = {-1, 1, 0, 0};
    int[] c = {0, 0, -1, 1};

    private boolean helper(int row, int col, char[][] board,
                           int n, int m, int index,
                           String word, int size) {

        if (index == size) {
            return true;
        }

        char ch = board[row][col];
        board[row][col] = '$';   // mark visited

        for (int i = 0; i < 4; i++) {

            int ur = row + r[i];
            int uc = col + c[i];

            if (ur >= 0 && ur < n && uc >= 0 && uc < m) {

                if (board[ur][uc] == word.charAt(index)) {

                    if (helper(ur, uc, board, n, m,
                               index + 1, word, size)) {
                        return true;
                    }
                }
            }
        }

        board[row][col] = ch;    // backtrack
        return false;
    }

    public boolean exist(char[][] board, String word) {

        int n = board.length;
        int m = board[0].length;
        int size = word.length();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (board[i][j] == word.charAt(0)) {

                    if (helper(i, j, board, n, m, 1, word, size)) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    public static void main(String[] args) {

        boardExist obj = new boardExist();

        char[][] board = {
                {'A', 'B', 'C', 'E'},
                {'S', 'F', 'C', 'S'},
                {'A', 'D', 'E', 'E'}
        };

        String word = "ABCCED";

        System.out.println(obj.exist(board, word));
    }
}