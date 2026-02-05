package smartlibraryproject.base;

public abstract class LibraryItem {

    protected String title;
    protected String author;
    protected String id;
    protected boolean available = true;

    public LibraryItem( String id, String title, String author) {
        this.title = title;
        this.author = author;
        this.id = id;

    }

    public abstract void showInfo();

    public boolean isAvailable() {
        return available;
    }
    public void setAvailable(boolean available) {
        this.available = available;
    }
    public String getTitle() {
        return title;
    }
    public String getAuthor() {
        return author;
    }
    public String getId() {
        return id;
    }
}


