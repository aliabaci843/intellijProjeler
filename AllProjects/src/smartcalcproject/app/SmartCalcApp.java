package smartcalcproject.app;

import smartcalcproject.modules.FinanceCalc;
import smartcalcproject.modules.HealthCalc;
import smartcalcproject.modules.ScienceCalc;
import smartcalcproject.util.History;

import java.util.Scanner;

public class SmartCalcApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        History<String> history = new History<>();

        while (true) {
            System.out.println("\n===== SMART CALCULATION SYSTEM =====");
            System.out.println("1 - Finansal Hesaplamalar");
            System.out.println("2 - Sağlık Hesaplamaları");
            System.out.println("3 - Bilimsel Hesaplamalar");
            System.out.println("0 - Çıkış");
            System.out.print("Seçiminiz: ");
            int secim = scanner.nextInt();

            if (secim == 0) break;

            switch (secim) {
                case 1 -> new FinanceCalc(history).start();
                case 2 -> new HealthCalc(history).start();
                case 3 -> new ScienceCalc(history).start();
                default -> System.out.println("Geçersiz seçim!");
            }
        }

        history.showAll();
        System.out.println("\nProgram sonlandırıldı.");
    }
}
