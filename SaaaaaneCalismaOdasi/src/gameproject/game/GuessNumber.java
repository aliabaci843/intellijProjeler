package gameproject.game;

import gameproject.interfacee.Playable;


import java.util.Random;
import java.util.Scanner;

public class GuessNumber extends Game implements Playable {
    public GuessNumber() {
        super("Guess The Number");
    }

    @Override
    public void play() {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int number = random.nextInt(10) + 1;

        System.out.println("1 ile 10 arasında bir sayı tuttum. Tahmin et!");
        int guess = -1;
        int attempts = 0;

        while (guess != number) {
            guess = scanner.nextInt();
            attempts++;
            if (guess < number) {
                System.out.println("Daha büyük!");
            } else if (guess > number) {
                System.out.println("Daha küçük!");
            } else {
                System.out.println("Doğru! Deneme sayısı: " + attempts);
            }
        }
    }

    @Override
    public void start() {
        printGameInfo();
        play();
    }
}
