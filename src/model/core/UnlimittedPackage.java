package model.core;

import java.time.LocalDate;

public class UnlimittedPackage extends CoursePackage{

    public UnlimittedPackage() {}

    public UnlimittedPackage(String description, float price, LocalDate startDate, LocalDate endDate) {
        super(description, price, startDate, endDate);
    }
}
