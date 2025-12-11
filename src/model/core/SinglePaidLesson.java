package model.core;

public class SinglePaidLesson extends Service {
    private Student student;
    private Lesson lesson;

    public SinglePaidLesson() {}

    public SinglePaidLesson(String description, float price, Student student, Lesson lesson) {
        super(description, price);
        this.student = student;
        this.lesson = lesson;
    }

    //Getters ============================================================
    public Student getStudent() { return student; }

    public Lesson getLesson() { return lesson; }


    // Setter ============================================================
    public void setStudent(Student student) { this.student = student; }

    public void setLesson(Lesson lesson) { this.lesson = lesson; }

    // ==================================================================


}
