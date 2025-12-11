package model.core;

import java.sql.Time;

public class RoomBooking extends Service{
    protected Room room;
    protected Person booker;
    protected TimeSlot slot;

    public RoomBooking() {}

    public RoomBooking(String description, float price, Room room, Person booker, TimeSlot slot) {
        super(description, price);
        this.room = room;
        this.booker = booker;
        this.slot = new TimeSlot(slot);
    }

    // Getters =========================================================
    public Room getRoom() { return room; }

    public Person getBooker() { return booker; }

    public TimeSlot getSlot() { return slot; }

    // Setters =========================================================
    public void setRoom(Room room) { this.room = room; }

    public void setBooker(Person booker) { this.booker = booker; }

    public void setSlot(TimeSlot slot) { this.slot = slot; }

    // =================================================================
}
