package app;

import model.core.*;
import model.enums.Level;
import model.enums.LessonStatus;
import model.managers.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;

public class MainApp {

    // --- MANAGERS ---
    private static StudentManager studentManager = new StudentManager();
    private static TeacherManager teacherManager = new TeacherManager();
    private static SchedulingManager schedulingManager = new SchedulingManager();
    private static BillingManager billingManager = new BillingManager();
    private static ExamManager examManager = new ExamManager();

    // --- RESOURCES ---
    private static ArrayList<Room> rooms = new ArrayList<>();

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Initialize room list if empty
        if (rooms.isEmpty()) {
            rooms.add(new Room());
        }

        loadTestData();

        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = getIntInput();

            switch (choice) {
                case 1:
                    manageStudents();
                    break;
                case 2:
                    manageTeachers();
                    break;
                case 3:
                    manageScheduling();
                    break;
                case 4:
                    manageBilling();
                    break;
                case 5:
                    manageExams();
                    break;
                case 0:
                    System.out.println("Exiting system. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void printMainMenu() {
        System.out.println("\n=== CONSERVATOIRE VIRTUEL ===");
        System.out.println("1. Manage Students");
        System.out.println("2. Manage Teachers");
        System.out.println("3. Manage Scheduling & Lessons");
        System.out.println("4. Manage Billing");
        System.out.println("5. Manage Exams & Results");
        System.out.println("0. Exit");
        System.out.print("Select an option: ");
    }

    // --- STUDENT MANAGEMENT ---
    private static void manageStudents() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Student Management ---");
            System.out.println("1. List all students");
            System.out.println("2. Add new student");
            System.out.println("0. Back to Main Menu");
            System.out.print("Choice: ");

            int choice = getIntInput();
            switch (choice) {
                case 1:
                    displayAllStudents();
                    break;
                case 2:
                    addNewStudent();
                    break;
                case 0:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private static void displayAllStudents() {
        System.out.println("\nList of Students:");
        for (Student s : studentManager.getAllStudents()) {
            System.out.println("ID: " + s.getIdPerson() + " | Name: " + s.getFullName() + " | Level: " + s.getLevel());
        }
    }

    private static void addNewStudent() {
        System.out.println("\n--- Add New Student ---");
        System.out.print("First Name: ");
        String fn = scanner.nextLine();
        System.out.print("Last Name: ");
        String ln = scanner.nextLine();
        System.out.print("Address: ");
        String addr = scanner.nextLine();
        System.out.print("Phone: ");
        String phone = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.println("Select Level (1. Beginner, 2. Intermediate, 3. Advanced): ");
        int levelChoice = getIntInput();
        Level level = Level.BEGINNER;
        if (levelChoice == 2) level = Level.INTERMEDIATE;
        if (levelChoice == 3) level = Level.ADVANCED;

        Student newStudent = new Student(fn, ln, addr, LocalDate.now(), phone, email, level, new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
        studentManager.addStudent(newStudent);
        System.out.println("Student added successfully! ID: " + newStudent.getIdPerson());
    }

    // --- TEACHER MANAGEMENT ---
    private static void manageTeachers() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Teacher Management ---");
            System.out.println("1. List all teachers");
            System.out.println("2. Add new teacher");
            System.out.println("0. Back to Main Menu");
            System.out.print("Choice: ");

            int choice = getIntInput();
            switch (choice) {
                case 1:
                    displayAllTeachers();
                    break;
                case 2:
                    addNewTeacher();
                    break;
                case 0:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private static void displayAllTeachers() {
        System.out.println("\nList of Teachers:");
        if (teacherManager.getAllTeachers().isEmpty()) {
            System.out.println("No teachers found.");
        }
        for (Teacher t : teacherManager.getAllTeachers()) {
            System.out.println("ID: " + t.getIdPerson() + " | Name: " + t.getFullName() +
                    " | Rate: " + t.getHourlyRate() + "€/hr | Specs: " + t.getSpecializations());
        }
    }

    private static void addNewTeacher() {
        System.out.println("\n--- Add New Teacher ---");
        System.out.print("First Name: ");
        String fn = scanner.nextLine();
        System.out.print("Last Name: ");
        String ln = scanner.nextLine();
        System.out.print("Phone: ");
        String phone = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Hourly Rate: ");
        float rate = 0;
        try {
            rate = Float.parseFloat(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid rate. Setting to 0.");
        }

        System.out.print("Specialization (e.g. Piano): ");
        String spec = scanner.nextLine();
        ArrayList<String> specializations = new ArrayList<>();
        specializations.add(spec);

        ArrayList<TimeSlot> availabilities = new ArrayList<>();
        Teacher newTeacher = new Teacher(fn, ln, "Unknown Address", LocalDate.now(), phone, email, specializations, rate, availabilities);

        teacherManager.addTeacher(newTeacher);
        System.out.println("Teacher added successfully! ID: " + newTeacher.getIdPerson());
    }

    // --- SCHEDULING ---
    private static void manageScheduling() {
        System.out.println("\n--- Manage Scheduling ---");
        System.out.println("1. Book Individual Lesson");
        System.out.println("2. View Schedule");
        System.out.println("0. Back");

        int choice = getIntInput();
        if (choice == 1) {
            bookIndividualLesson();
        } else if (choice == 2) {
            System.out.println("\n--- Current Schedule ---");
            if(schedulingManager.getSchedule().isEmpty()) {
                System.out.println("No lessons scheduled.");
            }

            for (Lesson l : schedulingManager.getSchedule()) {
                String studentInfo = "";
                if (l instanceof IndividualLesson) {
                    IndividualLesson indLesson = (IndividualLesson) l;
                    studentInfo = " | Student: " + indLesson.getStudent().getFullName();
                }
                System.out.println("Slot: " + l.getSlot().getStart() +
                        " | Instrument: " + l.getInstrumentType() +
                        " | Teacher: " + l.getTeacher().getLastName() +
                        studentInfo);
            }
        }
    }

    private static void bookIndividualLesson() {
        // 1. Select Student
        System.out.println("Enter Student ID:");
        int sId = getIntInput();
        Student student = studentManager.findStudentById(sId);
        if (student == null) { System.out.println("Student not found."); return; }

        // 2. Select Instrument
        System.out.println("Enter Instrument Type (e.g. Piano):");
        String instrumentName = scanner.nextLine();

        // 3. Find Capable Teachers
        ArrayList<Teacher> candidates = teacherManager.findTeachersByInstrument(instrumentName);
        if (candidates.isEmpty()) {
            System.out.println("No teachers found for " + instrumentName + ". Check test data or add new teacher.");
            return;
        }

        System.out.println("Available Teachers:");
        for (int i = 0; i < candidates.size(); i++) {
            System.out.println((i+1) + ". " + candidates.get(i).getFullName());
        }
        int tIdx = getIntInput() - 1;
        if (tIdx < 0 || tIdx >= candidates.size()) { System.out.println("Invalid teacher selection."); return; }
        Teacher selectedTeacher = candidates.get(tIdx);

        // 4. Input Date (Mocked for next hour)
        LocalDateTime start = LocalDateTime.now().plusHours(1).withMinute(0).withSecond(0);
        LocalDateTime end = start.plusHours(1);
        TimeSlot slot = new TimeSlot(start, end);
        System.out.println("Trying to book for: " + start.toString());

        // 5. Select Room
        if (rooms.isEmpty()) rooms.add(new Room());
        Room room = rooms.get(0);

        // 6. Create Lesson (Scheduling)
        Instrument instrObj = new Instrument(instrumentName);
        Lesson lesson = new IndividualLesson(
                selectedTeacher,
                room,
                instrumentName,
                slot,
                LessonStatus.SCHEDULED,
                student,
                instrObj
        );

        // 7. Book and Bill
        if(schedulingManager.bookLesson(lesson)) {
            float price = selectedTeacher.getHourlyRate();
            SinglePaidLesson billableLesson = new SinglePaidLesson(
                    "Individual " + instrumentName + " Lesson",
                    price,
                    student,
                    lesson
            );

            // Invoice the student
            billingManager.invoiceStudent(student, billableLesson);
            System.out.println("Booking successful! Student invoiced for " + price + "€");
        } else {
            System.out.println("Booking failed due to conflicts.");
        }
    }

    // --- BILLING ---
    private static void manageBilling() {
        System.out.println("\n--- Manage Billing ---");
        System.out.println("1. View Student Financial Report");
        System.out.println("2. Record Payment");
        System.out.println("0. Back");

        int choice = getIntInput();
        if (choice == 0) return;

        System.out.print("Enter Student ID: ");
        int sId = getIntInput();
        Student s = studentManager.findStudentById(sId);
        if (s == null) { System.out.println("Student not found."); return; }

        if (choice == 1) {
            billingManager.printFinancialReport(s);
        } else if (choice == 2) {
            System.out.print("Enter Payment Amount: ");
            double amount = 0;
            try {
                amount = Double.parseDouble(scanner.nextLine());
            } catch (Exception e) { System.out.println("Invalid amount."); return; }

            Service paymentItem = new model.core.SinglePaidLesson("Manual Payment", (float)amount, s, null);
            billingManager.processPayment(s, paymentItem);
        }
    }

    // --- EXAMS ---
    private static void manageExams() {
        System.out.println("\n--- Manage Exams ---");
        System.out.println("1. List Exams");
        System.out.println("2. Create New Exam");
        System.out.println("3. Register Student for Exam");
        System.out.println("4. Record Exam Results");
        System.out.println("0. Back");

        int choice = getIntInput();

        switch (choice) {
            case 1:
                if (examManager.getExams().isEmpty()) {
                    System.out.println("No exams created yet.");
                } else {
                    for (int i = 0; i < examManager.getExams().size(); i++) {
                        Exam e = examManager.getExams().get(i);
                        // FIXED: Added display logic for exams
                        System.out.println("Index " + i + ": " + e.getInstrumentType() +
                                " | Date: " + e.getSlot().getStart() +
                                " | Capacity: " + e.getParticipants().size() + "/" + e.getExamCapacity());
                    }
                }
                break;
            case 2:
                System.out.print("Instrument: ");
                String inst = scanner.nextLine();
                System.out.print("Capacity: ");
                int cap = getIntInput();

                LocalDateTime examStart = LocalDateTime.now().plusDays(1).withHour(9).withMinute(0);
                TimeSlot examSlot = new TimeSlot(examStart, examStart.plusHours(2));

                Exam newExam = new Exam(inst, examSlot, new ArrayList<>(), cap, new ArrayList<>());
                examManager.createExam(newExam);
                break;
            case 3:
                System.out.print("Enter Exam Index: ");
                int eIdx = getIntInput();
                System.out.print("Enter Student ID: ");
                int sIdx = getIntInput();

                if (eIdx >= 0 && eIdx < examManager.getExams().size()) {
                    Student st = studentManager.findStudentById(sIdx);
                    if (st != null) {
                        examManager.registerStudent(examManager.getExams().get(eIdx), st);
                    } else {
                        System.out.println("Student not found.");
                    }
                } else {
                    System.out.println("Invalid Exam Index.");
                }
                break;
            case 4:
                System.out.println("Feature pending implementation.");
                break;
        }
    }

    // --- TEST DATA ---
    private static void loadTestData() {
        System.out.println("Loading initial test data...");

        // 1. Create Students
        Student s1 = new Student("Alice", "Dupont", "123 Rue A", LocalDate.of(2000, 1, 1), "06000000", "alice@test.com", Level.INTERMEDIATE, new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
        Student s2 = new Student("Bob", "Martin", "456 Rue B", LocalDate.of(1995, 5, 20), "06000001", "bob@test.com", Level.BEGINNER, new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
        studentManager.addStudent(s1);
        studentManager.addStudent(s2);

        // 2. Create Teachers
        ArrayList<String> specs = new ArrayList<>();
        specs.add("Piano");
        specs.add("Violin");
        ArrayList<TimeSlot> avail = new ArrayList<>();
        avail.add(new TimeSlot(LocalDateTime.now(), LocalDateTime.now().plusDays(2)));

        Teacher t1 = new Teacher("John", "Doe", "Music St", LocalDate.of(1980, 1, 1), "01010101", "john@prof.com", specs, 50.0f, avail);
        teacherManager.addTeacher(t1);

        // Ensure Room
        if (rooms.isEmpty()) rooms.add(new Room());
        Room r1 = rooms.get(0);

        // 3. Create Lesson (Scheduling)
        LocalDateTime start = LocalDateTime.now().withHour(14).withMinute(0).withSecond(0);
        TimeSlot lessonSlot = new TimeSlot(start, start.plusHours(1));

        IndividualLesson demoLesson = new IndividualLesson(
                t1, r1, "Piano", lessonSlot, LessonStatus.SCHEDULED, s1, new Instrument("Piano")
        );

        schedulingManager.bookLesson(demoLesson);

        // 4. Create Billable Service (Billing)
        float price = 50.0f;
        SinglePaidLesson billableLesson = new SinglePaidLesson("Piano Demo Lesson", price, s1, demoLesson);
        billingManager.invoiceStudent(s1, billableLesson);

        // 5. Create Exam (NEW ADDITION)
        LocalDateTime examStart = LocalDateTime.now().plusDays(5).withHour(10).withMinute(0);
        TimeSlot examSlot = new TimeSlot(examStart, examStart.plusHours(2));
        Exam exam1 = new Exam("Piano", examSlot, new ArrayList<>(), 10, new ArrayList<>());
        examManager.createExam(exam1);

        System.out.println("Data Loaded: Students, Teachers, 1 Lesson, and 1 Exam.");
    }

    // --- UTILITIES ---
    private static int getIntInput() {
        try {
            int i = Integer.parseInt(scanner.nextLine());
            return i;
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}