package smartlibraryproject.modules;

import smartlibraryproject.exception.AlreadyBorrowedException;
import smartlibraryproject.exception.InvalidChoiceException;
import smartlibraryproject.exception.ItemNotFoundException;
import smartlibraryproject.util.History;
import smartlibraryproject.util.IDGenerator;

import java.util.ArrayList;
import java.util.Scanner;

public class Library {
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Member> member = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    private History<String> history;


    public Library(History<String> history) {
        this.history = history;
    }

    public  void start() {
        while (true) {
            System.out.println("\n--- KÜTÜPHANE MENÜSÜ ---");
            System.out.println("1- Kitap Yönetimi");
            System.out.println("2- Üye Yönetimi");
            System.out.println("3- Ödünç / İade");
            System.out.println("4- Arama & Rapor");
            System.out.println("0- Çıkış");
            System.out.print("Seçiminiz: ");
            String in = scanner.nextLine();
            int secim;
            try{
                secim = Integer.parseInt(in);
            }catch (NumberFormatException e){
                System.out.println("Lütfen geçerli bir sayı girin.");
                continue;
            }


            try {
                switch (secim) {
                    case 1 -> bookMenu();
                    case 2 -> memberMenu();
                    case 3 -> borrowMenu();
                    case 4 -> reportMenu();
                    case 0 -> { System.out.println("Çıkılıyor..."); return; }
                    default -> throw new InvalidChoiceException("Geçersiz seçim!");
                }
            } catch (Exception e) {
                System.out.println("Hata: " + e.getMessage());
            }
        }
    }
    private void bookMenu() {
        while (true) {
            System.out.println("\n--- KİTAP YÖNETİMİ ---");
            System.out.println("1- Kitap Ekle");
            System.out.println("2- Kitapları Listele");
            System.out.println("3- Kitap Sil");
            System.out.println("0- Geri");
            System.out.print("Seçiminiz: ");
            String in = scanner.nextLine();
            int ch;
            try {
                ch = Integer.parseInt(in);
            }
            catch (NumberFormatException e) {
                System.out.println("Hata: " + e.getMessage());
                continue;
            }
            try{
                switch (ch) {
                    case 1 -> addBook();
                    case 2 -> listBooks();
                    case 3 -> removeBook();
                    case 0 -> { return; }
                    default -> System.out.println("Hata: " + ch);
                }

            }
            catch (NumberFormatException e){
                System.out.println("Hata: " + e.getMessage());
            } catch (ItemNotFoundException e) {
                throw new RuntimeException(e);
            }

        }


    }
    private void addBook(){
        System.out.print("Kitap adı : ");
        String title = scanner.nextLine();
        System.out.print("Yazar adı : ");
        String author = scanner.nextLine();
        System.out.print("Türü : ");
        String genre = scanner.nextLine();
        System.out.print("ID : ");
        String id = scanner.nextLine();

        if (id.isEmpty() || title.isEmpty() || author.isEmpty()) {
            System.out.println("ID, başlık ve yazar boş olamaz.");
            return;
        }

        Book b = new Book(id, title, author, genre);
        books.add(b);
        history.addRecord("Kitap eklendi: " + title + " (ID:" + id + ")");
        System.out.println("Kitap eklendi.");
    }
    private void listBooks() {
        if (books.isEmpty()) {
            System.out.println(" Kütüphanede kitap yok. ");
        }
        System.out.println("\n--- Kitap Listesi ---");
        for (Book b : books) {
            b.showInfo();
        }

    }
    private void removeBook() throws ItemNotFoundException {
        System.out.print("Silinecek kitap başlığı veya ID: ");
        String key = scanner.nextLine().trim();
        Book found = findBookByIdOrTitle(key);
        if (found == null) throw new ItemNotFoundException("Kitap bulunamadı.");
        if(!found.isAvailable()){
            System.out.println("Bu kitap şu anda ödünçte, silinemez.");
            return;
        }
        books.remove(found);
        history.addRecord("Kitap silindi: " + found.getTitle() + " (ID:" + found.getId() + ")");
        System.out.println("Kitap silindi.");



    }


    private void memberMenu() throws ItemNotFoundException {
        while (true) {
            System.out.println("\n--- ÜYE YÖNETİMİ ---");
            System.out.println("1- Üye Ekle");
            System.out.println("2- Üyeleri Listele");
            System.out.println("3- Üye Bilgisi Göster");
            System.out.println("0- Geri");
            System.out.print("Seçiminiz: ");
            String in = scanner.nextLine();
            int ch1;
            try{
                ch1 = Integer.parseInt(in);
            }catch (NumberFormatException e){
                System.out.println("Hata: " + e.getMessage());
                continue;
            }
            switch (ch1) {
                case 1 -> addMember();
                case 2 -> listMembers();
                case 3 -> showMemberInfo();
                case 0 -> { return; }
                default -> System.out.println("Geçersiz seçim.");
            }
        }
    }
    public void addMember(){
        System.out.println("Üye adı girin : ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("İsim boş olamaz.");
            return;
        }

        int id = IDGenerator.nextMemeberId();
        Member m = new Member(name, id);
        member.add(m);
        history.addRecord("Üye eklendi: " + name + " (ID:" + id + ")");
        System.out.println("Üye eklendi. ID: " + id);

    }
    private void listMembers() {
        if (member.isEmpty()) {
            System.out.println("Kayıtli üye yok.");
            return;
        }
        System.out.println("\n--- Üye Listesi ---");
        for (Member m : member) {
            m.showInfo();
        }
    }
    private void showMemberInfo() throws ItemNotFoundException {
        System.out.println("Üye ID : ");
        String in = scanner.nextLine().trim();
        int id;
        try{
            id = Integer.parseInt(in);

        }
        catch (NumberFormatException e){
            System.out.println("Geçersiz ID.");
            return;
        }
        Member m = findMemberByID(id);
        if (m == null) throw new ItemNotFoundException("Üye bulunamadı. ");
        m.showInfo();
        System.out.println("Ödünç aldığı kitaplar : ");
        if(m.getBorrowedItems().isEmpty()) System.out.println(" - Yok");
        else {
            for(Book b : m.getBorrowedItems()) b.showInfo();
        }

    }


