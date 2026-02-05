package scienceproject.Sirket;

public class CalisanUygulamasi {
    public static void main(String[] args) {

        Yazilimci yazilimci = new Yazilimci("Ali", "Tezcan", "IT", "Java, Python, C#");
        Mudur mudur = new Mudur("Bahar", "Ekşi", "IDF", 5);
        yazilimci.bilgileriYazdir();
        mudur.bilgileriYazdir();
    }
}
