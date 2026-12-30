

public class L15_Sudoko_Solver {

    public static boolean isValid(char[][] board, int row, int col, char ch) {
        
        for (int i = 0; i < 9; i++) {
            if (board[i][col] == ch) return false;

            if (board[row][i] == ch) return false;

            if (board[3 * (row/3) + i / 3][3 * (col / 3) + i % 3] == ch) 
                return false;
        }

        return true;
    }

    private static boolean solve(char[][] board) {
        
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                
                // if curr cell is empty '.'
                if (board[i][j] == '.') {

                    // try to fill every number
                    for (char ch = '1'; ch <= '9'; ch++) {

                        // check if the entry is right or not
                        if (isValid(board, i, j, ch)) { // if yes

                            board[i][j] = ch; // put number and call
                            if(solve(board)) { // call next time for 
                                return true;
                            }
                            else {  // else backtrack
                                board[i][j] = '.';
                            }
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public static void solveSudoko(char[][] board) {
        solve(board);
    }
    public static void main(String[] args) {
    
        char[][] board = new char[][]{
            {'5', '3', '.', '.', '7', '.', '.', '.', '.'}, 
            {'6', '.', '.', '1', '9', '5', '.', '.', '.'}, 
            {'.', '9', '8', '.', '.', '.', '.', '6', '.'}, 
            {'8', '.', '.', '.', '6', '.', '.', '.', '3'}, 
            {'4', '.', '.', '8', '.', '3', '.', '.', '1'}, 
            {'7', '.', '.', '.', '2', '.', '.', '.', '6'}, 
            {'.', '6', '.', '.', '.', '.', '2', '8', '.'}, 
            {'.', '.', '.', '4', '1', '9', '.', '.', '5'}, 
            {'.', '.', '.', '.', '8', '.', '.', '7', '9'}
        };

        solveSudoko(board);
    }

}
