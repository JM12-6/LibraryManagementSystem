package librarymanagement;


public class Magazine extends LibraryItem {

    private String author;
    private int issueNumber;

    public Magazine(int id, String title, int year,
                    int issueNumber ) {

        super(id, title, year);
        this.issueNumber = issueNumber ;
    }

    @Override
    public int getLoanDays() {
        return 7 ;
    }

    @Override
    public double getDailyFine() {
        return 0.25;
    }
}
