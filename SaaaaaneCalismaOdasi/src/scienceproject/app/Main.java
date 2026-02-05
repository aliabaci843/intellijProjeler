package scienceproject.app;


import scienceproject.calculation.ChemistryCalculation;
import scienceproject.calculation.MathCalculation;
import scienceproject.calculation.PhysicsCalculation;
import scienceproject.ecxeption.InvalidCalculationChoiceException;
import util.ScoreBoard;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ScoreBoard<String> scoreBoard = new ScoreBoard<>();

        while (true) {
            System.out.println("\nHangi hesaplamayı yapmak istiyorsunuz?");
            System.out.println("1 - Fizik");
            System.out.println("2 - Kimya");
            System.out.println("3 - Matematik");
            System.out.println("0 - Çıkış");
            System.out.print("Seçiminiz: ");

            int choice = sc.nextInt();
            try {
                switch (choice) {
                    case 1:
                        new PhysicsCalculation().start();
                        scoreBoard.addResult("Fizik hesaplaması yapıldı.");
                        break;
                    case 2:
                        new ChemistryCalculation().start();
                        scoreBoard.addResult("Kimya hesaplaması yapıldı.");
                        break;
                    case 3:
                        new MathCalculation().start();
                        scoreBoard.addResult("Matematik hesaplaması yapıldı.");
                        break;
                    case 0:
                        System.out.println("Programdan çıkılıyor...");
                        scoreBoard.printResults();
                        return;
                    default:
                        throw new InvalidCalculationChoiceException("Geçersiz seçim yaptınız!");
                }
            } catch (InvalidCalculationChoiceException e) {
                System.out.println("Hata: " + e.getMessage());
            }
        }
    }
}
