package scienceproject.Sirket;

public class Calisan {

    private String ad;
    private String soyad;
    private String departman;

    public Calisan(String ad, String soyad, String departman) {
        this.ad = ad;
        this.soyad = soyad;
        this.departman = departman;
    }
    public String getAd() {
        return ad;
    }
    public String getSoyad() {
        return soyad;
    }
    public String getDepartman() {
        return departman;
    }
    void setAd(String ad) {
        this.ad = ad;
    }
    void setSoyad(String soyad) {
        this.soyad = soyad;
    }
    void setDepartman(String departman) {
        this.departman = departman;
    }
}
