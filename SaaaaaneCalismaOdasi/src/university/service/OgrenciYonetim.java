package university.service;

import university.exception.OgrenciBulunamadi;
import university.model.Ogrenci;

import java.util.HashMap;
import java.util.LinkedList;

public class OgrenciYonetim {
    private HashMap<String, Ogrenci> ogrenciler = new HashMap<>();
    public LinkedList<String> islemGecmisi = new LinkedList<>();

    public void ogrenciEkle(Ogrenci ogrenci) {
        ogrenciler.put(ogrenci.getNumara(), ogrenci);
        islemGecmisi.add("Eklendi: " + ogrenci.getNumara());
    }

    public Ogrenci ogrenciAra(String numara) throws OgrenciBulunamadi {
        if (!ogrenciler.containsKey(numara)) {
            throw new OgrenciBulunamadi("Öğrenci bulunamadı: " + numara);
        }
        islemGecmisi.add("Arandı: " + numara);
        return ogrenciler.get(numara);
    }

    public void listele() {
        for (Ogrenci o : ogrenciler.values()) {
            o.printBilgi();
        }
    }

    public void gecmisiYazdir() {
        System.out.println("--- İşlem Geçmişi ---");
        for (String islem : islemGecmisi) {
            System.out.println(islem);
        }
    }
}
