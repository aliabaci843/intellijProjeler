package smartlibraryproject.modules;

import smartlibraryproject.exception.LimitExceededException;

import java.util.ArrayList;
import java.util.List;

public class Member {
    private String name;
    private int id;
    private List<Book> borrowedItems = new ArrayList<Book>();
    private int borrowLimit = 3;
    public Member(String name, int id) {
        this.name = name;
        this.id = id;
    }
    public void showInfo() {
        System.out.printf("Üye: %s | ID: %d | Ödünç alınan kitap sayısı: %d%n", name, id, borrowedItems.size());
    }
    public String getName() {
        return name;
    }
    public int getId() {
        return id;
    }
    public List<Book> getBorrowedItems() {
        return borrowedItems;
    }
    public void borrowBook(Book book) throws LimitExceededException {
        if (borrowedItems.size() >= borrowLimit) {
            throw new LimitExceededException("Üye ödünç limitini aştı (max " + borrowLimit + ").");
        }
        borrowedItems.add(book);

    }
    public void returnBook(Book book) {
        borrowedItems.remove(book);
    }
    public boolean hasBorrowed(Book book) {
        return borrowedItems.contains(book);
    }
}
