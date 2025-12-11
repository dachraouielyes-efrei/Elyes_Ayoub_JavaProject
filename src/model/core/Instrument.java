package model.core;

import model.interfaces.Schedulable;

import java.util.ArrayList;

public class Instrument implements Schedulable {
    private static int nextId = 1;

    private int idInstrument;
    private String type;
    private ArrayList<TimeSlot> reservations;

    // empty constructor
    public Instrument() {
        idInstrument = nextId++;
        reservations = new ArrayList<>();
    }

    // Constructor with only 1 parameter (Instrument type)
    public Instrument(String type) {
        idInstrument = nextId++;
        this.type = type;
        reservations = new ArrayList<>();
    }

    // Getters ============================================================

    public int getIdInstrument() {
        return idInstrument;
    }

    public String getType() {
        return type;
    }

    public ArrayList<TimeSlot> getReservations() {
        return new ArrayList<>(reservations);
    }

    // ======================================================================


    @Override
    public boolean isAvailable(TimeSlot slot) {
        if (slot == null) {
            throw new IllegalArgumentException("Slot cannot be null");
        }

        for (TimeSlot reserved : reservations) {
            if (TimeSlot.overlaps(reserved, slot)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean addSlot(TimeSlot slot) {
        if (slot == null) {
            throw new IllegalArgumentException("Slot cannot be null");
        }

        if (!isAvailable(slot)) {
            System.out.println("Instrument is not available for this slot.");
            return false;
        }
        reservations.add(slot);
        System.out.println("Instrument reserved for this slot.");
        return true;
    }

    @Override
    public boolean removeSlot(TimeSlot slot) {
        if (slot == null) {
            throw new IllegalArgumentException("Slot cannot be null");
        }

        boolean removed = reservations.remove(slot);
        if (removed) {
            System.out.println("Instrument reservation removed.");
        } else {
            System.out.println("No such reservation for this instrument.");
        }
        return removed;
    }

}
