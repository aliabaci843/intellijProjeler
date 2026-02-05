package UniversityBilgiSistemi;

public class Kisi {
    private String ad;
    private String soyad;
    private String kimlikNo;

    public Kisi(String ad, String soyad, String kimlikNo) {
        this.ad = ad;
        this.soyad = soyad;
        this.kimlikNo = kimlikNo;
    }
    public String getAd() {
        return ad;
    }
    public void setAd(String ad) {
        this.ad = ad;
    }
    public String getSoyad() {
        return soyad;
    }
    public void setSoyad(String soyad) {
        this.soyad = soyad;
    }
    public String getkimlikNo() {
        return kimlikNo;
    }
    public void setKimlikNo(String kimlikNo) {
        this.kimlikNo = kimlikNo;
    }
    public void bilgileriYazdir() {
        System.out.println("ad: " +  ad + "soyad: " + soyad + "kimlikNo: " + kimlikNo);
    }
}
