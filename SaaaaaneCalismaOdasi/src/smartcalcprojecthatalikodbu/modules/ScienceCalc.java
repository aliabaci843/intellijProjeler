package smartcalcprojecthatalikodbu.modules;

import smartcalcproject.base.CalcBase;
import smartcalcprojecthatalikodbu.base.Calculable;
import smartcalcprojecthatalikodbu.exception.InvalidChoiceException;
import smartcalcprojecthatalikodbu.exception.InvalidValueException;
import smartcalcprojecthatalikodbu.util.History;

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
            System.out.println("\nBilimsel Hesaplamalar:");
            System.out.println("1- Kinetik Enerji\n2- Daire Alanı\n3- Hız");
            System.out.print("Seçiminiz: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> kineticEnergy();
                case 2 -> circleArea();
                case 3 -> speed();
                default -> throw new InvalidChoiceException("Geçersiz seçim!");
            }

        } catch (InvalidChoiceException | InvalidValueException e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }

    private void kineticEnergy() throws InvalidValueException {
        System.out.print("Kütle (kg): ");
        double m = scanner.nextDouble();
        System.out.print("Hız (m/s): ");
        double v = scanner.nextDouble();

        if (m <= 0 || v <= 0)
            throw new InvalidValueException("Değerler pozitif olmalı!");

        result = 0.5 * m * v * v;
        name = "Kinetik Enerji";
        printResult();
        history.addRecord(name + " = " + String.format("%.2f", result));
    }

    private void circleArea() throws InvalidValueException {
        System.out.print("Yarıçap (r): ");
        double r = scanner.nextDouble();

        if (r <= 0)
            throw new InvalidValueException("Yarıçap pozitif olmalı!");

        result = Math.PI * r * r;
        name = "Daire Alanı";
        printResult();
        history.addRecord(name + " = " + String.format("%.2f", result));
    }

    private void speed() throws InvalidValueException {
        System.out.print("Yol (m): ");
        double yol = scanner.nextDouble();
        System.out.print("Zaman (s): ");
        double zaman = scanner.nextDouble();

        if (yol <= 0 || zaman <= 0)
            throw new InvalidValueException("Değerler pozitif olmalı!");

        result = yol / zaman;
        name = "Hız";
        printResult();
        history.addRecord(name + " = " + String.format("%.2f", result));
    }
}
