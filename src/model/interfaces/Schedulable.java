package model.interfaces;

import model.core.TimeSlot;

import java.sql.Time;

public interface Schedulable {

    // Retrun True if this resource is free for a given time slot
    boolean isAvailable(TimeSlot slot);


    // Adds a time slot to this resource's schedule, and returns true if it is added successfully and false otherwise
    boolean addSlot(TimeSlot slot);


    // Removes a time slot from this resource's schedule, and returns true if it is removed successfully and false
    // otherwise
    boolean removeSlot(TimeSlot slot);


}
