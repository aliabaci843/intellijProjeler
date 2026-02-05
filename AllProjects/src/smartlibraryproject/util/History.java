package smartlibraryproject.util;

import java.util.ArrayList;
import java.util.List;

public class History<T> {
    private List<T> record = new ArrayList<T>();
    public void addRecord(T record) {
        this.record.add(record);
    }
    public void showAll(){
        System.out.println("\n--- Tüm İşlemler (History) ---");
        if(record.isEmpty()){
            System.out.println("Henüz işlem yok.");
            return;
        }
        int i = 1;
        for(T record : record){
            System.out.println(i++ + ". " + record);

        }
    }

}
