package smartlibraryproject.modules;

import smartlibraryproject.base.Borrowable;
import smartlibraryproject.base.LibraryItem;



public class Book extends LibraryItem implements Borrowable {

    private String genre;
    public Book( String id, String title, String author, String genre) {
        super(id, title, author);
        this.genre = genre;
    }

    @Override
    public void borrowItem() throws Exception {
        if (!available) {
            throw new Exception("Kitap zaten ödünçte.");
        }
        available = false;
    }

    @Override
    public void returnItem() throws Exception {
        available = true;

    }

    @Override
    public void showInfo() {
        System.out.printf("ID:%s | Kitap: %s | Yazar: %s | Tür: %s | Durum: %s%n",
                id, title, author, genre, (available ? "Mevcut" : "Ödünçte"));
    }
}
