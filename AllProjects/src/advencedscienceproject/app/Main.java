package advencedscienceproject.app;

import advencedscienceproject.calculation.ChemistryCalculation;
import advencedscienceproject.calculation.MathCalculation;
import advencedscienceproject.exception.InvalidCalculationChoiceException;
import advencedscienceproject.util.scoreBoard;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        scoreBoard<String> board = new scoreBoard<String>();
        boolean running = true;
        while (running) {
            System.out.println("\n====== Advanced Science Calculator ======");
            System.out.println("1 - Fizik Hesaplamaları");
            System.out.println("2 - Kimya Hesaplamaları");
            System.out.println("3 - Matematik Hesaplamaları");
            System.out.println("0 - Çıkış ve Yapılanları Göster");
            System.out.print("Seçiminiz: ");
            int choice;
            try {
                choice = sc.nextInt(); sc.nextLine();
            } catch (Exception e) {
                sc.nextLine();
                System.out.println("Geçersiz giriş! Lütfen sayı girin.");
                continue;
            }

            try {
                switch (choice) {
                    case 1: {
                        advancedscienceproject.Calculation.PhysicsCalculation pc = new advancedscienceproject.Calculation.PhysicsCalculation();
                        String res = pc.start(sc);
                        System.out.println(res);
                        board.addResult(res);
                        break;
                    }
                    case 2: {
                        ChemistryCalculation cc = new ChemistryCalculation();
                        String res = cc.start(sc);
                        System.out.println(res);
                        board.addResult(res);
                        break;
                    }
                    case 3: {
                        MathCalculation mc = new MathCalculation();
                        String res = mc.start(sc);
                        System.out.println(res);
                        board.addResult(res);
                        break;
                    }
                    case 0:
                        System.out.println("Programdan çıkılıyor...");
                        running = false;
                        break;
                    default:
                        throw new InvalidCalculationChoiceException("Geçersiz seçim! 0-3 arası sayı giriniz.");
                }
            } catch (InvalidCalculationChoiceException ice) {
                System.out.println("Hata: " + ice.getMessage());
            }

        }
        board.printResults();
        sc.close();


    }
}
