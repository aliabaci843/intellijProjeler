package AracKiralamaSistemi;

public class Otomobil extends Arac {

    private int KapiSayisi;

    public Otomobil(String marka, String model, String plaka, double gunlukKiraUcret, int KapiSayisi) {
        super(marka, model, plaka, gunlukKiraUcret);
        this.KapiSayisi = KapiSayisi;
    }
    public int getKapiSayisi() {
        return KapiSayisi;
    }
    public void setKapiSayisi(int kapiSayisi) {
        this.KapiSayisi = kapiSayisi;
    }

    @Override
    public void bilgileriYazdir() {
        super.bilgileriYazdir();
        System.out.println("Kapı sayisi: " + KapiSayisi);
    }
}