    private void borrowMenu() {
        while (true) {
            System.out.println("\n--- ÖDÜNÇ / İADE ---");
            System.out.println("1- Kitap Ödünç Al");
            System.out.println("2- Kitap İade Et");
            System.out.println("0- Geri");
            System.out.print("Seçiminiz: ");
            String in = scanner.nextLine();
            int ch;
            try {
                ch = Integer.parseInt(in);
            }
            catch (NumberFormatException e){
                System.out.println("Geçersiz giriş.");
                continue;
            }
            try {
                switch (ch) {
                    case 1 -> borrowBookFlow();
                    case 2 -> returnBookFlow();
                    case 0 -> { return; }
                    default -> System.out.println("Geçersiz seçim.");
                }
            }
            catch (Exception e){
                System.out.println("Hata: " + e.getMessage());
            }


        }

    }
    private void borrowBookFlow() throws Exception {
        System.out.println("Üye ID : ");
        String in = scanner.nextLine().trim();
        int MemberId;
        try {
            MemberId = Integer.parseInt(in);
        }
        catch (NumberFormatException e){
            System.out.println("Geçersiz ID.");
            return;
        }
        Member member2 = findMemberByID(MemberId);
        if(member2 == null){
            System.out.println("Üye bulunamadı. ");
            return;
        }
        System.out.print("Ödünç alınacak kitap başlığı veya ID: ");
        String key = scanner.nextLine().trim();
        Book b = findBookByIdOrTitle(key);
        if(b == null){
            System.out.println("Kitap bulunamadı.");
            return;
        }
        if(!b.isAvailable()){
            throw new AlreadyBorrowedException("Bu kitap şu anda ödünçte.");
        }

        member2.borrowBook(b); // limit kontrolu yapar
        b.borrowItem();
        history.addRecord("Üye " + member2.getId() + " ödünç aldı: " + b.getTitle() + " (ID:" + b.getId() + ")");
        System.out.println("İşlem başarılı: Kitap ödünç alındı.");

    }


    private void returnBookFlow() throws Exception {
        System.out.print("Üye ID: ");
        String in = scanner.nextLine().trim();
        int memberId;
        try { memberId = Integer.parseInt(in); } catch (NumberFormatException e) { System.out.println("Geçersiz ID."); return; }
        Member m = findMemberByID(memberId);
        if (m == null) {
            System.out.println("Üye bulunamadı.");
            return;
        }

        System.out.print("İade edilecek kitap başlığı veya ID: ");
        String key = scanner.nextLine().trim();
        Book b = findBookByIdOrTitle(key);
        if (b == null) {
            System.out.println("Kitap bulunamadı.");
            return;
        }

        if (!m.hasBorrowed(b)) {
            System.out.println("Bu üye bu kitabı ödünç almamış.");
            return;
        }

        b.returnItem();
        m.returnBook(b);
        history.addRecord("Üye " + m.getId() + " iade etti: " + b.getTitle() + " (ID:" + b.getId() + ")");
        System.out.println("İade başarılı.");
    }



    private void reportMenu() {
        while (true) {
            System.out.println("\n--- RAPOR & ARAMA ---");
            System.out.println("1- Kitap Ara (başlığa göre)");
            System.out.println("2- Yazar Ara");
            System.out.println("3- Tüm işlemleri (History) göster");
            System.out.println("0- Geri");
            System.out.print("Seçiminiz: ");
            String in = scanner.nextLine();
            int ch;
            try { ch = Integer.parseInt(in); } catch (NumberFormatException e) { System.out.println("Geçersiz giriş."); continue; }

            switch (ch) {
                case 1 -> searchByTitle();
                case 2 -> searchByAuthor();
                case 3 -> history.showAll();
                case 0 -> { return; }
                default -> System.out.println("Geçersiz seçim.");
            }
        }
    }
    private void searchByTitle() {
        System.out.print("Aranacak başlık parçası: ");
        String q = scanner.nextLine().trim();
        boolean found = false;
        for(Book b : books){
            if(b.getTitle().equals(q)){
                b.showInfo();
                found = true;
            }
        }
        if(!found) System.out.println("Eşleşen kitap bulunamadı.");
    }
    private void searchByAuthor() {
        System.out.println("Aranacak yazarın  adı: ");
        String w = scanner.nextLine().trim().toLowerCase();
        boolean found = false;
        for(Book b : books){
            if(b.getAuthor().equals(w)){
                b.showInfo();
                found = true;
            }
        }
        if (!found) System.out.println("Eşleşen kitap bulunamadı.");

    }


    private Book findBookByIdOrTitle(String key) {
        String lower = key.toLowerCase();
        for (Book b : books) {
            if (b.getId().equalsIgnoreCase(lower) ||b.getTitle().toLowerCase().equals(lower)) return b;
        }
        return null;
    }
    private Member findMemberByID(int id) {
        for (Member m : member) {
            if (m.getId() == id) return m;

        }
        return null;
    }
}



