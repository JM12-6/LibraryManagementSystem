package librarymanagement;

import librarymanagement.LibraryItem;

public class DVD extends LibraryItem {

    private int durationMinutes;

    public DVD(int id, String title, int year, int durationMinutes) {
        super(id, title, year);
        this.durationMinutes = durationMinutes;
    }

    @Override
    public int getLoanDays() {
        return 3;
    }

    @Override
    public double getDailyFine() {
        return 1.0;
    }
}
