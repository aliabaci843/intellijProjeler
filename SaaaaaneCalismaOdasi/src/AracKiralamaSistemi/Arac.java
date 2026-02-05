package AracKiralamaSistemi;

public class Arac {
    private String marka;
    private String model;
    private String plaka;
    private double gunlukKiraUcret;

    public Arac(String marka, String model, String plaka, double gunlukKiraUcret) {
        this.marka = marka;
        this.model = model;
        this.plaka = plaka;
        this.gunlukKiraUcret = gunlukKiraUcret;
    }
    public String getMarka() {
        return marka;
    }
    public void setMarka(String marka) {
        this.marka = marka;
    }
    public String getModel() {
        return model;
    }
    public void setModel(String model) {
        this.model = model;
    }
    public String getPlaka() {
        return plaka;
    }
    public void setPlaka(String plaka) {
        this.plaka = plaka;
    }
    public double getGunlukKiraUcret() {
        return gunlukKiraUcret;
    }
    void setGunlukKiraUcret(double gunlukKiraUcret) {
        this.gunlukKiraUcret = gunlukKiraUcret;
    }

    public void bilgileriYazdir() {
        System.out.println("Marka: " + marka + ", Model: " + model
                + ", Plaka: " + plaka + ", Günlük Ücret: " + gunlukKiraUcret);
    }
}
