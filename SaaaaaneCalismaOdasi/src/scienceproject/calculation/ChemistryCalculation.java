package scienceproject.calculation;

import scienceproject.interfacee.Calculable;

import java.util.Scanner;

public class ChemistryCalculation extends Calculation implements Calculable {
    public ChemistryCalculation() {
        super("Kimya hesaplamaları");

    }

    @Override
    public void start() {
        Scanner sc = new Scanner(System.in);
        System.out.println("1- Mol Sayısı (n = m / M)");
        System.out.println("2 -Konsantrasyon (C = n / V)" );
        System.out.println("3 - pH Hesabı (pH = -log[H+])");
        int choice = sc.nextInt();
        switch (choice) {
            case 1:
                System.out.println("Kütle giriniz(g): ");
                double m = sc.nextDouble();
                System.out.println("Mol kütlesi (g/mol): ");
                double M = sc.nextDouble();
                System.out.println("Mol sayısı = " + (m/M) + "  mol");
                break;
            case 2:
                    System.out.println("Mol sayısı : ");
                    double n = sc.nextDouble();
                    System.out.println("Hacim(L) : ");
                    double V = sc.nextDouble();
                    System.out.println("Konsantrasyon" + ( n / V) + "  mol/L");
                    break;
            case 3:
                        System.out.println("[H+] konsantrasyonu: ");
                        double H = sc.nextDouble();
                        double pH = Math.log(H);
                        System.out.println("pH = " + pH);
                        break;
            default:
                            System.out.println("Geçersiz seçim!");

        }

    }

    @Override
    public double Calculate() {
        return 0;
    }
}
