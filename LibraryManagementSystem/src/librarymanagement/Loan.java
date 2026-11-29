package librarymanagement;

import java.util.Date;

// Represents a loan transaction between a member and a library item
public class Loan {

    // Stores the borrowing, due, and return dates and the member and the borrowed library item
    private Date borrowDate;
    private Date dueDate;
    private Date returnDate;
    private Member member;
    private LibraryItem item;

    // Initializes a loan with its dates, member, and item
    public Loan(Date borrowDate, Date dueDate,Date returnDate, Member member,LibraryItem item) {

        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.member = member;
        this.item = item;
    }

    // Checks whether the loan is overdue
    public boolean isOverdue() {

        Date checkDate = (returnDate != null)
                ? returnDate : new Date();

        return checkDate.after(dueDate);
    }

    // Calculates the fine for a late return
    public double getFine() {

        if (!isOverdue()) {
            return 0.0;
        }

        // Determines the date used to calculate the fine
        Date checkDate = (returnDate != null)
                ? returnDate : new Date();

        long difference = checkDate.getTime() - dueDate.getTime();

        // Converts the late time into days
        long daysLate = (long) Math.ceil(
                difference / (1000.0 * 60 * 60 * 24)
        );

        return item.calculateFine((int) daysLate);
    }
    
    
    public Date getReturnDate() {
        return returnDate;
    }

    // Updates the return date
    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }

    public LibraryItem getItem() {
        return item;
    }

    public Member getMember() {
        return member;
    }
}