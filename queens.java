import java.util.ArrayList;
import java.util.List;

public class queens {
    // Method to check if placing a queen at board[row][col] is safe
    public boolean c1(int row, int col, char board[][]) {
        // Check the column for any queen
        for (int i = 0; i < board.length; i++) {
            if (board[i][col] == 'Q') {
                return false;
            }
        }
        // Check the row for any queen
        for (int j = 0; j < board.length; j++) {
            if (board[row][j] == 'Q') {
                return false;
            }
        }
        // Check the upper left diagonal
        for (int r = row, c = col; r >= 0 && c >= 0; r--, c--) {
            if (board[r][c] == 'Q') {
                return false;
            }
        }
        // Check the upper right diagonal
        for (int r = row, c = col; r >= 0 && c < board.length; r--, c++) {
            if (board[r][c] == 'Q') {
                return false;
            }
        }
        // Check the lower left diagonal
        for (int r = row, c = col; r < board.length && c >= 0; r++, c--) {
            if (board[r][c] == 'Q') {
                return false;
            }
        }
        // Check the lower right diagonal
        for (int r = row, c = col; r < board.length && c < board.length; r++, c++) {
            if (board[r][c] == 'Q') {
                return false;
            }
        }
        return true;
    }
    // Method to convert the board to the list format
    public void c2(char board[][], List<List<String>> allboard) {
        List<String> newboard = new ArrayList<>();
        for (int i = 0; i < board.length; i++) {
            String row = "";
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] == 'Q') {
                    row += "Q";
                } else {
                    row += ".";
                }
            }
            newboard.add(row);
        }
        allboard.add(newboard);
    }
    // Recursive method to solve the N-Queens problem
    public void c3(char board[][], List<List<String>> allboard, int col) {
        if (col == board.length) {
            c2(board, allboard);
            return;
        }
        for (int row = 0; row < board.length; row++) {
            if (c1(row, col, board)) {
                board[row][col] = 'Q';
                c3(board, allboard, col + 1);
                // Correcting the backtracking step
                board[row][col] = '.';
            }
        }
    }
    // Method to initialize the board and start the recursive solving process
    public List<List<String>> c4(int n) {
        List<List<String>> allboard = new ArrayList<>();
        char[][] board = new char[n][n];
        // Initializing the board with empty cells
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = '.';
            }
        }
        c3(board, allboard, 0);
        return allboard;
    } 
    public static void main(String[] args) {
        queens queens = new queens();
        List<List<String>> solutions = queens.c4(8);
        for (List<String> solution : solutions) {
            for (String row : solution) {
                System.out.println(row);
            }System.out.println( );
}
}
}