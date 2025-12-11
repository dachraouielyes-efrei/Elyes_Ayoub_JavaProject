package model.managers;

import model.core.Teacher;
import java.util.ArrayList;
import java.util.List;

public class TeacherManager {
    private ArrayList<Teacher> teachers;

    public TeacherManager() {
        this.teachers = new ArrayList<>();
    }

    public void addTeacher(Teacher teacher) {
        teachers.add(teacher);
    }

    public ArrayList<Teacher> getAllTeachers() {
        return teachers;
    }

    public Teacher findTeacherById(int id) {
        for (Teacher t : teachers) {
            if (t.getIdPerson() == id) {
                return t;
            }
        }
        return null;
    }

    // Requirement: Find teachers who can teach a specific instrument
    public ArrayList<Teacher> findTeachersByInstrument(String instrument) {
        ArrayList<Teacher> result = new ArrayList<>();
        for (Teacher t : teachers) {
            if (t.getSpecializations().contains(instrument)) {
                result.add(t);
            }
        }
        return result;
    }
}