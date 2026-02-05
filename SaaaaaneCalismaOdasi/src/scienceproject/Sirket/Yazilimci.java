package scienceproject.Sirket;



public class Yazilimci  extends  Calisan {

    private String diller ;

    public Yazilimci(String ad, String soyad, String departman, String diller) {
        super(ad, soyad, departman);
        this.diller = diller;
    }
    public String getDiller() {
        return diller;
    }
    void setDiller(String diller) {
        this.diller = diller;
    }

    public void bilgileriYazdir() {
        System.out.println("Yazilimci -> Ad: " + getAd() + " " + getSoyad()
                + ", Departman: " + getDepartman()
                + ", Bildigi Diller: " + diller);
    }

}
