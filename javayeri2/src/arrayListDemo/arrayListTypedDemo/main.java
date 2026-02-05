package arrayListDemo.arrayListTypedDemo;

import java.util.ArrayList;
import java.util.Collections;

public class main {
    public static void main(String[] args) {
        ArrayList<String> sehirler = new ArrayList<String>();
        sehirler.add("Ankara");
        sehirler.add("İzmir");
        sehirler.add("Muğla");
        sehirler.add("Aydın");

        sehirler.remove("İzmir");
        Collections.sort(sehirler);
        for (String s : sehirler) {
            System.out.println(s);
        }
    }
}
