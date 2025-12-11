package model.managers;

import model.core.*;
import model.enums.LessonStatus;
import java.util.ArrayList;

public class SchedulingManager {
    // Master list of all scheduled lessons
    private ArrayList<Lesson> schedule;

    public SchedulingManager() {
        this.schedule = new ArrayList<>();
    }

    public ArrayList<Lesson> getSchedule() {
        return schedule;
    }

    /**
     * Attempts to book a lesson.
     * Checks for Room availability, Teacher availability (hours + conflicts), and Student conflicts.
     */
    public boolean bookLesson(Lesson lesson) {
        // 1. Check if the Teacher teaches this instrument
        if (!lesson.getTeacher().getSpecializations().contains(lesson.getInstrumentType())) {
            System.out.println("Error: Teacher " + lesson.getTeacher().getLastName() +
                    " does not specialize in " + lesson.getInstrumentType());
            return false;
        }

        // 2. Check Teacher's Working Hours (Availability)
        if (!lesson.getTeacher().isAvailable(lesson.getSlot())) {
            System.out.println("Error: Teacher is not working during this slot.");
            return false;
        }

        // 3. Check Room Availability
        if (!lesson.getRoom().isAvailable(lesson.getSlot())) {
            System.out.println("Error: Room is already booked.");
            return false;
        }

        // 4. Check for Double Booking (Teacher and Student)
        if (hasConflict(lesson)) {
            System.out.println("Error: Schedule conflict detected (Teacher or Student is busy).");
            return false;
        }

        // 5. If all checks pass, finalize booking
        schedule.add(lesson);
        lesson.getRoom().addSlot(lesson.getSlot()); // Reserve the room

        // Add to student's history
        if (lesson instanceof IndividualLesson) {
            ((IndividualLesson) lesson).getStudent().getLessons().add(lesson);
        } else if (lesson instanceof GroupLesson) {
            for (Student s : ((GroupLesson) lesson).getStudents()) {
                s.getLessons().add(lesson);
            }
        }

        System.out.println("Lesson booked successfully!");
        return true;
    }

    // Helper to check if Teacher or Student is already in another lesson at this time
    private boolean hasConflict(Lesson newLesson) {
        for (Lesson existing : schedule) {
            if (existing.getStatus() == LessonStatus.CANCELLED) continue; // Ignore cancelled lessons

            // Check if times overlap
            if (TimeSlot.overlaps(newLesson.getSlot(), existing.getSlot())) {

                // Conflict 1: Same Teacher
                if (existing.getTeacher().equals(newLesson.getTeacher())) {
                    return true;
                }

                // Conflict 2: Same Student (for Individual Lessons)
                if (newLesson instanceof IndividualLesson && existing instanceof IndividualLesson) {
                    Student s1 = ((IndividualLesson) newLesson).getStudent();
                    Student s2 = ((IndividualLesson) existing).getStudent();
                    if (s1.equals(s2)) return true;
                }

                // (You can expand this logic for Group Lessons if needed)
            }
        }
        return false;
    }
}