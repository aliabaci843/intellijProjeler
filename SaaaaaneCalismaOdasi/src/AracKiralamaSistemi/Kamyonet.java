package AracKiralamaSistemi;

public class Kamyonet extends Arac {
    private double tasimaKapasitesi;

    public Kamyonet(String marka, String model, String plaka, double gunlukKiraUcret, double tasimaKapasitesi) {
        super(marka, model, plaka, gunlukKiraUcret);
        this.tasimaKapasitesi = tasimaKapasitesi;
    }
    public double getTasimaKapasitesi() {
        return tasimaKapasitesi;
    }
    public void setTasimaKapasitesi(double kapasitesi) {
        tasimaKapasitesi = kapasitesi;
    }

    @Override
    public void bilgileriYazdir() {
        super.bilgileriYazdir();
        System.out.println("Taşıma kapasitesi(kg): " + tasimaKapasitesi + " kg");
    }
}
