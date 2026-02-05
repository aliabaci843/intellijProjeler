package smartcalcproject.modules;

import smartcalcproject.base.CalcBase;
import smartcalcproject.base.Calculable;
import smartcalcproject.exception.InvalidChoiceException;
import smartcalcproject.exception.InvalidValueException;
import smartcalcproject.util.History;

import java.util.Scanner;

public class ScienceCalc extends CalcBase implements Calculable {
    private Scanner scanner = new Scanner(System.in);

    private History<String> history;

    public ScienceCalc(History<String> history) {
        this.history = history;
    }

    @Override
    public void start() {
        try {
            System.out.println("\nBilim Hesaplamalar");
            System.out.println("1- Daire Alanı\n2- Hız Hesabı");
            System.out.print("Seçiminiz: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    circleArea(); break;
                case 2:
                   speed(); break;
                default:
                    throw new InvalidChoiceException("Geçersiz seçim!");
            }
        } catch (InvalidChoiceException | InvalidValueException e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }
    private void circleArea() throws InvalidValueException {
        System.out.println("Yarıçap girin: ");
        double radius = scanner.nextDouble();
        if (radius <= 0)throw new InvalidValueException("radius pozitif olmalı.");
         result = Math.PI * radius * radius;
        name = "Daire Alanı";
        printResult();
        history.addRecord(name + " = " + String.format("%.2f", result));

    }
    private void speed() throws InvalidValueException {
        System.out.println("Yol girin(km) : ");
        double yol = scanner.nextDouble();
        System.out.println("Zaman girin(saat) : ");
        double zaman = scanner.nextDouble();
        if(yol <= 0 || zaman <= 0) throw new InvalidValueException("yol  ve zaman pozitif girin.");
        result = yol / zaman;
        name = "Hız hesabı(km/h)";
        printResult();
        history.addRecord(name + " = " + String.format("%.2f", result));

    }



}

