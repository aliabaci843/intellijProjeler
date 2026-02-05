package advencedscienceproject.util;

import java.util.ArrayList;
import java.util.List;

public class scoreBoard <T> {

    private List<T> results = new ArrayList<T>();

    public void addResult(T result) {
        results.add(result);
    }
    public List<T> getResults() {
        return new ArrayList<>(results);
    }
    public void printResults() {
        System.out.println("\n----- Yapılan Hesaplamalar -----");
        if (results.isEmpty()) {
            System.out.println("(Hiç işlem yapılmadı)");
            return;
        }
        for (T result : results) {
            System.out.println(result);
        }
    }
}
