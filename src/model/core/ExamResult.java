package model.core;

public class ExamResult {
    private Student student;
    private boolean passed;
    private double score;

    public ExamResult() {}

    public ExamResult(Student student, boolean passed, double score) {
        this.student = student;
        this.passed = passed;
        this.score = score;
    }

    // Getters ====================================================
    public Student getStudent() { return student; }

    public boolean getPassed() { return passed; }

    public double getScore() { return score; }

    // Setters ====================================================
    public void setStudent(Student student) { this.student = student; }

    public void setPassed(boolean passed) { this.passed = passed; }

    public void setScore(double score) { this.score = score; }

    // ============================================================
}
