package model.core;

import java.time.LocalDateTime;

public class TimeSlot {
    private LocalDateTime start;
    private LocalDateTime end;

    public TimeSlot(LocalDateTime start, LocalDateTime end) {
        if (end.isBefore(start)) {
            throw new IllegalArgumentException("End must be after start");
        }

        this.start = start;
        this.end = end;
    }

    public TimeSlot(TimeSlot other) {
        this.start = other.start;
        this.end = other.end;
    }

    // Getters ============================================================
    public LocalDateTime getStart() { return start; }

    public LocalDateTime getEnd() { return end; }

    // Setters ============================================================
    public void setStart(LocalDateTime start) { this.start = start; }
    public void setEnd(LocalDateTime end) { this.end = end; }

    // ======================================================================

    public static boolean overlaps(TimeSlot a, TimeSlot b) {
        if (a == null || b == null) {
            throw new IllegalArgumentException("TimeSlot cannot be null");
        }
        return a.start.isBefore(b.end) && b.start.isBefore(a.end);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof TimeSlot)) return false;
        TimeSlot other = (TimeSlot) obj;
        return start.equals(other.start) && end.equals(other.end);
    }


    /*
    public boolean overlaps(TimeSlot other) {
        return !(other.getStart().isAfter(this.end) || other.getEnd().isBefore(this.start));
    }

     */


}
