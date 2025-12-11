package model.core;

import model.enums.LessonStatus;

import java.util.ArrayList;

public class GroupLesson extends Lesson{
    private ArrayList<Student> students;
    private ArrayList<Instrument> instruments;

    public GroupLesson() {
        this.students = new ArrayList<>();
        this.instruments = new ArrayList<>();
    }

    public GroupLesson(Teacher teacher, Room room, String instrumentType, TimeSlot slot, LessonStatus status,
                            ArrayList<Student> students, ArrayList<Instrument> instruments) {
        super(teacher, room, instrumentType, slot, status);
        this.students = new ArrayList<>(students);
        this.instruments = new ArrayList<>(instruments);
    }

    public GroupLesson(GroupLesson other) {
        super(other);
        this.students = new ArrayList<>(other.getStudents());
        this.instruments = new ArrayList<>(other.getInstruments());
    }

    // Getters ==========================================================================
    public ArrayList<Student> getStudents() { return new ArrayList<>(students); }

    public ArrayList<Instrument> getInstruments() { return new ArrayList<>(instruments); }

    // Setters ==========================================================================
    public void setStudents(ArrayList<Student> students) { this.students = new ArrayList<>(students); }

    public void setInstruments(ArrayList<Instrument> instruments) { this.instruments = new ArrayList<>(instruments); }

    // ==================================================================================
}
