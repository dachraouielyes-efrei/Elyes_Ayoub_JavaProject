package model.core;

import model.enums.LessonStatus;
import model.interfaces.Schedulable;

import java.time.LocalDate;
import java.time.LocalTime;
public abstract class Lesson{
    protected Teacher teacher;
    protected Room room;
    protected String instrumentType;
    protected TimeSlot slot;
    protected LessonStatus status;

    public Lesson() {}

    public Lesson(Teacher teacher, Room room, String instrumentType, TimeSlot slot, LessonStatus status) {
        if (teacher == null || room == null || instrumentType == null || slot == null || status == null) {
            throw new IllegalArgumentException("Lesson arguments cannot be null");
        }

        this.teacher = teacher;
        this.room = room;
        this.instrumentType = instrumentType;
        this.slot = slot;
        this.status = status;
    }

    public Lesson(Lesson other) {

        this.teacher = other.teacher;
        this.room = other.room;
        this.instrumentType = other.instrumentType;
        this.slot = other.slot;
        this.status = other.status;
    }


    // Conflict detection (room + teacher)
    /*
    public boolean conflictsWith(Lesson other) {
        if (!this.date.equals(other.date)) return false;

        int sA = this.startTime.getHour()*60 + this.startTime.getMinute();
        int eA = sA + this.durationMinutes;
        int sB = other.startTime.getHour()*60 + other.startTime.getMinute();
        int eB = sB + other.durationMinutes;

        boolean timeOverlap = sA < eB && sB < eA;

        boolean sameRoom = this.room != null && this.room.equals(other.room);
        boolean sameTeacher = this.teacher != null && this.teacher.equals(other.teacher);

        return timeOverlap && (sameRoom || sameTeacher);
    }

     */

    // Getters ============================================================
    public Teacher getTeacher() { return teacher; }

    public Room getRoom() { return room; }

    public String getInstrumentType() { return instrumentType; }

    public TimeSlot getSlot() { return slot; }

    public LessonStatus getStatus() { return status; }

    // Setters============================================================
    public void setTeacher(Teacher teacher) {
        if (teacher == null) {
            throw new IllegalArgumentException("Teacher cannot be null");
        }
        this.teacher = teacher;
    }

    public void setRoom(Room room) {
        if (room == null) {
            throw new IllegalArgumentException("Room cannot be null");
        }
        this.room = room;
    }

    public void setInstrumentType(String instrumentType) {
        if (instrumentType == null) {
            throw new IllegalArgumentException("Instrument type cannot be null");
        }
        this.instrumentType = instrumentType;
    }

    public void setSlot(TimeSlot slot) {
        if (slot == null) {
            throw new IllegalArgumentException("Slot cannot be null");
        }
        this.slot = slot;
    }

    public void setStatus(LessonStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Status cannot be null");
        }
        this.status = status;
    }

    //========================================================================
}
