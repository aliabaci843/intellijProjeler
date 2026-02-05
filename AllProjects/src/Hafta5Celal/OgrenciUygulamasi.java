package Hafta5Celal;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Scanner;

class OgrenciUygulamasi {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Öğrencileri tutacak LinkedList
        LinkedList<HashMap<String, String>> ogrenciler = new LinkedList<>();

        // 3 öğrenci bilgisi alınıyor
        for (int i = 1; i <= 3; i++) {
            System.out.println("Öğrenci #" + i + " bilgilerini girin:");
            HashMap<String, String> ogrenci = new HashMap<>();

            System.out.print("Ad: ");
            ogrenci.put("ad", scanner.nextLine());

            System.out.print("Soyad: ");
            ogrenci.put("soyad", scanner.nextLine());

            System.out.print("Vize Notu: ");
            ogrenci.put("vize", scanner.nextLine());

            System.out.print("Final Notu: ");
            ogrenci.put("final", scanner.nextLine());

            ogrenciler.add(ogrenci);
        }

        // Öğrencileri listeleme
        System.out.println("\nÖğrenci Listesi:");
        for (HashMap<String, String> ogr : ogrenciler) {
            System.out.println("Ad: " + ogr.get("ad") + ", Soyad: " + ogr.get("soyad")
                    + ", Vize: " + ogr.get("vize") + ", Final: " + ogr.get("final"));
        }

        // Aranacak öğrenciyi alma
        System.out.println("\nBulmak istediginiz ogrenci");
        System.out.print("Ad: ");
        String arananAd = scanner.nextLine();
        System.out.print("Soyad: ");
        String arananSoyad = scanner.nextLine();

        // Öğrenciyi arama
        boolean bulundu = false;
        for (HashMap<String, String> ogr : ogrenciler) {
            if (ogr.get("ad").equalsIgnoreCase(arananAd)
                    && ogr.get("soyad").equalsIgnoreCase(arananSoyad)) {
                System.out.println("\nBulunan öğrenci:");
                System.out.println("Ad: " + ogr.get("ad") + ", Soyad: " + ogr.get("soyad")
                        + ", Vize: " + ogr.get("vize") + ", Final: " + ogr.get("final"));
                bulundu = true;
                break;
            }
        }

        if (!bulundu) {
            System.out.println("\nÖğrenci bulunamadı");
        }
    }
}
