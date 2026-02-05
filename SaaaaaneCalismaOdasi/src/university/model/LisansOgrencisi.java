package university.model;

public class LisansOgrencisi extends Ogrenci {

    private String bitirmeProjesi;
    public LisansOgrencisi(String ad, String soyad, String numara, String bolum, String bitirmeProjesi) {
        super(ad, soyad, numara, bolum);
        this.bitirmeProjesi = bitirmeProjesi;

    }

    public String getBitirmeProjesi() {
        return bitirmeProjesi;
    }

    @Override
    public void printBilgi() {
        System.out.println( "Lisans Öğrencisi -> " + "Ad: " + getAd() + ", Soyad: " + getSoyad() + ", Numara: " + getNumara() +
                ", Bölüm: " + getBolum() +
                ", Bitirme Projesi: " + bitirmeProjesi);

    }
}
