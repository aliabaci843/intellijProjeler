package smartcalcproject.modules;

import smartcalcproject.base.CalcBase;
import smartcalcproject.base.Calculable;
import smartcalcproject.exception.InvalidChoiceException;
import smartcalcproject.exception.InvalidValueException;
import smartcalcproject.util.History;

import java.util.Scanner;

public class FinanceCalc extends CalcBase implements Calculable {

   private Scanner scanner = new Scanner(System.in);
    private History<String> history;

    public FinanceCalc(History<String> history) {
        this.history = history;
    }

    @Override
    public void start() {
        try {
            System.out.println("\nFinansal Hesaplamalar");
            System.out.println("1- Basit Faiz\n2- Kur Dönüşümü");
            System.out.print("Seçiminiz: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    simpleInterest(); break;
                case 2:
                    currencyExchange(); break;
                default:
                    throw new InvalidChoiceException("Geçersiz seçim!");
            }
        } catch (InvalidChoiceException | InvalidValueException e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }
    private void simpleInterest() throws InvalidValueException {
        System.out.print("Anapara (P) giriniz: ");
        double P = scanner.nextDouble();
        System.out.print("Faiz oranı (R) giriniz: ");
        double R = scanner.nextDouble();
        System.out.print("Zaman (T yıl) giriniz: ");
        double T = scanner.nextDouble();

        if(P<=0 || R<=0 || T<=0) throw new InvalidValueException("Değerler pozitif olmalı!");
        result = P * R * T / 100;
        name = "Basit Faiz";
        printResult();
        history.addRecord(name + " = " + String.format("%.2f", result));

    }
    private void currencyExchange() throws InvalidValueException , InvalidChoiceException {
        System.out.print("Döviz kuru (1 USD kaç TL): ");
        double rate = scanner.nextDouble();
        System.out.print("Miktar: ");
        double amount = scanner.nextDouble();
        System.out.print("1- TL → USD  2- USD → TL\nSeçiminiz: ");
        int sel = scanner.nextInt();

        if(rate<=0 || amount<=0) throw new InvalidValueException("Değerler pozitif olmalı!");
        if(sel==1) result = amount / rate;
        else if(sel==2) result = amount * rate;
        else throw new InvalidChoiceException("Geçersiz seçim!");

        name = "Kur Dönüşümü";
        printResult();
        history.addRecord(name + " = " + String.format("%.2f", result));

    }
}
