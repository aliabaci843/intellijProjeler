package smartcalcprojecthatalikodbu.util;

import java.util.ArrayList;
import java.util.List;

public class History<T>{
    private List<T> records  = new ArrayList<>();

    public void addRecord(T record) {
        records.add(record);
    }
    public void showAll(){
        System.out.println("\n--- Yapılan Tüm İşlemler ---");
        int i = 1;
        for (T r : records) {
            System.out.println(i + ". " + r);
            i++;
        }
    }
}
