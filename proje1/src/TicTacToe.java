import java.io.IOException;
import java.util.Scanner;

public class TicTacToe {

	public static void main(String[] args) throws IOException {
		Scanner reader = new Scanner(System.in);
		char[][] board = {
				{ ' ', ' ', ' ' },
				{ ' ', ' ', ' ' },
				{ ' ', ' ', ' ' }
		};

		char currentPlayer = 'X';
		int totalMoves = 0;
		boolean gameWon = false;

		printBoard(board);

		while (totalMoves < 9 && !gameWon) {
			int row = -1, col = -1;
			boolean validInput = false;

			while (!validInput) {
				System.out.println("Player " + (currentPlayer == 'X' ? "1" : "2") + " (" + currentPlayer + ") enter row (1-3):");
				row = reader.nextInt() - 1;
				System.out.println("Player " + (currentPlayer == 'X' ? "1" : "2") + " (" + currentPlayer + ") enter column (1-3):");
				col = reader.nextInt() - 1;

				// Giriş doğrulama
				if (row < 0 || row >= 3 || col < 0 || col >= 3) {
					System.out.println("Invalid position! Please enter values between 1 and 3.");
				} else if (board[row][col] != ' ') {
					System.out.println("Position already occupied! Try a different spot.");
				} else {
					validInput = true;
				}
			}

			// Hamleyi uygula
			board[row][col] = currentPlayer;
			totalMoves++;
			printBoard(board);

			// Kazananı kontrol et
			if (checkBoard(board)) {
				System.out.println("Player " + (currentPlayer == 'X' ? "1" : "2") + " (" + currentPlayer + ") wins!");
				gameWon = true;
				break;
			}

			// Oyuncu değiştir
			currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
		}

		if (!gameWon) {
			System.out.println("Game ended with a draw!");
		}

		reader.close();
	}

	public static void printBoard(char[][] board) {
		System.out.println("    1   2   3");
		System.out.println("   -----------");
		for (int row = 0; row < 3; ++row) {
			System.out.print(row + 1 + " ");
			for (int col = 0; col < 3; ++col) {
				System.out.print("|");
				System.out.print(" " + board[row][col] + " ");
				if (col == 2)
					System.out.print("|");
			}
			System.out.println();
			System.out.println("   -----------");
		}
	}

	// Exercise 2: Kazananı kontrol eden metod
	public static boolean checkBoard(char[][] board) {
		// Satırlar
		for (int i = 0; i < 3; i++) {
			if (board[i][0] != ' ' &&
					board[i][0] == board[i][1] &&
					board[i][1] == board[i][2]) {
				return true;
			}
		}

		// Sütunlar
		for (int i = 0; i < 3; i++) {
			if (board[0][i] != ' ' &&
					board[0][i] == board[1][i] &&
					board[1][i] == board[2][i]) {
				return true;
			}
		}

		// Diagonaller
		if (board[0][0] != ' ' &&
				board[0][0] == board[1][1] &&
				board[1][1] == board[2][2]) {
			return true;
		}

		if (board[0][2] != ' ' &&
				board[0][2] == board[1][1] &&
				board[1][1] == board[2][0]) {
			return true;
		}

		return false;
	}
}
