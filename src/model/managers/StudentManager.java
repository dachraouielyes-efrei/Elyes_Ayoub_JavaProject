package model.managers;

import model.core.Student;
import java.util.ArrayList;
import java.util.List;

public class StudentManager {
    private List<Student> students;

    public StudentManager(){
        this.students = new ArrayList<>();
    }
    public void addStudent(Student student) {
        students.add(student);
    }
    public List<Student> getAllStudents() {
        return students;
    }
    public Student findStudentById(int id) {
        for (Student s : students) {
            if (s.getIdPerson() == id) {
                return s;
            }
        }
        return null; // Not found
    }
}