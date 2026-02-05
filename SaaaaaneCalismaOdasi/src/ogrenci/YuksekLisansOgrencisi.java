package ogrenci;

public class YuksekLisansOgrencisi extends Ogrenci{
    private String TezKonusu;
    private String Danisman;

    public YuksekLisansOgrencisi(String ad, String soyad, int numara, String bolum, String TezKonusu, String Danisman) {
        super(ad, soyad, numara, bolum);
        this.TezKonusu = TezKonusu;
        this.Danisman = Danisman;
    }
    public String getTezKonusu() {
        return TezKonusu;
    }
    public String getDanisman() {
        return Danisman;
    }
    public void setTezKonusu(String TezKonusu) {
        this.TezKonusu = TezKonusu;
    }
    public void setDanisman(String Danisman) {
        this.Danisman = Danisman;
    }
    @Override
    public String toString() {
        return super.toString() + "\tTez Konusu: " + TezKonusu + "\tDanisman: " + Danisman ;
    }
}
