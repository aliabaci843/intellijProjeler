package scienceproject.calculation;

import scienceproject.interfacee.Calculable;

import java.util.Scanner;

public class MathCalculation extends Calculation implements Calculable {
    public MathCalculation() {
        super("Matematik Hesaplamaları");
    }



    @Override
    public void start() {
        Scanner sc = new Scanner(System.in);
        System.out.println("1 - Daire Alanı (πr^2)");
        System.out.println("2 - Dikdörtgen Alanı (a*b)");
        System.out.println("3 - Logaritma Hesabı (log10)");
        System.out.print("Seçiminiz: ");
        int secim = sc.nextInt();
        switch (secim) {
            case 1:
                System.out.println("Yarıçap giriniz(cm): ");
                double r = sc.nextDouble();
                double a = Math.pow(r, 2);
                System.out.println("Dairenin alanı: " + Math.PI*a + " cm^2");
                break;
                case 2:
                    System.out.println("ilk kenarı giriniz(m): ");
                    double n = sc.nextDouble();
                    System.out.println("İkinci kenarı giriniz(m): ");
                    double m = sc.nextDouble();
                    System.out.println("Alan:  "+ (m*n) + " m^2");
                    break;
                    case 3:
                        System.out.println("sayıyı giriniz: ");
                        double x = sc.nextDouble();
                        System.out.println("Logarit:  " + Math.log(x));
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
