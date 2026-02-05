package arrayListDemo;

import java.util.HashMap;

public class main {
    public static void main(String[] args) {
        HashMap<String,String> sozluk = new HashMap<String,String>();
        sozluk.put("book", "kitap");
        sozluk.put("table", "masa");
        sozluk.put("cat", "kedi");
        System.out.println(sozluk);
        sozluk.remove("book");
        System.out.println(sozluk.get("book"));
        sozluk.size();
        System.out.println(sozluk.size());

        for(String key : sozluk.keySet()) {
            System.out.println(sozluk.get(key));
            System.out.println(key);
        }
    }
}
