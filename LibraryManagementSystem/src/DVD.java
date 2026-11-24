/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author lenovo
 */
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