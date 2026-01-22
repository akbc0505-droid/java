public class NQueens {
    static int countBoard = 1;
    public static void printBoard(char board[][]) {
        System.out.println("-------- Chess Board --------");
        System.out.println("Board " + countBoard++);
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                System.out.print(board[i][j]+" ");
            }
            System.out.println();
        }
    }

    public static boolean isSafe(char[][] board, int row, int col) {
        // vertical up
        for(int i = row-1; i>=0; i--) {
            if(board[i][col] == 'Q') {
                return false;
            }
        }
        // diagonal left up
        for(int i=row-1, j=col-1;i>=0 && j>=0; i--,j--) {
            if(board[i][j]=='Q') {
                return false;
            }
        }
        // diagonal right up
        for(int i=row-1, j=col+1;i>=0 && j<board.length;i--,j++) {
            if(board[i][j]=='Q') {
                return false;
            }
        }
        return true;
    }

    public static void nQueens(char[][] board, int row) {
        // Base case
        if(row==board.length) {
            printBoard(board);
            count++;
            return;
        }
        for (int j = 0; j < board.length; j++) {
            if(isSafe(board, row, j)) {  // check that place is safe to place queen
                board[row][j] = 'Q';  
                nQueens(board, row+1);  // function call
                board[row][j] = 'x';    // recursion
            }
        }
    }

    static int count = 0;
    public static void main(String[] args) {
        int n = 5;
        char board[][] = new char[n][n];

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                board[i][j] = 'x';
            }
        }
        nQueens(board, 0);     // O(n!)
        System.out.println("Total ways = "+count);
    }
}
