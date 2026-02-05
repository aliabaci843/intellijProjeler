package university.model;

public abstract class Ogrenci {
    private String ad;
    private String soyad;
    private String numara;
    private String bolum;

    public Ogrenci(String ad, String soyad, String numara, String bolum) {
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
    public String getNumara() {
        return numara;
    }
    public String getBolum() {
        return bolum;
    }
    public abstract void printBilgi();
}
