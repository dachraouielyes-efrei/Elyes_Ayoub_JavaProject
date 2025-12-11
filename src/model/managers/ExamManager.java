package model.managers;

import model.core.Exam;
import model.core.ExamResult;
import model.core.Student;
import model.core.TimeSlot;

import java.util.ArrayList;
import java.util.List;

public class ExamManager {
    private List<Exam> exams;

    public ExamManager() {
        this.exams = new ArrayList<>();
    }

    public void createExam(Exam exam) {
        exams.add(exam);
        System.out.println("Exam created: " + exam.getInstrumentType() + " on " + exam.getSlot().getStart());
    }

    public List<Exam> getExams() {
        return exams;
    }

    /**
     * Registers a student for an exam if there is capacity.
     */
    public boolean registerStudent(Exam exam, Student student) {
        if (exam.getParticipants().size() >= exam.getExamCapacity()) {
            System.out.println("Error: Exam is full.");
            return false;
        }
        if (exam.getParticipants().contains(student)) {
            System.out.println("Error: Student already registered.");
            return false;
        }

        exam.register(student); // Uses the method you wrote in Exam.java
        return true;
    }

    /**
     * Records a grade for a student.
     */
    public void recordResult(Exam exam, Student student, boolean passed, double score) {
        if (!exam.getParticipants().contains(student)) {
            System.out.println("Error: Student did not take this exam.");
            return;
        }

        ExamResult result = new ExamResult(student, passed, score);
        exam.getResults().add(result);
        System.out.println("Result recorded for " + student.getFullName());
    }
}