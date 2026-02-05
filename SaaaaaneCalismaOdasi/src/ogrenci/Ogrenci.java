package ogrenci;

public class Ogrenci {
    private String ad;
    private String soyad;
    private int numara;
    private String bolum;

    public Ogrenci(String ad, String soyad, int numara, String bolum) {
        this.ad = ad;
        this.soyad = soyad;
        this.numara = numara;
        this.bolum = bolum;
    }
    public String getAd() {
        return ad;
    }
    public String getSoyad() {
        return soyad;
    }
    public int getNumara() {
        return numara;
    }
    public String getBolum() {
        return bolum;
    }
    public void setAd(String ad) {
        this.ad = ad;
    }
    public void setSoyad(String soyad) {
        this.soyad = soyad;
    }
    public void setNumara(int numara) {
        this.numara = numara;
    }
    public void setBolum(String bolum) {
        this.bolum = bolum;
    }

    public String toString() {
        return "Ad: " + ad + "\tSoyad: " + soyad + "\tNumara: " + numara + "\tBölüm: " + bolum;
    }
}
