import java.util.*;

public class game 
{
    // 3x3 grid to store the game board
    static char[][] board = new char[3][3];
    // variable to keep track of current player
    static char currentPlayer ='X';

    public static void main(String[] args)
     {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to My game :");
        System.out.println("How to play: Enter your row index and col index ");

        System.out.println("Rows and columns start from 0.\n");

        boolean playAgain;
        do 
        {
            initializeBoard();  // reset board for a new game
            playGame(sc);       // start the game
            System.out.print("Do you want to play again? (yes/no): ");
            playAgain = sc.next().equalsIgnoreCase("yes");
        } while (playAgain);

        System.out.println("Thanks for playing my game !");
        sc.close();
    }

    //  '-' symbol to show all cells are empty
    public static void initializeBoard()
     {
        for (int i=0;i<3;i++) {
            for (int j=0;j<3;j++) {
                board[i][j] = '-';
            }
        }
        currentPlayer='X'; // X always starts first
    }

    // prints the current state of the board
    public static void printBoard() 
    {
        System.out.println("\nCurrent Board:");
        for (int i =0;i<3;i++) {
            for (int j=0;j<3;j++) {
                System.out.print(board[i][j]+" ");
            }
            System.out.println();
        }
    }

    // game logic and player turns
    public static void playGame(Scanner sc) 
    {
        boolean gameOver=false;

        while (!gameOver) 
        {
            printBoard();
            System.out.println("Player " + currentPlayer + ", enter your move");
            int row=sc.nextInt();
            int col=sc.nextInt();

            // check if the move is valid
            if (row<0||col<0||row>2||col>2) {
                System.out.println("Invalid input! Please enter row and column between 0 and 2.");
                continue;
            }
            // check if the chosen cell is empty
            if (board[row][col] != '-') {
                System.out.println("That cell is already taken. Try again.");
                continue;
            }

            // place the symbol (X or O)
            board[row][col]=currentPlayer;

            // check if the player won
            if (checkWinner()) {
                printBoard();
                System.out.println("Player "+ currentPlayer +" wins!");
                gameOver=true;
            } 
            // check if the board is full (draw)
            else if(isBoardFull()) {
                printBoard();
                System.out.println("It's a draw!");
                gameOver=true;
            } 
            else 
            {
                // switch player
                currentPlayer=(currentPlayer=='X')?'O':'X';
            }
        }
    }

    // checks if the current player has won
    public static boolean checkWinner()
     {
        // check rows and columns
        for (int i = 0; i < 3; i++) {
            if (board[i][0] ==currentPlayer&& board[i][1] == currentPlayer && board[i][2] == currentPlayer)
                return true;
            if (board[0][i] ==currentPlayer&& board[1][i] == currentPlayer && board[2][i] == currentPlayer)
                return true;
        }

        // check diagonals
        if (board[0][0] ==currentPlayer&&board[1][1] ==currentPlayer&&board[2][2]== currentPlayer)
            return true;
        if (board[0][2] ==currentPlayer&&board[1][1] ==currentPlayer&&board[2][0] == currentPlayer)
            return true;

        return false;
    }

    // checks if the board is full (no empty cells left)
    public static boolean isBoardFull()
    {
        for (int i = 0; i<3;i++) {
            for (int j = 0;j <3;j++){
                if (board[i][j]=='-'){
                    return false;
                }
            }
        }
        return true;
    }
}
