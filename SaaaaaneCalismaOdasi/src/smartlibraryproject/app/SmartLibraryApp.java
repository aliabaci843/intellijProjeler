package smartlibraryproject.app;

import smartlibraryproject.modules.Library;
import smartlibraryproject.util.History;



public class SmartLibraryApp {
    public static void main(String[] args) {
        History<String> history = new History<>();
        Library library = new Library(history);

        library.start();

        System.out.println("\nProgram kapanıyor. Yapılan işlemler:");
        history.showAll();
    }
}
