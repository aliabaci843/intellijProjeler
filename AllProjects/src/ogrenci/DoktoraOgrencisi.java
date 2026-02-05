package ogrenci;

public class DoktoraOgrencisi  extends Ogrenci{
    private String TezKonusu;
    private String Danisman;
    private boolean yeterlilik;

    public DoktoraOgrencisi(String ad, String soyad, int numara, String bolum , String TezKonusu, String Danisman, boolean b) {
        super(ad, soyad, numara, bolum);
        this.TezKonusu = TezKonusu;
        this.Danisman = Danisman;
    }
    public String getTezKonusu() {
        return TezKonusu;
    }
    public void setTezKonusu(String tezKonusu) {
     this.TezKonusu = tezKonusu;}
    public String getDanisman() {
        return Danisman;
    }
    public void setDanisman(String danisman) {
        this.Danisman = danisman;
    }
    public boolean isYeterlilik() {
        return yeterlilik;
    }
    public void setYeterlilik(boolean yeterlilik) {
        this.yeterlilik = yeterlilik;
    }
    @Override
    public String toString() {
        String sonuc = yeterlilik ? "Geçti" : "Geçmedi" ;
        return super.toString() + "\tTez Konusu: " + TezKonusu + "\tDanışman: " + Danisman + "\tYeterlilik: " + sonuc;
    }

}

