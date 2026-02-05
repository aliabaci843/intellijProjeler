package scienceproject.calculation;

import scienceproject.interfacee.Calculable;

import java.util.Scanner;

public class PhysicsCalculation extends Calculation implements Calculable {

    public PhysicsCalculation() {
        super("Fizik Hesaplamaları");
    }

    @Override
    public void start() {
        Scanner sc = new Scanner(System.in);
        System.out.println("1 - Kinetik Enerji (E = 1/2 m v^2)");
        System.out.println("2 - Kuvvet Hesabı (F = m * a)");
        System.out.println("3 - Yoğunluk Hesabı (ρ = m / V)");
        System.out.print("Seçiminiz: ");
        int secim = sc.nextInt();

        switch (secim) {
            case 1:
                System.out.print("Kütle (kg): ");
                double m = sc.nextDouble();
                System.out.print("Hız (m/s): ");
                double v = sc.nextDouble();
                System.out.println("Kinetik Enerji = " + (0.5 * m * v * v) + " J");
                break;
            case 2:
                System.out.print("Kütle (kg): ");
                m = sc.nextDouble();
                System.out.print("İvme (m/s^2): ");
                double a = sc.nextDouble();
                System.out.println("Kuvvet = " + (m * a) + " N");
                break;
            case 3:
                System.out.print("Kütle (kg): ");
                m = sc.nextDouble();
                System.out.print("Hacim (m^3): ");
                double V = sc.nextDouble();
                System.out.println("Yoğunluk = " + (m / V) + " kg/m^3");
                break;
            default:
                System.out.println("Geçersiz seçim!");
        }
    }

    @Override
    public double Calculate() {
        return 0; // kullanılmadı
    }
}
