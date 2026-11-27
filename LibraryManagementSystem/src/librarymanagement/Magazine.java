package librarymanagement;

import librarymanagement.LibraryItem;

public class Magazine extends LibraryItem {

    private String author;
    private String isbn;

    public Magazine(int id, String title, int year,
                    String author, String isbn) {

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
