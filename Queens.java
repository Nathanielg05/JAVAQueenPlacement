import java.util.Scanner;

public class Queens {
    public static int N = 4; //The board size variable

    public static void main(String[] args) {
        System.out.println("Enter Board Size");
        Scanner Keyboard = new Scanner(System.in);
        N = Keyboard.nextInt();
        char[][] board = new char[N][N];
        initializeBoard(board);
        if (solveNQueens(board, 0, 0)) {
            printBoard(board);
        } else {
            System.out.println("No solution");
        }
    }


    public static void initializeBoard(char[][] board) {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                board[i][j] = '.'; //make an empty space
            }
        }
    }
      //Recursive bool for the overall status of the problem completion
    public static boolean solveNQueens(char[][] board,int row, int col) {
         if(col >= N){
             return true; //All the queens are placed correctly
         }

         for (row = 0; row < N; row++) {
              if (isSafe(board, row, col)) {
                   board[row][col] = '*'; //Place the queen
                  if(solveNQueens(board, row + 1, col +1)){
                      return true;
                  }
                  board[row][col] = '.'; //step back
             }
         }
         return false;
    }

     //Recursive bool for the queen's status on the board
    public static boolean isSafe(char[][] board, int row, int col) {
        //////////LEFT ROW//////////
        for (int i = 0; i < col; i++) {
            if (board[row][i] == '*') {
                return false; //If there is a queen (*) in that space return false
            }
        }
        //////////TOP DIAGONAL//////////
        for (int i = row, j = col; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == '*') {
                return false; //If there is a queen (*) in that space return false
            }
        }
        //////////LOW DIAGONAL//////////
        for(int i = row, j = col; i < N && j >= 0; i++, j--){
            if (board[i][j] == '*') {
                return false; //If there is a queen (*) in that space return false
            }
        }
        return true; //return true if there is no queens in LOS (The queen is safe)
    }

    //Prints the completed board state
    public static void printBoard (char[][] board) {
        for (char[] row : board) {
            for(char cell : row){
                System.out.print(cell + " ");
            }
            System.out.println();
        }
    }


}
