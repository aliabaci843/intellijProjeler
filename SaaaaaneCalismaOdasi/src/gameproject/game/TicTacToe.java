package gameproject.game;

import gameproject.interfacee.Playable;

import java.util.Scanner;



public class TicTacToe extends Game implements Playable {
    private char[][] board = new char[3][3];

    public TicTacToe() {
        super("Tic Tac Toe");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }
    }

    @Override
    public void play() {
        Scanner scanner = new Scanner(System.in);
        char currentPlayer = 'X';
        int moves = 0;
        boolean winner = false;

        while (moves < 9 && !winner) {
            System.out.println("Oyuncu " + currentPlayer + " hamlesini yap (satır ve sütun 0-2): ");
            int row = scanner.nextInt();
            int col = scanner.nextInt();

            if (board[row][col] == '-') {
                board[row][col] = currentPlayer;
                moves++;
                printBoard();

                if (checkWinner(currentPlayer)) {
                    System.out.println("Oyuncu " + currentPlayer + " kazandı!");
                    winner = true;
                }
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            } else {
                System.out.println("Hücre dolu! Tekrar dene.");
            }
        }

        if (!winner) {
            System.out.println("Oyun berabere!");
        }
    }

    private void printBoard() {
        for (char[] row : board) {
            for (char c : row) {
                System.out.print(c + " ");
            }
            System.out.println();
        }
    }

    private boolean checkWinner(char player) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player) return true;
            if (board[0][i] == player && board[1][i] == player && board[2][i] == player) return true;
        }
        if (board[0][0] == player && board[1][1] == player && board[2][2] == player) return true;
        if (board[0][2] == player && board[1][1] == player && board[2][0] == player) return true;
        return false;
    }

    @Override
    public void start() {
        printGameInfo();
        play();
    }
}
