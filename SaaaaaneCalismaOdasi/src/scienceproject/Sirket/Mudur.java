package scienceproject.Sirket;



public class Mudur  extends Calisan {


    private int ekipsayisi;

    public Mudur(String ad, String soyad, String departman, int ekipsayisi) {
        super(ad, soyad, departman);
        this.ekipsayisi = ekipsayisi;
    }
    public int getEkipsayisi() {
        return ekipsayisi;
    }
    public void setEkipsayisi(int ekipsayisi) {
        this.ekipsayisi = ekipsayisi;
    }
    public void bilgileriYazdir() {
        System.out.println("Mudur -> Ad: " + getAd() + " " + getSoyad()
                + ", Departman: " + getDepartman()
                + ", Yönettiği Ekip Sayısı: " + ekipsayisi);
    }
}
