package model.core;

import model.enums.LessonStatus;

import java.util.ArrayList;

public class IndividualLesson extends Lesson{
    private Student student;
    private Instrument instrument;

    public IndividualLesson() { }

    public IndividualLesson(Teacher teacher, Room room, String instrumentType, TimeSlot slot, LessonStatus status,
                            Student student, Instrument instrument) {
        super(teacher, room, instrumentType, slot, status);
        this. student = student;
        this. instrument = instrument;
    }

    public IndividualLesson(IndividualLesson other) {
        super(other);
        this.student = other.getStudent();
        this.instrument = other.getInstrument();
    }

    // Getters ==========================================================================
    public Student getStudent() { return this.student; }

    public Instrument getInstrument() { return this.instrument; }

    // Setters ==================================================================================
    public void setStudent(Student student) { this.student = student; }

    public void setInstrument(Instrument instrument) { this.instrument = instrument; }

    // ========================================================================================
}
