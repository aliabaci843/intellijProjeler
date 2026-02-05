package arrayListDemo.arrayListwithClass;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Customer> customers = new ArrayList<Customer>();
        customers.add(new Customer(1,"ali", "bozdağ"));
        customers.add(new Customer(2, "cemil", "Bozok"));
        customers.add(new Customer(3, "cemal", "Bozun"));
        Customer Engin = new Customer(4, "celal", "Bozdun");
        customers.add(Engin);


        customers.remove(new Customer(2, "cemil", "Bozok"));// bunda hiçbir şey silinmez.
        customers.remove(Engin); // İşte bunu siler.
        for (Customer c : customers) {
            System.out.println(c.firstName + " " + c.lastName);
        }
    }
}
