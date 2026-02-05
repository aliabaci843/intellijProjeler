package ogrenci;

public class Main {
    public static void main(String[] args) {
        LisansOgrencisi lisans = new LisansOgrencisi("Omer", "Eskicioglu", 12345, "YazilimMuhendisligi", "Kimlik Karti Tespiti");
        YuksekLisansOgrencisi yuksek = new YuksekLisansOgrencisi("Furkan", "Akca", 54321, "Bilgisayar Muhendisligi", "Poz Tahmini", "Doc. Dr. Mehmet Fatih DEMIRAL");
        DoktoraOgrencisi doktora = new DoktoraOgrencisi("Tezcan", "Sarizeybek", 23145, "Bilgisayar Muhendisligi", "SigirHastaliklarinin Tespit Edilmesi", "Dr. Ogr. Uyesi Ferdi SARAC", false);

        System.out.println("Lisans Öğrencisi Bilgileri:");
        System.out.println(lisans);

        System.out.println("\nYüksek Lisans Öğrencisi Bilgileri:");
        System.out.println(yuksek);

        System.out.println("\nDoktora Öğrencisi Bilgileri:");
        System.out.println(doktora);


    }
}
