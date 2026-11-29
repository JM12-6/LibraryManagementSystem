/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package librarymanagement;

/**
 *
 * @author razan
 */


public abstract class LibraryItem implements Borrowable {

    private int id;
    private String title;
    private int year;
    private ItemStatus status;

    public LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        this.status = ItemStatus.AVAILABLE;
    }

    
    public abstract int getLoanDays();
    public abstract double getDailyFine();

    public double calculateFine(int daysLate) {
        if (daysLate <= 0) {
            return 0.0;
        }
        return daysLate * getDailyFine();
    }

    @Override
    public void borrow(Member m) {
        if (status != ItemStatus.AVAILABLE) {
            throw new IllegalStateException("Item is not available");
        }
        status = ItemStatus.BORROWED;
    }

    @Override
    public void giveBack() {
        status = ItemStatus.AVAILABLE;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public int getYear() { return year; }
    public ItemStatus getStatus() { return status; }
    public void setStatus(ItemStatus status) { this.status = status; }
    public void setTitle(String title) { this.title = title;}
    public void setYear(int year) {  this.year = year;}
    
    @Override
    public String toString() {
        return getClass().getSimpleName() + " [" + id + "] " + title + " (" + year + ") - " + status;
    }
}
    

