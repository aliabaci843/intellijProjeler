package ogrenci;

public class LisansOgrencisi extends Ogrenci{

    private String bitirmeProjesi;


    public LisansOgrencisi(String ad, String soyad, int numara, String bolum, String bitirmeProjesi) {
        super(ad, soyad, numara, bolum);
        this.bitirmeProjesi = bitirmeProjesi;
    }

    public LisansOgrencisi(String ad, String soyad, int numara, String bolum) {
        super(ad, soyad, numara, bolum);
    }

    public String getBitirmeProjesi() {
        return bitirmeProjesi;
    }

    public void setBitirmeProjesi(String bitirmeProjesi) {
        this.bitirmeProjesi = bitirmeProjesi;
    }
    @Override
    public String toString() {

        return super.toString() + "\tBitirmeProjesi: " + bitirmeProjesi ;
    }
}
