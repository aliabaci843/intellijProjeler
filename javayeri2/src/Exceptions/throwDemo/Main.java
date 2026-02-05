package Exceptions.throwDemo;

public class Main {
    public static void main(String[] args) throws Exception {
        accountManager manager = new accountManager();
        System.out.println("Hesap = " + manager.getBalance());
        manager.deposit(500);
        System.out.println("Hesap = " + manager.getBalance());
        try{
            manager.withdraw(115);
        }
        catch(Exception e){
            e.getMessage();
        }

        System.out.println("Hesap = " + manager.getBalance());
        manager.withdraw(500);
        System.out.println("Hesap = " + manager.getBalance());
    }
}
