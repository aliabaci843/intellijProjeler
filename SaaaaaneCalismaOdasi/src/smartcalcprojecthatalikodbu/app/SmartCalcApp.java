package smartcalcprojecthatalikodbu.app;

import smartcalcprojecthatalikodbu.modules.FinanceCalculation;
import smartcalcprojecthatalikodbu.modules.HealthCalculation;
import smartcalcprojecthatalikodbu.util.History;
//import smartcalcprojectmodules.ScienceCalculation;

import java.util.Scanner;


public class SmartCalcApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        History<String> history = new History<>();

        while(true){
            System.out.println("\n===== SMART CALCULATION SYSTEM =====");
            System.out.println("1 - Finansal Hesaplamalar\n2 - Sağlık Hesaplamaları\n3 - Bilimsel Hesaplamalar\n0 - Çıkış");
            System.out.print("Seçiminiz: ");
            int secim = scanner.nextInt();
            if(secim == 0) break;

            switch(secim){
                case 1:
                    FinanceCalculation finance = new FinanceCalculation();
                    finance.start();
                    history.addRecord(finance.name + " = " + finance.result);
                    break;
                case 2:
                    HealthCalculation health = new HealthCalculation();
                    health.start();
                    history.addRecord(health.name + " = " + health.result);
                    break;
                /*case 3:
                    ScienceCalculation science = new ScienceCalculation();
                    science.start();
                    history.addRecord(science.name + " = " + science.result);
                    break;*/
                default:
                    System.out.println("Geçersiz seçim!");
            }
        }

        history.showAll();
        System.out.println("Program sonlandırıldı.");
    }
}
