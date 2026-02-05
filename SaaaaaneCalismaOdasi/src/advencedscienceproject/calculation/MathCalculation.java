package advencedscienceproject.calculation;

import advencedscienceproject.interfacee.Calculable;

import java.math.BigInteger;
import java.util.InputMismatchException;
import java.util.Scanner;

public class MathCalculation extends Calculation implements Calculable {

    public MathCalculation() {
        super("Matematik Hesaplamaları");
    }

    @Override
    public String start(Scanner sc) {
        printInfo();
        System.out.println("1 - Daire Alanı (A = pi * r^2)");
        System.out.println("2 - Dikdörtgen Alanı (A = a * b)");
        System.out.println("3 - Üçgen Alanı (Heron formülü)");
        System.out.println("4 - İkinci Dereceden Denklem Kökleri (Δ yöntemi)");
        System.out.println("5 - Logaritma (log10)");
        System.out.println("6 - Faktöriyel (n!)");
        System.out.print("Seçiminiz: ");

        try {
            int secim = sc.nextInt(); sc.nextLine();
            switch (secim) {
                case 1: {
                    System.out.print("Yarıçap : r "); double r = sc.nextDouble(); sc.nextLine();
                    if (r < 0) throw new IllegalArgumentException("Yarıçap negatif olamaz.");
                    double area = Math.PI * r * r;
                    return String.format("Matematik: Daire alanı = %.6f (r=%.3f)", area, r);
                }
                case 2: {
                    System.out.print("Kısa kenar a: "); double a = sc.nextDouble();
                    System.out.print("Uzun kenar b: "); double b = sc.nextDouble(); sc.nextLine();
                    double area = a * b;
                    return String.format("Matematik: Dikdörtgen alanı = %.6f (a=%.3f, b=%.3f)", area, a, b);
                }
                case 3: {
                    System.out.print("Kenar a: "); double a = sc.nextDouble();
                    System.out.print("Kenar b: "); double b = sc.nextDouble();
                    System.out.print("Kenar c: "); double c = sc.nextDouble(); sc.nextLine();
                    double s = (a + b + c) / 2.0;
                    double inside = s * (s - a) * (s - b) * (s - c);
                    if (inside < 0) throw new IllegalArgumentException("Geçersiz kenarlar; üçgen oluşturulamaz.");
                    double area = Math.sqrt(inside);
                    return String.format("Matematik: Üçgen alanı (Heron) = %.6f (a=%.3f,b=%.3f,c=%.3f)", area, a, b, c);
                }
                case 4: { // İkinci dereceden denklem
                    System.out.print("a: "); double a = sc.nextDouble();
                    System.out.print("b: "); double b = sc.nextDouble();
                    System.out.print("c: "); double c = sc.nextDouble(); sc.nextLine();
                    if (a == 0) throw new IllegalArgumentException("a = 0 ise ikinci dereceden denklem değil.");
                    double delta = b * b - 4 * a * c;
                    if (delta > 0) {
                        double x1 = (-b - Math.sqrt(delta)) / (2 * a);
                        double x2 = (-b + Math.sqrt(delta)) / (2 * a);
                        return String.format("Matematik: Delta = %.6f; İki gerçek kök: x1=%.6f, x2=%.6f", delta, x1, x2);
                    } else if (delta == 0) {
                        double x = -b / (2 * a);
                        return String.format("Matematik: Delta = 0; Çakışık kök: x=%.6f", x);
                    } else {
                        // Karmaşık kökler
                        double real = -b / (2 * a);
                        double imag = Math.sqrt(-delta) / (2 * a);
                        return String.format("Matematik: Delta = %.6f; Karmaşık kökler: x1=%.6f - %.6fi, x2=%.6f + %.6fi",
                                delta, real, imag, real, imag);
                    }
                }
                case 5: {
                    System.out.print("Sayı x (>0): "); double x = sc.nextDouble(); sc.nextLine();
                    if (x <= 0) throw new IllegalArgumentException("Logaritma için x > 0 olmalı.");
                    double res = Math.log10(x);
                    return String.format("Matematik: log10(%.6f) = %.6f", x, res);
                }
                case 6: {
                    System.out.print("n (int, >=0, küçük tam sayı önerilir): ");
                    int n = sc.nextInt(); sc.nextLine();
                    if (n < 0) throw new IllegalArgumentException("Faktöriyel negatif tanımsızdır.");
                    BigInteger fact = factorialBig(n);
                    return String.format("Matematik: %d! = %s", n, fact.toString());
                }
                default:
                    return "Matematik: Geçersiz seçim!";
            }
        } catch (InputMismatchException ime) {
            sc.nextLine();
            return "Matematik: Geçersiz giriş (sayı bekleniyordu).";
        } catch (IllegalArgumentException iae) {
            return "Matematik: Hata - " + iae.getMessage();
        }
    }

    private BigInteger factorialBig(int n) {
        BigInteger res = BigInteger.ONE;
        for (int i = 2; i <= n; i++) res = res.multiply(BigInteger.valueOf(i));
        return res;
    }
}
