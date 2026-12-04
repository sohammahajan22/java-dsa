/*N-Queen — Short Interview Answer

Problem:
N×N board par N queens aise place karni hai ki koi bhi same column ya diagonal me na ho.

Approach (Backtracking):
Row by row queen place karte hain.
Har column try karte hain, safe hai to rakhte hain, warna next try.
Agar aage solution nahi mila to queen hata kar next option try karte hain (backtracking).

isSafe() checks:

same column (upar)

left diagonal

right diagonal

Time Complexity: O(N!)
Space Complexity: O(N²) (board + recursion stack)

One line:

Try, recurse, if fail undo and try next.



package BackTrakingJava;

public class NQueen {

    static int count = 0;

    public static boolean isSafe(char board[][], int row, int col) {

        for(int i = row - 1; i >= 0; i--) {
            if(board[i][col] == 'Q') return false;
        }

        for(int i = row-1, j = col-1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 'Q') return false;
        }

        for(int i = row-1, j = col+1; i >= 0 && j < board.length; i--, j++) {
            if(board[i][j] == 'Q') return false;
        }

        return true;
    }

    public static boolean nQueens(char board[][], int row) {

        if(row == board.length) {
            count++;
            return true;
        }

        for(int j = 0; j < board.length; j++) {
            if(isSafe(board, row, j)) {
                board[row][j] = 'Q';

                if(nQueens(board, row + 1)) {
                    return true;
                }

                board[row][j] = '.';
            }
        }
        return false;
    }

    public static void printboard(char board[][]) {
        System.out.println("----- chess board -----");
        for(int i = 0; i < board.length; i++) {
            for(int j = 0; j < board.length; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String [] args) {

        int n = 5;
        char board[][] = new char[n][n];

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                board[i][j] = '.';
            }
        }

        if(nQueens(board, 0)) {
            System.out.println("solution is possible ");
            printboard(board);
        } else {
            System.out.println("solution is not possible");
        }

    
    }
}
/** */
package BackTrakingJava;

public class NQueen {

    static int count = 0;

    public static boolean isSafe(char board[][], int row, int col) {
        for(int i = row-1; i >= 0; i--)
            if(board[i][col] == 'Q') return false;

        for(int i=row-1, j=col-1; i>=0 && j>=0; i--, j--)
            if(board[i][j] == 'Q') return false;

        for(int i=row-1, j=col+1; i>=0 && j<board.length; i--, j++)
            if(board[i][j] == 'Q') return false;

        return true;
    }

    public static boolean nQueens(char board[][], int row) {

        if(row == board.length) {
            count++;
            return true;
        }

        for(int j=0; j<board.length; j++) {
            if(isSafe(board, row, j)) {
                board[row][j] = 'Q';

                if(nQueens(board, row+1))
                    return true;

                board[row][j] = '.';
            }
        }
        return false;
    }

    public static void printboard(char board[][]) {
        for(int i=0; i<board.length; i++) {
            for(int j=0; j<board.length; j++)
                System.out.print(board[i][j] + " ");
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int n = 5;
        char board[][] = new char[n][n];

        for(int i=0;i<n;i++)
            for(int j=0;j<n;j++)
                board[i][j]='.';

        if(nQueens(board, 0)) {
            System.out.println("Solution is possible");
            printboard(board);
        } else {
            System.out.println("Solution is not possible");
        }
    }
}

