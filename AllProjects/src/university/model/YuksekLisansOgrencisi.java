package university.model;

public class YuksekLisansOgrencisi extends Ogrenci {
    private String tezKonusu;
    private String danisman;

    public YuksekLisansOgrencisi(String ad, String soyad, String numara, String bolum, String tezKonusu, String danisman ) {
        super(ad, soyad, numara, bolum);
        this.tezKonusu = tezKonusu;}
    public String getTezKonusu() {
        return tezKonusu;
    }
    public String getDanisman() {
        return danisman;
    }

    @Override
    public void printBilgi() {
        System.out.println( " Yüksek Lisans Öğrencisi -> " + "Ad: " + getAd() + ", Soyad: " + getSoyad() + ", Numara: " + getNumara() +
                ", Bölüm: " + getBolum() + ", Tez Konusu: " + tezKonusu+ ", Danışman: " + danisman);
    }
}
