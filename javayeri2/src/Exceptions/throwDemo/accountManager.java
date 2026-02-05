package Exceptions.throwDemo;

public class accountManager {
    private double balance;
    public void deposit(double amount) {
        balance += amount;
    }
    public void withdraw(double amount)  throws Exception{
        if (balance >= amount) {
            balance -= amount;
        }
        else {
            throw new Exception("bakiye yetersiz.");

        }

    }
    public double getBalance() {
        return balance;
    }

}
