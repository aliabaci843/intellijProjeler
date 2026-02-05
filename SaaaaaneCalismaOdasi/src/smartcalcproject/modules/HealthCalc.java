package smartcalcproject.modules;

import smartcalcproject.base.CalcBase;
import smartcalcproject.base.Calculable;
import smartcalcproject.exception.InvalidChoiceException;
import smartcalcproject.exception.InvalidValueException;
import smartcalcproject.util.History;

import java.util.Scanner;

public class HealthCalc extends CalcBase implements Calculable {

    private Scanner scanner = new Scanner(System.in);
    private History<String> history;

    public HealthCalc(History<String> history) {
        this.history = history;
    }


    @Override
    public void start() {
        try {
            System.out.println("\nSağlık Hesaplamaları");
            System.out.println("1- BMI\n2- Su İhtiyacı\n3- Nabız Aralığı");
            System.out.print("Seçiminiz: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    bmi(); break;
                case 2:
                    waterRequirement(); break;
                case 3:
                    heartRate(); break;
                default:
                    throw new InvalidChoiceException("Geçersiz seçim!");
            }
        } catch (InvalidChoiceException | InvalidValueException e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }

    private void bmi() throws  InvalidValueException {
        System.out.print("Kilonuzu kg giriniz: ");
        double kg = scanner.nextDouble();
        System.out.print("Boyunuzu metre cinsinden giriniz: ");
        double boy = scanner.nextDouble();
        if(kg<=0 || boy<=0) throw new InvalidValueException("Değerler pozitif olmalı!");
        result = kg / (boy*boy);
        name = "BMI";
        printResult();
        history.addRecord(name + " = " + String.format("%.2f", result));

    }
    private void waterRequirement() throws InvalidValueException {

        System.out.print("Kilonuzu kg giriniz: ");
        double kg = scanner.nextDouble();
        if(kg<=0) throw new InvalidValueException("Kilo pozitif olmalı!");
        result = kg * 0.033;
        name = "Su İhtiyacı (litre)";
        printResult();
        history.addRecord(name + " = " + String.format("%.2f", result));
    }
    private void heartRate() throws InvalidValueException {
        System.out.print("Yaşınızı giriniz: ");
        int yas = scanner.nextInt();
        if(yas<=0) throw new InvalidValueException("Yaş pozitif olmalı!");
        result = (220 - yas) * 0.7;
        name = "Hedef Nabız";
        printResult();
        history.addRecord(name + " = " + String.format("%.2f", result));

    }

}

