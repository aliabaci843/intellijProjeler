package advencedscienceproject.calculation;

import advencedscienceproject.interfacee.Calculable;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ChemistryCalculation extends Calculation implements Calculable {
    private static final double R = 0.082057; // L·atm/(mol·K)

    public ChemistryCalculation() {
        super("Kimya Hesaplamaları");
    }

    @Override
    public String start(Scanner sc) {
        printInfo();
        System.out.println("1 - Mol sayısı (n = m / M)");
        System.out.println("2 - Konsantrasyon (C = n / V)");
        System.out.println("3 - pH Hesabı (pH = -log10[H+])");
        System.out.println("4 - Kütle yüzdesi (%m = m_çözünen / m_çözelti *100)");
        System.out.println("5 - Gaz Yasası (PV = nRT) - hangi bilinmeyeni istersin?");
        System.out.println("6 - Nötralizasyon (n1V1 = n2V2) - hangi bilinmeyeni istersin?");
        System.out.print("Seçiminiz: ");

        try {
            int secim = sc.nextInt(); sc.nextLine();
            switch (secim) {
                case 1: {
                    System.out.print("Kütle m (g): "); double m = sc.nextDouble();
                    System.out.print("Mol kütlesi M (g/mol): "); double M = sc.nextDouble(); sc.nextLine();
                    if (M == 0) throw new IllegalArgumentException("Mol kütlesi sıfır olamaz.");
                    double n = m / M;
                    return String.format("Kimya: Mol sayısı = %.6f mol (m=%.3f g, M=%.3f g/mol)", n, m, M);
                }
                case 2: {
                    System.out.print("Mol sayısı n (mol): "); double n = sc.nextDouble();
                    System.out.print("Hacim V (L): "); double V = sc.nextDouble(); sc.nextLine();
                    if (V == 0) throw new IllegalArgumentException("Hacim sıfır olamaz.");
                    double C = n / V;
                    return String.format("Kimya: Konsantrasyon = %.6f mol/L (n=%.3f, V=%.3f L)", C, n, V);
                }
                case 3: {
                    System.out.print("[H+] (mol/L): "); double H = sc.nextDouble(); sc.nextLine();
                    if (H <= 0) throw new IllegalArgumentException("[H+] pozitif olmalı.");
                    double pH = -Math.log10(H);
                    return String.format("Kimya: pH = %.6f ([H+]=%.6g)", pH, H);
                }
                case 4: {
                    System.out.print("Çözünen kütlesi m_çözünen (g): "); double mSolute = sc.nextDouble();
                    System.out.print("Çözelti toplam kütlesi m_çözelti (g): "); double mSolution = sc.nextDouble(); sc.nextLine();
                    if (mSolution == 0) throw new IllegalArgumentException("Çözelti kütlesi sıfır olamaz.");
                    double percent = (mSolute / mSolution) * 100.0;
                    return String.format("Kimya: Kütle yüzdesi = %.6f%% (m_solute=%.3f g, m_solution=%.3f g)", percent, mSolute, mSolution);
                }
                case 5: { // Gaz yasası - kullanıcı hangi bilinmeyeni istediğine karar verir
                    System.out.println("Hangi bilinmeyeni bulmak istersiniz? (P/V/n/T)");
                    String target = sc.nextLine().trim().toUpperCase();
                    switch (target) {
                        case "P": {
                            System.out.print("n (mol): "); double n = sc.nextDouble();
                            System.out.print("T (K): "); double T = sc.nextDouble();
                            System.out.print("V (L): "); double V = sc.nextDouble(); sc.nextLine();
                            if (V == 0) throw new IllegalArgumentException("Hacim sıfır olamaz.");
                            double P = (n * R * T) / V;
                            return String.format("Kimya: P = %.6f atm (n=%.3f, T=%.3f K, V=%.3f L)", P, n, T, V);
                        }
                        case "V": {
                            System.out.print("n (mol): "); double n = sc.nextDouble();
                            System.out.print("T (K): "); double T = sc.nextDouble();
                            System.out.print("P (atm): "); double P = sc.nextDouble(); sc.nextLine();
                            if (P == 0) throw new IllegalArgumentException("Basınç sıfır olamaz.");
                            double V = (n * R * T) / P;
                            return String.format("Kimya: V = %.6f L (n=%.3f, T=%.3f K, P=%.3f atm)", V, n, T, P);
                        }
                        case "N": case "N0": case "N?" : case "n": {
                            System.out.print("P (atm): "); double P = sc.nextDouble();
                            System.out.print("V (L): "); double V = sc.nextDouble();
                            System.out.print("T (K): "); double T = sc.nextDouble(); sc.nextLine();
                            if (R == 0) throw new IllegalArgumentException("R sıfır olamaz (sabit).");
                            double n = (P * V) / (R * T);
                            return String.format("Kimya: n = %.6f mol (P=%.3f atm, V=%.3f L, T=%.3f K)", n, P, V, T);
                        }
                        case "T": {
                            System.out.print("P (atm): "); double P = sc.nextDouble();
                            System.out.print("V (L): "); double V = sc.nextDouble();
                            System.out.print("n (mol): "); double n = sc.nextDouble(); sc.nextLine();
                            if (n == 0) throw new IllegalArgumentException("mol sayısı sıfır olamaz.");
                            double T = (P * V) / (n * R);
                            return String.format("Kimya: T = %.6f K (P=%.3f atm, V=%.3f L, n=%.3f mol)", T, P, V, n);
                        }
                        default:
                            return "Kimya: Geçersiz hedef seçim!";
                    }
                }
                case 6: { // n1V1 = n2V2
                    System.out.println("Hangi bilinmeyeni bulmak istiyorsunuz? (n1, V1, n2, V2)");
                    String target = sc.nextLine().trim().toLowerCase();
                    switch (target) {
                        case "v2": {
                            System.out.print("n1 (mol/L): "); double n1 = sc.nextDouble();
                            System.out.print("V1 (L): "); double V1 = sc.nextDouble();
                            System.out.print("n2 (mol/L): "); double n2 = sc.nextDouble(); sc.nextLine();
                            if (n2 == 0) throw new IllegalArgumentException("n2 sıfır olamaz.");
                            double V2 = (n1 * V1) / n2;
                            return String.format("Kimya: V2 = %.6f L (n1=%.3f, V1=%.3f, n2=%.3f)", V2, n1, V1, n2);
                        }
                        case "n2": {
                            System.out.print("n1 (mol/L): "); double n1 = sc.nextDouble();
                            System.out.print("V1 (L): "); double V1 = sc.nextDouble();
                            System.out.print("V2 (L): "); double V2 = sc.nextDouble(); sc.nextLine();
                            if (V2 == 0) throw new IllegalArgumentException("V2 sıfır olamaz.");
                            double n2 = (n1 * V1) / V2;
                            return String.format("Kimya: n2 = %.6f mol/L (n1=%.3f, V1=%.3f, V2=%.3f)", n2, n1, V1, V2);
                        }
                        case "v1": {
                            System.out.print("n1 (mol/L): "); double n1 = sc.nextDouble();
                            System.out.print("n2 (mol/L): "); double n2 = sc.nextDouble();
                            System.out.print("V2 (L): "); double V2 = sc.nextDouble(); sc.nextLine();
                            if (n2 == 0) throw new IllegalArgumentException("n2 sıfır olamaz.");
                            double V1 = (n2 * V2) / n1;
                            return String.format("Kimya: V1 = %.6f L (n1=%.3f, n2=%.3f, V2=%.3f)", V1, n1, n2, V2);
                        }
                        case "n1": {
                            System.out.print("V1 (L): "); double V1 = sc.nextDouble();
                            System.out.print("n2 (mol/L): "); double n2 = sc.nextDouble();
                            System.out.print("V2 (L): "); double V2 = sc.nextDouble(); sc.nextLine();
                            if (V1 == 0) throw new IllegalArgumentException("V1 sıfır olamaz.");
                            double n1 = (n2 * V2) / V1;
                            return String.format("Kimya: n1 = %.6f mol/L (V1=%.3f, n2=%.3f, V2=%.3f)", n1, V1, n2, V2);
                        }
                        default:
                            return "Kimya: Geçersiz hedef seçim!";
                    }
                }
                default:
                    return "Kimya: Geçersiz seçim!";
            }
        } catch (InputMismatchException ime) {
            sc.nextLine();
            return "Kimya: Geçersiz giriş (sayı bekleniyordu).";
        } catch (IllegalArgumentException iae) {
            return "Kimya: Hata - " + iae.getMessage();
        }
    }
}
