package advencedscienceproject.calculation;



import advencedscienceproject.interfacee.Calculable;

import java.util.InputMismatchException;
import java.util.Scanner;

public class PhysicsCalculation extends Calculation implements Calculable {

    public PhysicsCalculation() {
        super("Fizik Hesaplamaları");
    }

    @Override
    public String start(Scanner sc) {
        printInfo();
        System.out.println("1 - Kinetik Enerji (E = 1/2 m v^2)");
        System.out.println("2 - Potansiyel Enerji (E_p = m g h)");
        System.out.println("3 - Kuvvet (F = m * a)");
        System.out.println("4 - Basınç (P = F / A)");
        System.out.println("5 - Yoğunluk (rho = m / V)");
        System.out.println("6 - İş (W = F * d)");
        System.out.println("7 - Elektrik Gücü (P = V * I)");
        System.out.print("Seçiminiz: ");
        try {
            int secim = sc.nextInt(); sc.nextLine();
            switch (secim) {
                case 1: { // Kinetik Enerji
                    System.out.print("Kütle m (kg): "); double m = sc.nextDouble();
                    System.out.print("Hız v (m/s): "); double v = sc.nextDouble(); sc.nextLine();
                    if (m < 0) throw new IllegalArgumentException("Kütle negatif olamaz.");
                    double E = 0.5 * m * v * v;
                    return String.format("Fizik: Kinetik Enerji = %.6f J (m=%.3f, v=%.3f)", E, m, v);
                }
                case 2: { // Potansiyel Enerji
                    System.out.print("Kütle m (kg): "); double m = sc.nextDouble();
                    System.out.print("Yükseklik h (m): "); double h = sc.nextDouble();
                    System.out.print("g (m/s^2) (varsayılan 9.81 için 0 girin): "); double g = sc.nextDouble(); sc.nextLine();
                    if (m < 0) throw new IllegalArgumentException("Kütle negatif olamaz.");
                    if (g == 0) g = 9.81;
                    double Ep = m * g * h;
                    return String.format("Fizik: Potansiyel Enerji = %.6f J (m=%.3f, g=%.3f, h=%.3f)", Ep, m, g, h);
                }
                case 3: { // Kuvvet
                    System.out.print("Kütle m (kg): "); double m = sc.nextDouble();
                    System.out.print("İvme a (m/s^2): "); double a = sc.nextDouble(); sc.nextLine();
                    double F = m * a;
                    return String.format("Fizik: Kuvvet = %.6f N (m=%.3f, a=%.3f)", F, m, a);
                }
                case 4: { // Basınç
                    System.out.print("Uygulanan kuvvet F (N): "); double F = sc.nextDouble();
                    System.out.print("Alan A (m^2): "); double A = sc.nextDouble(); sc.nextLine();
                    if (A == 0) throw new IllegalArgumentException("Alan sıfır olamaz.");
                    double P = F / A;
                    return String.format("Fizik: Basınç = %.6f Pa (F=%.3f, A=%.3f)", P, F, A);
                }
                case 5: { // Yoğunluk
                    System.out.print("Kütle m (kg): "); double m = sc.nextDouble();
                    System.out.print("Hacim V (m^3): "); double V = sc.nextDouble(); sc.nextLine();
                    if (V == 0) throw new IllegalArgumentException("Hacim sıfır olamaz.");
                    double rho = m / V;
                    return String.format("Fizik: Yoğunluk = %.6f kg/m^3 (m=%.3f, V=%.3f)", rho, m, V);
                }
                case 6: { // İş
                    System.out.print("Kuvvet F (N): "); double F = sc.nextDouble();
                    System.out.print("Yer değiştirme d (m): "); double d = sc.nextDouble(); sc.nextLine();
                    double W = F * d;
                    return String.format("Fizik: İş = %.6f J (F=%.3f, d=%.3f)", W, F, d);
                }
                case 7: { // Elektrik gücü
                    System.out.print("Gerilim V (V): "); double V = sc.nextDouble();
                    System.out.print("Akım I (A): "); double I = sc.nextDouble(); sc.nextLine();
                    double P = V * I;
                    return String.format("Fizik: Elektrik Gücü = %.6f W (V=%.3f, I=%.3f)", P, V, I);
                }
                default:
                    return "Fizik: Geçersiz seçim!";
            }
        } catch (InputMismatchException ime) {
            sc.nextLine();
            return "Fizik: Geçersiz giriş (sayı bekleniyordu).";
        } catch (IllegalArgumentException iae) {
            return "Fizik: Hata - " + iae.getMessage();
        }
    }


}
