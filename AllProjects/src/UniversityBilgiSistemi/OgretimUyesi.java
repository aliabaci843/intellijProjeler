package UniversityBilgiSistemi;

public class OgretimUyesi extends Kisi{

    private String unvan;
    private String bolum;
    private double maas;


    public OgretimUyesi(String ad, String soyad, String kimlikNo, String unvan, String bolum, double maas) {
        super(ad, soyad, kimlikNo);
        this.unvan = unvan;
        this.bolum = bolum;
        this.maas = maas;
    }
    public String getUnvan() {
        return unvan;
    }
    public void setUnvan(String unvan) {
        this.unvan = unvan;
    }
    public String getBolum() {
        return bolum;
    }
    public void setBolum(String bolum) {
        this.bolum = bolum;
    }
    public double getMaas() {
        return maas;
    }
    public void setMaas(double maas) {
        this.maas = maas;
    }

    @Override
    public void bilgileriYazdir() {
        super.bilgileriYazdir();
        System.out.println("Unvan: " + unvan + "Bölüm: " + bolum + "Maaş: " + maas);
    }
}
