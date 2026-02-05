package gameproject.app;

import gameproject.exception.InvalidGameChoiceException;
import gameproject.game.Game;
import gameproject.game.GuessNumber;
import gameproject.game.TicTacToe;
import gameproject.interfacee.Playable;
import gameproject.util.ScoreBoard;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ScoreBoard<String> scoreboard = new ScoreBoard<>();
        System.out.println("Oyun Seçiniz:");
        System.out.println("1 - TicTacToe");
        System.out.println("2 - GuessNumber");
        int choice = scanner.nextInt();

        try {
            Game game;
            Playable playable;
            switch (choice) {
                case 1:
                    game = new TicTacToe();
                    playable = new TicTacToe();
                    break;
                    case 2:
                        game = new GuessNumber();
                        playable = new GuessNumber();
                        break;
                    default:
                        throw new InvalidGameChoiceException("Hatalı sayı girdiniz.Lütfen yeniden seçiniz.");
            }
            playable.start();
            scoreboard.addScore("Oyun bitti: " + game.getClass().getSimpleName());
            scoreboard.printScores();

        }catch (InvalidGameChoiceException e) {
            System.out.println("Hata : " + e.getMessage());

        }
    }
}
