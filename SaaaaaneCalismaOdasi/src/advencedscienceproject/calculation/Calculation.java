package advencedscienceproject.calculation;


public abstract class Calculation {
    protected String name;

    public Calculation(String name) {
        this.name = name;
    }

    public void printInfo() {
        System.out.println("=== " + name + " ===");
    }

    /**
     * Her alt sınıf kullanıcı girdilerini okuyup hesaplamayı gerçekleştirip
     * sonucu String olarak döndürecek.
     */
    public abstract String start(java.util.Scanner sc);
}
