package model.core;

import model.enums.Level;

import java.time.LocalDate;
import java.util.ArrayList;

public class Student extends Person {
    private Level level;
    private ArrayList<String> preferredInstruments;
    private ArrayList<Lesson> lessons;
    private ArrayList<Payment> payments;


    public Student() {
        this.preferredInstruments = new ArrayList<>();
        this.lessons = new ArrayList<>();
        this.payments = new ArrayList<>();
    }

    public Student(String firstName, String lastName, String address, LocalDate birthDate,
                   String phone, String email, Level level, ArrayList<String> preferredInstruments,
                   ArrayList<Lesson> lessons, ArrayList<Payment> payments) {
        super(firstName, lastName, address, birthDate, phone, email);
        this.level = level;
        this.preferredInstruments = new ArrayList<>(preferredInstruments);
        this.lessons = new ArrayList<>(lessons);
        this.payments = new ArrayList<>(payments);
    }

    public Student(Student other) {
        super(other);
        this.level = other.getLevel();
        this.preferredInstruments = new ArrayList<>(other.preferredInstruments);
        this.lessons = new ArrayList<>(other.lessons);
        this.payments = new ArrayList<>(other.payments);
    }

    // Getters =================================================================
    public Level getLevel() { return level; }

    public ArrayList<String> getPreferredInstruments() { return new ArrayList<>(preferredInstruments); }

    public ArrayList<Lesson> getLessons() { return new ArrayList<>(lessons); }

    public ArrayList<Payment> getPayments() { return new ArrayList<>(payments); }

    // Setters =================================================================
    public void setLevel(Level level) { this.level = level; }

    public void setPreferredInstruments(ArrayList<String> preferredInstruments) {
        this.preferredInstruments = new ArrayList<>(preferredInstruments);
    }

    public void setLessons(ArrayList<Lesson> lessons) {
        this.lessons = new ArrayList<>(lessons);
    }

    public void setPayments(ArrayList<Payment> payments) {
        this.payments = new ArrayList<>(payments);
    }

    // =============================================================================
}

