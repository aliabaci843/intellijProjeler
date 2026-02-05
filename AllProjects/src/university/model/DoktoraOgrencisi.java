package university.model;

public class DoktoraOgrencisi extends Ogrenci {

    private String tezKonusu;
    private String danisman;
    private boolean yeterlilik;
    public DoktoraOgrencisi(String ad, String soyad, String numara, String bolum,String tezKonusu,  String danisman, boolean yeterlilik) {
        super(ad, soyad, numara, bolum);
        this.tezKonusu = tezKonusu;
        this.danisman = danisman;
        this.yeterlilik = yeterlilik;
    }
    public String getTezKonusu() {
        return tezKonusu;
    }
    public String getDanisman() {
        return danisman;
    }
    public boolean isYeterlilik() {
        return yeterlilik;
    }

    @Override
    public void printBilgi() {
        System.out.println( "Doktora Öğrencisi -> " + "Ad: " + getAd() + ", Soyad: " + getSoyad() + ", Numara: " + getNumara() +
                ", Bölüm: " + getBolum() + ", Tez Konusu: " + tezKonusu+ ", Danışman: " + danisman + ", Tez Konusu: " + tezKonusu
         + "Yeterlilik: " + (yeterlilik ? "Geçti" : "Geçmedi"));

    }
}
