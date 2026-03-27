package tic_tac_toe;

import java.util.Scanner;

public class Tic_Tac_Toe {

	void main() {

		System.out.println("*** Welcome to Tic Tac Toe ***");
		// creating the board with spaces ' '
		char[][] board = new char[3][3];
		for (int r = 0; r < board.length; r++) {
			for (int c = 0; c < board[r].length; c++) {
				board[r][c] = ' ';

			}
		}

		// character for saying u need to enter only X OR O 
		char player = 'X';
		boolean gameOver = false; // initially kept false
		int moves = 0; // number of moves 

		Scanner sc = new Scanner(System.in); // for taking input 

		// condition and looping starts here 
		while (!gameOver) {
			printBoard(board); 
			System.err.print("Player " + player + " turn -->"); // ask player to enter the choice 
			int row = sc.nextInt(); //ex- row ->1
			int col = sc.nextInt(); // ex- col-> 1

			// conditions 
			if (board[row][col] == ' ') {
				board[row][col] = player; // when there is space then the choice entered by the player is stored at that place 
				moves++;

				gameOver = haveWon(board, player);// decides who won 

				// for checking if the game is over 
				if (gameOver) {
					System.out.println("player " + player + " has won");// tells which player either X or O won
				} else if (moves == 9) {
					System.out.println("Match Tie ! Board is full "); // tells if the board is full 
					gameOver = true;
				} else {

					// it gives the turns according to the user 
					if (player == 'X') {
						player = 'O';

					} else {
						player = 'X';

					}
				}

			} else {
				System.out.println("invalid move"); // if the move is not correct 
			}
		}
		sc.close();
		printBoard(board);
	}
	
	// logic is here where the decisions is taken and it is a method for declaring who won and how 

	public static boolean haveWon(char[][] board, char player) {

		for (int r = 0; r < board.length; r++) { 
			// 0 , 1 ,2 -> this for checking the row
			if (board[r][0] == player && board[r][1] == player && board[r][2] == player) {
				return true;
			}
		}

		for (int c = 0; c < board.length; c++) {
			
			// 0 ,1 , 2 -> this is for checking the column
			if (board[0][c] == player && board[1][c] == player && board[2][c] == player) {
				return true;
			}
		}
		
		// these are for checking the diagonals ->00,11,22 or 02,11,20

		if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {
			return true;

		}
		if (board[0][2] == player && board[1][1] == player && board[2][0] == player) {
			return true;
		}
		return false; // if none of the above is true then it returns false 
	}

	// method for printing the board with rows and columns 
	public static void printBoard(char[][] board) {
		for (int r = 0; r < board.length; r++) {
			for (int c = 0; c < board[r].length; c++) {
				System.out.print(board[r][c] + " | ");

			}

			System.out.println();
		}

	}

}
