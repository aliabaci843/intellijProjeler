
package smartcalcprojecthatalikodbu.modules;
import smartcalcprojecthatalikodbu.base.Calculable;
import smartcalcprojecthatalikodbu.base.CalculationBase;
import smartcalcprojecthatalikodbu.exception.InvalidChoiceException;
import smartcalcprojecthatalikodbu.exception.InvalidValueException;

import java.util.Scanner;

public class HealthCalculation extends CalculationBase implements Calculable {
    private Scanner scanner = new Scanner(System.in);

    public HealthCalculation(String name, double result) {
        super(name, result);
    }

    @Override
    public void start() {
        try {
            System.out.println("\nSağlık Hesaplamaları");
            System.out.println("1- BMI\n2- BMR\n3- Su İhtiyacı\n4- Nabız Aralığı\n5- Kalori Hesabı");
            System.out.print("Seçiminiz: ");
            int choice = scanner.nextInt();

            switch(choice){
                case 1: bmi(); break;
                case 2: bmr(); break;
                case 3: waterRequirement(); break;
                case 4: heartRate(); break;
                case 5: calorieBurn(); break;
                default: throw new InvalidChoiceException("Geçersiz seçim!");
            }
        } catch (InvalidChoiceException | InvalidValueException e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }

    private void bmi() throws InvalidValueException {
        System.out.print("Kilonuzu kg giriniz: ");
        double kg = scanner.nextDouble();
        System.out.print("Boyunuzu metre cinsinden giriniz: ");
        double boy = scanner.nextDouble();
        if(kg<=0 || boy<=0) throw new InvalidValueException("Değerler pozitif olmalı!");
        result = kg / (boy*boy);
        name = "BMI";
        printResult();
    }

    private void bmr() throws InvalidValueException {
        System.out.print("Kilonuzu kg giriniz: ");
        double kg = scanner.nextDouble();
        System.out.print("Boyunuzu cm giriniz: ");
        double boy = scanner.nextDouble();
        System.out.print("Yaşınızı giriniz: ");
        int yas = scanner.nextInt();
        if(kg<=0 || boy<=0 || yas<=0) throw new InvalidValueException("Değerler pozitif olmalı!");
        result = 66 + (13.7*kg) + (5*boy) - (6.8*yas);
        name = "BMR";
        printResult();
    }

    private void waterRequirement() throws InvalidValueException {
        System.out.print("Kilonuzu kg giriniz: ");
        double kg = scanner.nextDouble();
        if(kg<=0) throw new InvalidValueException("Kilo pozitif olmalı!");
        result = kg * 0.033;
        name = "Su İhtiyacı (litre)";
        printResult();
    }

    private void heartRate() throws InvalidValueException {
        System.out.print("Yaşınızı giriniz: ");
        int yas = scanner.nextInt();
        if(yas<=0) throw new InvalidValueException("Yaş pozitif olmalı!");
        result = (220 - yas) * 0.7;
        name = "Hedef Nabız";
        printResult();
    }

    private void calorieBurn() throws InvalidValueException, InvalidChoiceException {
        System.out.print("Kilonuzu kg giriniz: ");
        double kg = scanner.nextDouble();
        if(kg<=0) throw new InvalidValueException("Kilo pozitif olmalı!");
        System.out.print("Aktivite süresi (dk): ");
        double dakika = scanner.nextDouble();
        if(dakika<=0) throw new InvalidValueException("Süre pozitif olmalı!");

        System.out.println("Aktivite tipi: 1-Yürüyüş 2-Koşu 3-Bisiklet");
        int tip = scanner.nextInt();
        switch(tip){
            case 1: result = kg * 0.05 * dakika; break;
            case 2: result = kg * 0.1 * dakika; break;
            case 3: result = kg * 0.08 * dakika; break;
            default: throw new InvalidChoiceException("Geçersiz seçim!");
        }
        name = "Harcanan Kalori";
        printResult();
    }
}
