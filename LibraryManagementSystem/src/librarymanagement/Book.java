package librarymanagement;

import librarymanagement.LibraryItem;

public class Book extends LibraryItem {

    private String author;
    private String isbn;

    public Book(int id, String title, int year, String author, String isbn) {
        super(id, title, year);
        this.author = author;
        this.isbn = isbn;
    }

    @Override
    public int getLoanDays() {
        return 21;
    }

    @Override
    public double getDailyFine() {
        return 0.5;
    }
}