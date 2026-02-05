package smartcalcproject.util;

import java.util.ArrayList;
import java.util.List;

public class History<T> {
    private List<T> records = new ArrayList<>();
    public void addRecord(T result){
        records.add(result);
    }
    public void showAll(){
      int i = 1;
        for (T result : records) {
            System.out.println(result);
            i++;
        }
    }
}
