package model.core;

import java.util.ArrayList;

public class Exam {
    private String instrumentType;
    private TimeSlot slot;
    private ArrayList<Student> participants;
    private int examCapacity;
    private ArrayList<ExamResult> results;

    public Exam() {
        participants = new ArrayList<>();
        results = new ArrayList<>();
    }

    public Exam(String instrumentType, TimeSlot slot, ArrayList<Student> participants, int examCapacity,
                ArrayList<ExamResult> results) {
        this.instrumentType = instrumentType;
        this.slot = slot;
        this.participants = new ArrayList<>(participants);
        this.examCapacity = examCapacity;
        this.results = new ArrayList<>(results);
    }

    // Getters ================================================
    public String getInstrumentType() { return instrumentType; }

    public TimeSlot getSlot() { return slot; }

    public ArrayList<Student> getParticipants() { return new ArrayList<>(participants); }

    public int getExamCapacity() { return examCapacity; }

    public ArrayList<ExamResult> getResults() { return new ArrayList<>(results); }

    // Setters ================================================
    public void setInstrumentType(String instrumentType) {this.instrumentType = instrumentType;}

    public void setSlot(TimeSlot slot) {this.slot = slot;}

    public void setParticipants(ArrayList<Student> participants) { this.participants = new ArrayList<>(participants); }

    public void setExamCapacity(int examCapacity) { this.examCapacity = examCapacity; }

    public void setResults(ArrayList<ExamResult> results) { this.results = new ArrayList<>(results); }

    // ========================================================

    public void register(Student student) {
        if(participants.size() == examCapacity) {
            System.out.println("No more places");
        } else {
            participants.add(student);
            System.out.println("added !");
        }
    }

}
