package AracKiralamaSistemi;

import java.util.ArrayList;
import java.util.Scanner;

public class AracKiralama {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Arac> araclar = new ArrayList<>();

        System.out.println("Otomobil bilgilerini giriniz:");
        System.out.print("Marka: ");
        String marka = sc.nextLine();
        System.out.print("Model: ");
        String model = sc.nextLine();
        System.out.print("Plaka: ");
        String plaka = sc.nextLine();
        System.out.print("Günlük Ücret: ");
        double ucret = Double.parseDouble(sc.nextLine());
        System.out.print("Kapı Sayısı: ");
        int kapi = Integer.parseInt(sc.nextLine());
        araclar.add(new Otomobil(marka, model, plaka, ucret, kapi));

        System.out.println("Kamyonet bilgilerini giriniz:");
        System.out.print("Marka: ");
        String marka2 = sc.nextLine();
        System.out.print("Model: ");
        String model2 = sc.nextLine();
        System.out.print("Plaka: ");
        String plaka2 = sc.nextLine();
        System.out.println("Günlül ücret:");
        double ucret2 = Double.parseDouble(sc.nextLine());
        System.out.println("Taşıma kapasitesi(kg): ");
        double ucret3 = Double.parseDouble(sc.nextLine());
        araclar.add(new Kamyonet(marka2, model2, plaka2, ucret2, ucret3));

        System.out.println("\nkayıtlı  araçlar:");
        for (Arac arac : araclar) {
            arac.bilgileriYazdir();
            System.out.println("--------------------");
        }

        System.out.println("\nKiralamak istediğiniz aracın plakasını girin:");
        String arananPlaka = sc.nextLine();

        boolean bulundu = false;
        for (Arac arac : araclar) {
            if (arac.getPlaka().equals(arananPlaka)) {
                System.out.println("\nAraç bulundu!");
                arac.bilgileriYazdir();
                System.out.println("Günlük Kira Ücreti: " + arac.getGunlukKiraUcret() + " TL");
                bulundu = true;
                break;
            }
        }
        if (!bulundu) {
            System.out.println("Araç bulunamadı.");
        }


    }
}
