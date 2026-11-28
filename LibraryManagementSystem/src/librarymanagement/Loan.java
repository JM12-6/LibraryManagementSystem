package librarymanagement;

import java.util.Date;

public class Loan {

    private Date borrowDate;
    private Date dueDate;
    private Date returnDate;
    private Member member;
    private LibraryItem item;

    public Loan(Date borrowDate, Date dueDate,
                Date returnDate, Member member,
                LibraryItem item) {

        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.member = member;
        this.item = item;
    }

    public boolean isOverdue() {

        Date checkDate = (returnDate != null)
                ? returnDate : new Date();

        return checkDate.after(dueDate);
    }

    public double getFine() {

        if (!isOverdue()) {
            return 0.0;
        }

        Date checkDate = (returnDate != null)
                ? returnDate : new Date();

        long difference = checkDate.getTime() - dueDate.getTime();

        long daysLate = (long) Math.ceil(
                difference / (1000.0 * 60 * 60 * 24)
        );

        return item.calculateFine((int) daysLate);
    }
    
    //ضفتهم عشان كلاس المكتبه
    public Date getReturnDate() {
        return returnDate;
    }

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