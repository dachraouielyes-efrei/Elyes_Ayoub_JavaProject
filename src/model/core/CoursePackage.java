package model.core;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Date;

public abstract class CoursePackage extends Service {
    protected LocalDate startDate;
    protected LocalDate endDate;

    public CoursePackage() {}

    public CoursePackage(String description, float price, LocalDate startDate, LocalDate endDate) {
        super(description, price);

        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("endDate cannot be before startDate");
        }

        this.startDate = startDate;
        this.endDate = endDate;
    }

    // Getters ========================================================
    public LocalDate getStartDate() { return startDate; }

    public LocalDate getEndDate() { return endDate; }

    // Setters ========================================================
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public void setEndDate(LocalDate endDate) {this.endDate = endDate; }

    // ================================================================

    public int getDuration() {
        long days = ChronoUnit.DAYS.between(startDate, endDate) + 1;
        return (int) days;
    }

    public int getRemainingDays() {
        LocalDate today = LocalDate.now();
        long days = ChronoUnit.DAYS.between(today, endDate) + 1;
        return (int) Math.max(days, 0);
    }
}
