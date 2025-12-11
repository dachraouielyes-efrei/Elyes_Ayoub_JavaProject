package model.core;

import java.time.LocalDate;

public class MusicPackage extends CoursePackage{
    private int hoursNumber;
    private int remainingHours;

    public MusicPackage() {}

    public MusicPackage(String description, float price, LocalDate startDate, LocalDate endDate, int hoursNumber) {
        super(description, price, startDate, endDate);
        this.hoursNumber = hoursNumber;
        remainingHours = hoursNumber;
    }

    // Getters =======================================================
    public int getHoursNumber() { return hoursNumber; }

    public int getRemainingHours() { return remainingHours; }

    // Setters =======================================================
    public void setHoursNumber(int hoursNumber) { this.hoursNumber = hoursNumber; }

    public void setRemainingHours(int remainingHours) { this.remainingHours = remainingHours; }

    // ===============================================================
}
