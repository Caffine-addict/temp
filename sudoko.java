import java.util.*;
class sudoko
{
    //the code contains these parts - row , coloumn , grid(3x3 so total 9) ,a function to check if the grid is filled , a function to input data (recurring format)
    public boolean isSafe(char board[][] , int row, int col ,int num )
    {
        for (int i = 0 ; i<board.length ; i++)
        { 
            //here we inatlize number to see if the input is required to put or not in the grid if the number of output is done the the value present then the code returns false and the isafe blocks end or else the code puts the values
            //here the (char)(num+'0') is called as type casting 
            if(board[i][col] == (char)(num +'0'))
            {
                return false ;
            }
            if (board[row][i]== (char)(num + '0'))
            {
                return false ;
            }
        }
        //here we check the 3x3 grid to see if the number is present or not
        int  sr = (row/3 )*3;
        int sc = (col/3 )*3 ;
        for (int i = sr; i <sr+3;i++)
        {
            for (int j = sc;j<sc+3;j++)
            {
                if (board[i][j] == (char)(num + '0'))
                {
                    return false;
                }
            }
        }
        return true;
    }
    public boolean helper(char board[][], int row, int col)
    {
        //to check if the baord is filled 
        if(row == board.length)
        {
            return true;
        } 
        //initalzing the new row and coloumn to put in data
        int r = 0;
        int c = 0;
        //to go on the next line once we reach at the end of the col
        if (col != board.length-1)
        {
            r = row;
            c = col+1;
        }
        else
        {
            r = row+1;
            c = 0;
        }
        //returns if input is present or not
        if(board[row][col] != '.')
        {
            if(helper(board , r,c))
            {
                return helper(board,row,col);
            }
            //puts input in the matrix
            else
            {
                for(int i = 1;i<= 9 ;i++)
                {
                    if(isSafe(board,row,col,i))
                    {
                        board[row][col] = (char)(i+'0');
                        if (helper(board , r , c))
                        {
                            return true;
                        }
                        //here if the input is already present then it removes the value present in the spot of the matrix
                        board[row][col] = '.';
                    }
                }
            }
        }return false;
    }
    public  void solve(char board[][])
    {
        
        helper(board , 0 , 0); 
    }
    public static void main(String[] args) {
        char[][] board = new char[9][9];
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the Sudoku board (use '.' for empty cells):");
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                board[i][j] = scanner.next().charAt(0);
            }
        }
        sudoko sudoku = new sudoko();
        sudoku.solve(board);
        // Print the solved board
        System.out.println("Solved Sudoku board:");
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println("");
        }
    }
}
