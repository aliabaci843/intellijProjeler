package UniversityBilgiSistemi;


import java.util.ArrayList;
import java.util.Scanner;

public class UniversiteSistemi {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Kisi> kisiler = new ArrayList<>();

        for (int i = 1; i <= 2; i++) {
            System.out.println("Öğrenci #" + i + " bilgilerini giriniz:");
            System.out.print("Ad: ");
            String ad = scanner.nextLine();
            System.out.print("Soyad: ");
            String soyad = scanner.nextLine();
            System.out.print("Kimlik No: ");
            String kimlik = scanner.nextLine();
            System.out.print("Numara: ");
            String numara = scanner.nextLine();
            System.out.print("Bölüm: ");
            String bolum = scanner.nextLine();
            System.out.print("Not Ortalaması: ");
            double ort = Double.parseDouble(scanner.nextLine());

            kisiler.add(new Ogrenci(ad, soyad, kimlik, numara, bolum, ort));
        }
        System.out.println("\nÖğretim Üyesi bilgilerini giriniz:");
        System.out.print("Ad: ");
        String ad = scanner.nextLine();
        System.out.print("Soyad: ");
        String soyad = scanner.nextLine();
        System.out.print("Kimlik No: ");
        String kimlik = scanner.nextLine();
        System.out.print("Unvan: ");
        String unvan = scanner.nextLine();
        System.out.print("Bölüm: ");
        String bolum = scanner.nextLine();
        System.out.print("Maaş: ");
        double maas = Double.parseDouble(scanner.nextLine());



        kisiler.add(new OgretimUyesi(ad, soyad, kimlik, unvan, bolum, maas));

        // Listeleme
        System.out.println("\nKayıtlı Kişiler:");
        for (Kisi k : kisiler) {
            k.bilgileriYazdir();
            System.out.println("---------------------");
        }

        // Arama
        System.out.println("\nAramak istediğiniz kişinin kimlik numarasını giriniz:");
        String arananKimlik = scanner.nextLine();
        boolean bulundu = false;

        for (Kisi k : kisiler) {
            if (k.getkimlikNo().equals(arananKimlik)) {
                System.out.println("\nKişi bulundu!");
                k.bilgileriYazdir();
                bulundu = true;
                break;

            }
        }
        if (!bulundu) {
            System.out.println("\nKişi bulunamadı!");
        }
    }
}
