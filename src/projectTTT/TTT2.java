package projectTTT;

import java.util.Scanner;

public class TTT2 {
	public static void main(String[] args) {
		char[][] board = new char[3][3];
		for(int row = 0; row < board.length; row++) {
			for(int col = 0; col < board.length; col++) {
				board[row][col] = ' ';
			}
		}
		char player = 'X';
		boolean gameOver = false;
		Scanner scanner = new Scanner(System.in);
		while(!gameOver) {
			printBoard(board);
			System.out.println("Player " + player + " enter:" );
			int row = scanner.nextInt();
			int col = scanner.nextInt();
			System.out.println();

			if(board[row][col] == ' ') {
				board[row][col] = player;
				gameOver = haveWon(board, player);
				if(gameOver) {
					System.out.println("player " + player + " has won the game");
				}else if(isBoardFull(board)) {
					System.out.println("It's a draw!!");
					gameOver = true;
				}else {
				}
				if(player == 'X') {
					player = 'O';
				}else {
					player = 'X';
				}
		}else {
			System.out.println("Invalid move. try again!");
		}
		scanner.close();

	}

}
public static boolean haveWon(char[][] board, char player) {
	for(int row = 0; row < board.length; row++) {
		if(board[row][0] == player && board[row][1] == player && board[row][2] == player) {
			return true;
		}
	}
	for(int col = 0; col < board[0].length; col++) {
		if(board[0][col] == player && board[1][col] == player && board[2][col] == player) {
			return true;
		}
	}
	if(board[0][0] == player && board[1][1] == player && board[2][2] == player) {
		return true;
	}
	if(board[0][2] == player && board[1][1] == player && board[2][0] == player) {
		return true;
	}
	return false;
}
public static void printBoard(char[][] board) {
	for(int row = 0; row < board.length; row++) {
		for(int col = 0; col < board.length; col++) {
			System.out.print(board[row][col] + " | ");
		}
		System.out.println();
	}
}
public static boolean isBoardFull(char[][] board) {
	for(int i = 0; i < board.length; i++) {
		for(int j = 0; j < board.length; j++) {
			if(board[i][j] == ' ') {
				return false;
			}
		}
	}
	return true;
}


}
