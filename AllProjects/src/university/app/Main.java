package university.app;

import university.exception.OgrenciBulunamadi;
import university.model.DoktoraOgrencisi;
import university.model.LisansOgrencisi;
import university.model.Ogrenci;
import university.model.YuksekLisansOgrencisi;
import university.service.OgrenciYonetim;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        OgrenciYonetim yonetim = new OgrenciYonetim();
        Scanner sc = new Scanner(System.in);

        while(true){
            System.out.println("\n--- Üniversite Öğrenci Sistemi ---");
            System.out.println("1. Öğrenci Ekle");
            System.out.println("2. Öğrenci Ara");
            System.out.println("3. Tüm Öğrencileri Listele");
            System.out.println("4. Çıkış");
            System.out.print("Seçiminiz: ");
            int secim = sc.nextInt();
            sc.nextLine();

            if(secim == 1){
                System.out.println("1-Lisans, 2-Yüksek Lisans, 3-Doktora: ");
                int tip = sc.nextInt(); sc.nextLine();

                System.out.print("Ad: "); String ad = sc.nextLine();
                System.out.print("Soyad: "); String soyad = sc.nextLine();
                System.out.print("Numara: "); String numara = sc.nextLine();
                System.out.print("Bölüm: "); String bolum = sc.nextLine();

                switch (tip) {
                    case 1 -> {
                        System.out.print("Bitirme Projesi: ");
                        String proje = sc.nextLine();
                        yonetim.ogrenciEkle(new LisansOgrencisi(ad, soyad, numara, bolum, proje));
                    }
                    case 2 -> {
                        System.out.print("Tez Konusu: "); String tez = sc.nextLine();
                        System.out.print("Danışman: "); String danisman = sc.nextLine();
                        yonetim.ogrenciEkle(new YuksekLisansOgrencisi(ad, soyad, numara, bolum, tez, danisman));
                    }
                    case 3 -> {
                        System.out.print("Tez Konusu: "); String tez = sc.nextLine();
                        System.out.print("Danışman: "); String danisman = sc.nextLine();
                        System.out.print("Yeterlilik (true/false): "); boolean yeterlilik = sc.nextBoolean();
                        yonetim.ogrenciEkle(new DoktoraOgrencisi(ad, soyad, numara, bolum, tez, danisman, yeterlilik));
                    }

                }
                System.out.println(">> Öğrenci başarıyla eklendi.");
            }
            else if (secim == 2) {
                System.out.print("Aranacak Numara: ");
                String numara = sc.nextLine();
                try {
                    Ogrenci o = yonetim.ogrenciAra(numara);
                    o.printBilgi();
                } catch (OgrenciBulunamadi e) {
                    System.out.println("HATA: " + e.getMessage());
                }
            } else if (secim == 3) {
                yonetim.listele();
            } else if (secim == 4) {
                System.out.println("Çıkış yapılıyor...");
                break;
            }



        }


    }
}
