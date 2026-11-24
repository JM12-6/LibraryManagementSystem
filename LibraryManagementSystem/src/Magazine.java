/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author lenovo
 */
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
