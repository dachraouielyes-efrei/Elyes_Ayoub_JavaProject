package model.core;

import java.time.LocalDate;

public class Payment {
    private static int nextId = 1;

    private int idPayment;
    private LocalDate date;
    private Service service;

    public Payment() { idPayment = nextId++; }

    public Payment(Service service) {
        idPayment = nextId++;
        this.date = LocalDate.now();
        this.service = service;
    }

    // Getters ================================================
    public int getIdPayment() { return idPayment; }

    public LocalDate getDate() { return date; }

    public Service getService() { return service; }

    // Setters =================================================
    public void setDate(LocalDate date) { this.date = date; }

    public void setService(Service service) { this.service = service; }
}
