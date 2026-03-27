package connect_four_game;

import java.util.Scanner;

public class Connect4 {

	static final int ROWS = 6;
	static final int COLS = 7;
	static char[][] board = new char[ROWS][COLS];

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		char currentPlayer = 'X';  //Player 1=X,Player 2=O

	//initialize board with empty spaces 
		for (int r = 0; r < ROWS; r++)
			for (int c = 0; c < COLS; c++)
				board[r][c] = ' ';

		while (true) {

			printBoard();
			System.out.println("Player " + currentPlayer + " — choose a column (0-6): ");

			int col = sc.nextInt();

			//checking for the valid column entered or not 
			if (col < 0 || col >= COLS) {
				System.out.println("Invalid column! Try again.");
				continue;
			}

			//we need to place the input in the column
			
			if (!dropPiece(col, currentPlayer)) {
				System.out.println("Column is full! Try another one.");
				continue;
			}

		
			// condition for checking winning thing
			if (hasWon(currentPlayer)) {
				printBoard();
				System.out.println("Player " + currentPlayer + " WINS! 🎉");
				break;
			}

			// checks is it draw ?
			if (isBoardFull()) {
				printBoard();
				System.out.println("It's a DRAW!");
				break;
			}

			
			//changes player accordingly
			currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
		}

		sc.close();
	}

	// method for printing the board
	static void printBoard() {
		System.out.println("\nCONNECT FOUR\n");

		for (int r = 0; r < ROWS; r++) {
			System.out.print("| ");
			for (int c = 0; c < COLS; c++) {
				System.out.print(board[r][c] + " | ");
			}
			System.out.println();
		}

		System.out.println("-----------------------------");
		System.out.println("  0   1   2   3   4   5   6  ");
		System.out.println();
	}

// method for placing the element
	static boolean dropPiece(int col, char player) {
		for (int row = ROWS - 1; row >= 0; row--) {
			if (board[row][col] == ' ') {
				board[row][col] = player;
				return true;
			}
		}
		return false;
	}

	//method to check the win condition
	static boolean hasWon(char p) {
		
		// checking horizontally 
		for (int r = 0; r < ROWS; r++)
			for (int c = 0; c < COLS - 3; c++)
				if (board[r][c] == p && board[r][c + 1] == p && board[r][c + 2] == p && board[r][c + 3] == p)
					return true;

		// checking vertically
		for (int c = 0; c < COLS; c++)
			for (int r = 0; r < ROWS - 3; r++)
				if (board[r][c] == p && board[r + 1][c] == p && board[r + 2][c] == p && board[r + 3][c] == p)
					return true;

		// checking for diagonally down and to the right side
		for (int r = 0; r < ROWS - 3; r++)
			for (int c = 0; c < COLS - 3; c++)
				if (board[r][c] == p && board[r + 1][c + 1] == p && board[r + 2][c + 2] == p
						&& board[r + 3][c + 3] == p)
					return true;

	// checking for the diagonal up and to the right side 
		for (int r = 3; r < ROWS; r++)
			for (int c = 0; c < COLS - 3; c++)
				if (board[r][c] == p && board[r - 1][c + 1] == p && board[r - 2][c + 2] == p
						&& board[r - 3][c + 3] == p)
					return true;

		return false;
	}

	 // method for checking the board is full and becomes draw 
	static boolean isBoardFull() {
		for (int c = 0; c < COLS; c++)
			if (board[0][c] == ' ')
				return false;
		return true;
	}
}


