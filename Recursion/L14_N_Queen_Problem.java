import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class L14_N_Queen_Problem {

    private static boolean isSafe(char[][] board, int row, int col) {

        int n = board.length;
        // check horizontal
        for (int j = 0; j < n; j++) {
            if (board[row][j] == 'Q') return false;
        }

        // check vertical
        for (int i = 0; i < n; i++) {
            if (board[i][col] == 'Q') return false;
        }

        
        int i = row;
        int j = col;
        
        // check North East
        while (i >= 0 && j < n) {
            if (board[i][j] == 'Q') return false;
            i--;
            j++;
        }

        // check South East
        i = row;
        j = col;
        while (i < n && j < n) {
            if (board[i][j] == 'Q') return false;
            i++;
            j++;
        }

        // check North West
        i = row;
        j = col;
        while (i >= 0 && j >= 0) {
            if (board[i][j] == 'Q') return false;
            i--;
            j--;
        }

        // check South west
        i = row;
        j = col;
        while (i < n && j >= 0) {
            if (board[i][j] == 'Q') return false;
            i++;
            j--;
        }

        return true;
    }

    public static void nqueen(int row, int n, char[][] board, List<List<String>> ans) {

        // Base case if n == row
        if (n == row) {
            List<String> currRow = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                String s = "";
                for (int j = 0; j < n; j++) { 
                    s += " " + board[i][j];
                }
                currRow.add(s);
            }
            ans.add(currRow);
            return;
        }

        // Try to place in Every col
        for (int col = 0; col < n; col++) {

            // If this cell is safe
            if (isSafe(board, row, col)) { 
                board[row][col] = 'Q';  // try to Put the Queen
                nqueen(row+1, n, board, ans); // Go to the Next Row
                board[row][col] = '.'; // Backtrack
            }
        }
    }

    public static List<List<String>> solveNQueen(int n, char[][] board) {

        List<List<String>> ans = new ArrayList<>();
        nqueen(0, n, board, ans);

        for (List<String> row : ans) {
            for (String s : row) {
                System.out.println(s);
            }
            System.out.println("==========");
        }
        // System.out.println(ans);
        return ans;

    }
    public static void main(String[] args) {
        int n = 4;
        char[][] board = new char[n][n];
        for (char[] rows : board) {
            Arrays.fill(rows, '.');
        }

        
        solveNQueen(n, board);
        System.out.println(2/3);
    }
}
