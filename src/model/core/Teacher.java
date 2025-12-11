package model.core;

import model.interfaces.Schedulable;

import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

public class Teacher extends Person implements Schedulable {
    private ArrayList<String> specializations;
    private float hourlyRate;
    private ArrayList<TimeSlot> availabilities;

    public Teacher() {
        specializations = new ArrayList<>();
        availabilities = new ArrayList<>();
    }

    public Teacher(String firstName, String lastName, String address, LocalDate birthDate,
                   String phone, String email, ArrayList<String> specializations, float hourlyRate,
                   ArrayList<TimeSlot> availabilities){
        super(firstName, lastName, address, birthDate, phone, email);
        this.specializations = new ArrayList<>(specializations);
        this.hourlyRate = hourlyRate;
        this.availabilities = new ArrayList<>(availabilities);
    }

    // Copy constructor
    public Teacher(Teacher other){
        super(other);
        this.specializations = new ArrayList<>(other.getSpecializations());
        this.hourlyRate = other.getHourlyRate();
        this.availabilities = new ArrayList<>(other.getAvailabilities());
    }

    //====================================================================================

    // Getters
    public ArrayList<String> getSpecializations() { return specializations; }

    public float getHourlyRate() { return hourlyRate; }

    public ArrayList<TimeSlot> getAvailabilities() { return availabilities; }

    // Setters
    public void setSpecializations(ArrayList<String> specializations) {
        this.specializations = new ArrayList<>(specializations);
    }

    public void setHourlyRate(float hourlyRate) { this.hourlyRate = hourlyRate; }

    public void setAvailabilities(ArrayList<TimeSlot> availabilities) {
        this.availabilities = new ArrayList<>(availabilities);
    }

    //====================================================================================

    @Override
    public boolean isAvailable(TimeSlot slot) {
        if (slot == null) {
            throw new IllegalArgumentException("Slot cannot be null");
        }

        for (TimeSlot available : availabilities) {
            boolean startsAfterOrAt = !slot.getStart().isBefore(available.getStart());
            boolean endsBeforeOrAt = !slot.getEnd().isAfter(available.getEnd());
            if (startsAfterOrAt && endsBeforeOrAt) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean addSlot(TimeSlot slot) {
        if (slot == null) {
            throw new IllegalArgumentException("Slot cannot be null");
        }

        for (TimeSlot existingSlot : availabilities) {
            if(TimeSlot.overlaps(existingSlot, slot)) {
                System.out.println("Availability conflicts with an existing slot");
                return false;
            }
        }
        availabilities.add(slot);
        System.out.println("Slot added");
        return true;
    }

    @Override
    public boolean removeSlot(TimeSlot slot) {
        if (slot == null) {
            throw new IllegalArgumentException("Slot cannot be null");
        }

        boolean removed = availabilities.remove(slot);
        if (removed) {
            System.out.println("Slot removed.");
        } else {
            System.out.println("Availability does not exist.");
        }
        return removed;
    }

}
