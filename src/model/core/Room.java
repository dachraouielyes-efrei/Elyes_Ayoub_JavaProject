package model.core;

import model.interfaces.Schedulable;

import java.util.ArrayList;

public class Room implements Schedulable {
    private static int nextId = 1;

    private int idRoom;
    private ArrayList<TimeSlot> reservations;

    public Room() {
        this.idRoom = nextId++;
        reservations = new ArrayList<>();
    }

    // Getters ==================================================================
    public int getIdRoom() {
        return idRoom;
    }

    public ArrayList<TimeSlot> getReservations() {
        return new ArrayList<>(reservations);
    }
    // ========================================================================

    // Setters ==================================================================
    public void setIdRoom(int id) { this.idRoom = id;}

    public void setReservations(ArrayList<TimeSlot> reservations){ this.reservations = new ArrayList<>(reservations); }

    //  =========================================================================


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
        if (!isAvailable(slot)) {
            System.out.println("Room is not available for this slot.");
            return false;
        }
        reservations.add(slot);
        System.out.println("Room reserved for this slot successfully.");
        return true;
    }

    @Override
    public boolean removeSlot(TimeSlot slot) {
        boolean removed = reservations.remove(slot);
        if (removed) {
            System.out.println("Room reservation removed.");
        } else {
            System.out.println("No such reservation for this room.");
        }
        return removed;
    }


}
