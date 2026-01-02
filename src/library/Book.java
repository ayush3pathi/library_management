package library;

public class Book {
    int id;
    String title;
    String author;
    boolean isIssued;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }

    public void displayBook() {
        System.out.println(id + "\t" + title + "\t" + author + "\t" +
                (isIssued ? "Issued" : "Available"));
    }
}
