package model.core;

import model.interfaces.Billable;

public abstract class Service implements Billable{
    protected String description;
    protected double price;

    public Service() {}

    public Service(String description, double price) {
        this.description = description;
        this.price = price;
    }

    // Copy Constructor
    public Service(Service other){
        if (other == null){
            return;
        }
        this.description = other.description;
        this.price = other.price;
    }

    // Getters ============================================================
    public String getDescription() {
        return description;
    }

    public double getPrice() {
        return price;
    }

    // Setters ==========================================================
    public void setDescription(String description) {
        this.description = description;
    }

    public void setPrice(double price) {
        this.price = price;
    }

}
