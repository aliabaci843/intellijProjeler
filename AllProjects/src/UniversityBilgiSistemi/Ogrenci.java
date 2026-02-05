package UniversityBilgiSistemi;

public class Ogrenci extends Kisi {
    private String numara;
    private String bolum;
    private double notOrtalamasi;


    public Ogrenci(String ad, String soyad, String kimlikNo, String numara, String bolum, double notOrtalamasi) {
        super(ad, soyad, kimlikNo);
        this.numara = numara;
        this.bolum = bolum;
        this.notOrtalamasi = notOrtalamasi;
    }


    public String getNumara() {
        return numara;
    }
    public String getBolum() {
        return bolum;
    }
    public double getNotOrtalamasi() {
        return notOrtalamasi;
    }
    void setNumara(String numara) {
        this.numara = numara;
    }
    void setBolum(String bolum) {
        this.bolum = bolum;
    }
    void setNotOrtalamasi(double notOrtalamasi) {
        this.notOrtalamasi = notOrtalamasi;
    }

    @Override
    public void bilgileriYazdir() {
        super.bilgileriYazdir();
        System.out.println("Numara: " + numara + "Bölüm: " + bolum + "Notortalamasi: " + notOrtalamasi);
    }
}
