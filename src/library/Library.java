package library;

import java.util.ArrayList;

public class Library {

    ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book Added Successfully!");
    }

    public void showBooks() {
        System.out.println("ID\tTitle\tAuthor\tStatus");
        for (Book book : books) {
            book.displayBook();
        }
    }

    public Book searchBook(int id) {
        for (Book book : books) {
            if (book.id == id) {
                return book;
            }
        }
        return null;
    }

    public void issueBook(int id) {
        Book book = searchBook(id);
        if (book != null && !book.isIssued) {
            book.isIssued = true;
            System.out.println("Book Issued!");
        } else {
            System.out.println("Book not available!");
        }
    }

    public void returnBook(int id) {
        Book book = searchBook(id);
        if (book != null && book.isIssued) {
            book.isIssued = false;
            System.out.println("Book Returned!");
        } else {
            System.out.println("Invalid return!");
        }
    }
}
