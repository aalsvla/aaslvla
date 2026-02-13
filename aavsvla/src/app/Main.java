package app;

import domain.*;
import factory.UserFactory;
import repository.*;
import service.*;
import strategy.*;
import java.util.*;

public class Main {

    private static Scanner scanner = new Scanner(System.in);

    private static StudentRepository studentRepository;
    private static TeacherRepository teacherRepository;
    private static CourseRepository courseRepository;
    private static EnrollmentRepository enrollmentRepository;

    private static StudentService studentService;
    private static CourseService courseService;
    private static EnrollmentService enrollmentService;
    private static NotificationService notificationService;

    private static int courseIdCounter = 100;
    private static int studentIdCounter = 1;

    public static void main(String[] args) {
        System.out.println("╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║        COURSE REGISTRATION SYSTEM                         ║");
        System.out.println("╚═══════════════════════════════════════════════════════════╝\n");

        initializeSystem();
        loadInitialData();

        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    registerNewStudent();
                    break;
                case 2:
                    enrollStudentInCourse();
                    break;
                case 3:
                    viewAllStudents();
                    break;
                case 4:
                    viewAllCourses();
                    break;
                case 5:
                    viewStudentEnrollments();
                    break;
                case 6:
                    dropCourse();
                    break;
                case 7:
                    assignGrade();
                    break;
                case 8:
                    demonstratePatterns();
                    break;
                case 9:
                    displayReports();
                    break;
                case 0:
                    running = false;
                    System.out.println("\n✅ Thank you for using the Course Registration System!");
                    break;
                default:
                    System.out.println("❌ Invalid choice! Please try again.\n");
            }
        }

        scanner.close();
    }

    private static void initializeSystem() {
        studentRepository = new StudentRepositoryImpl();
        teacherRepository = new TeacherRepositoryImpl();
        courseRepository = new CourseRepositoryImpl();
        enrollmentRepository = new EnrollmentRepositoryImpl();

        studentService = new StudentService(studentRepository);
        courseService = new CourseService(courseRepository);
        enrollmentService = new EnrollmentService(enrollmentRepository, studentRepository, courseRepository);
        notificationService = new NotificationService();

        enrollmentService.setEnrollmentStrategy(new WaitlistStrategy());
    }

    private static void loadInitialData() {
        Teacher calc1 = UserFactory.createTeacher(1, "Serik Kudaibergenov", "kudaibergen.s@university.edu",
                "Mathematics", "Professor");
        Teacher calc2 = UserFactory.createTeacher(2, "Myrzagaliyev Dias", "dias.m@university.edu",
                "Mathematics", "Associate Professor");
        Teacher calc3 = UserFactory.createTeacher(3, "Aruova ALiya", "aliya.a@university.edu",
                "Mathematics", "Assistant Professor");

        Teacher hist1 = UserFactory.createTeacher(4, "Bagramova Aizhan", "aizhan.krutaya@university.edu",
                "History", "Professor");
        Teacher hist2 = UserFactory.createTeacher(5, "Dimash Kudaiberdiuly", "dimashiloveyou@university.edu",
                "History", "Associate Professor");
        Teacher hist3 = UserFactory.createTeacher(6, "Tokayev Kassym", "presidenttokayev@university.edu",
                "History", "Assistant Professor");

        Teacher lin1 = UserFactory.createTeacher(7, "Sultan Abdiyev", "sultikchernyi@university.edu",
                "Mathematics", "Professor");
        Teacher lin2 = UserFactory.createTeacher(8, "Shyngys Shyngysov", "shwehoun@university.edu",
                "Mathematics", "Associate Professor");
        Teacher lin3 = UserFactory.createTeacher(9, "Adilet Kumarov", "kumirmoy@university.edu",
                "Mathematics", "Assistant Professor");

        Teacher soc1 = UserFactory.createTeacher(10, "Anel Nurkanat", "ilyanel@university.edu",
                "Sociology", "Professor");
        Teacher soc2 = UserFactory.createTeacher(11, "Assem Kusmanova", "omghell@university.edu",
                "Sociology", "Associate Professor");
        Teacher soc3 = UserFactory.createTeacher(12, "Serikbol Amirkhan", "amirkhaanjewish@university.edu",
                "Sociology", "Assistant Professor");

        teacherRepository.add(calc1);
        teacherRepository.add(calc2);
        teacherRepository.add(calc3);
        teacherRepository.add(hist1);
        teacherRepository.add(hist2);
        teacherRepository.add(hist3);
        teacherRepository.add(lin1);
        teacherRepository.add(lin2);
        teacherRepository.add(lin3);
        teacherRepository.add(soc1);
        teacherRepository.add(soc2);
        teacherRepository.add(soc3);

        String[] timeSlots = {"09:00-11:00", "13:00-15:00", "17:00-19:00"};

        createCoursesForTeacher(calc1, "Calculus", timeSlots);
        createCoursesForTeacher(calc2, "Calculus", timeSlots);
        createCoursesForTeacher(calc3, "Calculus", timeSlots);

        createCoursesForTeacher(hist1, "History", timeSlots);
        createCoursesForTeacher(hist2, "History", timeSlots);
        createCoursesForTeacher(hist3, "History", timeSlots);

        createCoursesForTeacher(lin1, "Linear Algebra", timeSlots);
        createCoursesForTeacher(lin2, "Linear Algebra", timeSlots);
        createCoursesForTeacher(lin3, "Linear Algebra", timeSlots);

        createCoursesForTeacher(soc1, "Sociology", timeSlots);
        createCoursesForTeacher(soc2, "Sociology", timeSlots);
        createCoursesForTeacher(soc3, "Sociology", timeSlots);
    }

    private static void createCoursesForTeacher(Teacher teacher, String discipline, String[] timeSlots) {
        for (String timeSlot : timeSlots) {
            Course course = new Course(
                    courseIdCounter++,
                    discipline,
                    discipline + " course taught by " + teacher.getName(),
                    teacher,
                    timeSlot,
                    30
            );
            courseRepository.add(course);
            teacher.addCourse(course);
        }
    }

    private static void displayMainMenu() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("                    MAIN MENU");
        System.out.println("=".repeat(60));
        System.out.println("1. Register New Student");
        System.out.println("2. Enroll Student in Course");
        System.out.println("3. View All Students");
        System.out.println("4. View All Courses");
        System.out.println("5. View Student Enrollments");
        System.out.println("6. Drop a Course");
        System.out.println("7. Assign Grade to Student");
        System.out.println("8. Demonstrate Design Patterns");
        System.out.println("9. View System Reports");
        System.out.println("0. Exit");
        System.out.println("=".repeat(60));
    }

    private static void registerNewStudent() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("           STUDENT REGISTRATION");
        System.out.println("=".repeat(60));

        System.out.print("Enter student name: ");
        String name = scanner.nextLine();

        System.out.print("Enter student email: ");
        String email = scanner.nextLine();

        System.out.print("Enter faculty/major: ");
        String faculty = scanner.nextLine();

        Student student = UserFactory.createStudent(studentIdCounter++, name, email, faculty);
        studentRepository.add(student);

        System.out.println("\n✅ Student registered successfully!");
        System.out.println("   Student ID: " + student.getStudentId());
        System.out.println("   Name: " + student.getName());
        System.out.println("   Email: " + student.getEmail());
        System.out.println("   Faculty: " + student.getFaculty());
    }

    private static void enrollStudentInCourse() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("           COURSE ENROLLMENT");
        System.out.println("=".repeat(60));

        List<Student> students = studentService.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("❌ No students registered yet. Please register a student first.");
            return;
        }

        System.out.println("\nRegistered Students:");
        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);
            System.out.println((i + 1) + ". " + s.getName() + " (ID: " + s.getStudentId() + ")");
        }

        int studentChoice = getIntInput("\nSelect student number: ");
        if (studentChoice < 1 || studentChoice > students.size()) {
            System.out.println("❌ Invalid student selection!");
            return;
        }

        Student selectedStudent = students.get(studentChoice - 1);

        System.out.println("\n" + "=".repeat(60));
        System.out.println("Available Disciplines:");
        System.out.println("1. Calculus");
        System.out.println("2. History");
        System.out.println("3. Linear Algebra");
        System.out.println("4. Sociology");

        int disciplineChoice = getIntInput("\nSelect discipline: ");
        String selectedDiscipline = "";

        switch (disciplineChoice) {
            case 1: selectedDiscipline = "Calculus"; break;
            case 2: selectedDiscipline = "History"; break;
            case 3: selectedDiscipline = "Linear Algebra"; break;
            case 4: selectedDiscipline = "Sociology"; break;
            default:
                System.out.println("❌ Invalid discipline selection!");
                return;
        }

        List<Course> disciplineCourses = new ArrayList<>();
        for (Course c : courseRepository.findAll()) {
            if (c.getCourseName().equals(selectedDiscipline)) {
                disciplineCourses.add(c);
            }
        }

        Map<Teacher, List<Course>> coursesByProfessor = new HashMap<>();
        for (Course course : disciplineCourses) {
            coursesByProfessor.computeIfAbsent(course.getTeacher(), k -> new ArrayList<>()).add(course);
        }

        System.out.println("\n" + "=".repeat(60));
        System.out.println("Available Professors for " + selectedDiscipline + ":");
        List<Teacher> professors = new ArrayList<>(coursesByProfessor.keySet());
        for (int i = 0; i < professors.size(); i++) {
            Teacher prof = professors.get(i);
            System.out.println((i + 1) + ". " + prof.getName() + " (" + prof.getPosition() + ")");
        }

        int profChoice = getIntInput("\nSelect professor: ");
        if (profChoice < 1 || profChoice > professors.size()) {
            System.out.println("❌ Invalid professor selection!");
            return;
        }

        Teacher selectedProfessor = professors.get(profChoice - 1);
        List<Course> profCourses = coursesByProfessor.get(selectedProfessor);

        System.out.println("\n" + "=".repeat(60));
        System.out.println("Available Time Slots:");
        for (int i = 0; i < profCourses.size(); i++) {
            Course c = profCourses.get(i);
            System.out.println((i + 1) + ". " + c.getSchedule() +
                    " (Available: " + c.getAvailableSpots() + "/" + c.getMaxStudents() + ")");
        }

        int timeChoice = getIntInput("\nSelect time slot: ");
        if (timeChoice < 1 || timeChoice > profCourses.size()) {
            System.out.println("❌ Invalid time slot selection!");
            return;
        }

        Course selectedCourse = profCourses.get(timeChoice - 1);

        try {
            enrollmentService.enrollStudent(selectedStudent.getId(), selectedCourse.getCourseId());

            System.out.println("\n✅ Enrollment Summary:");
            System.out.println("   Student: " + selectedStudent.getName());
            System.out.println("   Course: " + selectedCourse.getCourseName());
            System.out.println("   Professor: " + selectedProfessor.getName());
            System.out.println("   Time: " + selectedCourse.getSchedule());

        } catch (Exception e) {
            System.out.println("\n❌ Enrollment failed: " + e.getMessage());
        }
    }

    private static void viewAllStudents() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("           ALL STUDENTS");
        System.out.println("=".repeat(60));

        List<Student> students = studentService.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("No students registered yet.");
            return;
        }

        for (Student student : students) {
            System.out.println("\n📚 " + student.getName());
            System.out.println("   ID: " + student.getStudentId());
            System.out.println("   Email: " + student.getEmail());
            System.out.println("   Faculty: " + student.getFaculty());
            System.out.println("   Enrolled Courses: " + student.getEnrollments().size());
        }
    }

    private static void viewAllCourses() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("           ALL COURSES");
        System.out.println("=".repeat(60));

        String[] disciplines = {"Calculus", "History", "Linear Algebra", "Sociology"};

        for (String discipline : disciplines) {
            System.out.println("\n📖 " + discipline + ":");
            List<Course> courses = new ArrayList<>();
            for (Course c : courseRepository.findAll()) {
                if (c.getCourseName().equals(discipline)) {
                    courses.add(c);
                }
            }

            Map<Teacher, List<Course>> byProf = new HashMap<>();
            for (Course c : courses) {
                byProf.computeIfAbsent(c.getTeacher(), k -> new ArrayList<>()).add(c);
            }

            for (Teacher prof : byProf.keySet()) {
                System.out.println("   👨‍🏫 " + prof.getName() + ":");
                for (Course c : byProf.get(prof)) {
                    System.out.println("      ⏰ " + c.getSchedule() +
                            " - " + c.getEnrolledStudents().size() + "/" + c.getMaxStudents() + " enrolled");
                }
            }
        }
    }

    private static void viewStudentEnrollments() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("           STUDENT ENROLLMENTS");
        System.out.println("=".repeat(60));

        List<Student> students = studentService.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students registered yet.");
            return;
        }

        System.out.println("\nSelect a student:");
        for (int i = 0; i < students.size(); i++) {
            System.out.println((i + 1) + ". " + students.get(i).getName());
        }

        int choice = getIntInput("\nEnter student number: ");
        if (choice < 1 || choice > students.size()) {
            System.out.println("❌ Invalid selection!");
            return;
        }

        Student student = students.get(choice - 1);
        studentService.displayStudentEnrollments(student.getId());
    }

    private static void dropCourse() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("           DROP COURSE");
        System.out.println("=".repeat(60));

        List<Student> students = studentService.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students registered yet.");
            return;
        }

        System.out.println("\nSelect a student:");
        for (int i = 0; i < students.size(); i++) {
            System.out.println((i + 1) + ". " + students.get(i).getName());
        }

        int studentChoice = getIntInput("\nEnter student number: ");
        if (studentChoice < 1 || studentChoice > students.size()) {
            System.out.println("❌ Invalid selection!");
            return;
        }

        Student student = students.get(studentChoice - 1);

        if (student.getEnrollments().isEmpty()) {
            System.out.println("❌ This student has no enrollments.");
            return;
        }

        System.out.println("\nStudent's enrolled courses:");
        List<Enrollment> enrollments = student.getEnrollments();
        for (int i = 0; i < enrollments.size(); i++) {
            Enrollment e = enrollments.get(i);
            if (e.getStatus() != Enrollment.Status.DROPPED) {
                System.out.println((i + 1) + ". " + e.getCourse().getCourseName() +
                        " - " + e.getCourse().getTeacher().getName() +
                        " (" + e.getCourse().getSchedule() + ")");
            }
        }

        int courseChoice = getIntInput("\nSelect course to drop: ");
        if (courseChoice < 1 || courseChoice > enrollments.size()) {
            System.out.println("❌ Invalid selection!");
            return;
        }

        Enrollment enrollment = enrollments.get(courseChoice - 1);
        enrollmentService.dropCourse(student.getId(), enrollment.getCourse().getCourseId());
    }

    private static void assignGrade() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("           ASSIGN GRADE");
        System.out.println("=".repeat(60));

        List<Student> students = studentService.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students registered yet.");
            return;
        }

        System.out.println("\nSelect a student:");
        for (int i = 0; i < students.size(); i++) {
            System.out.println((i + 1) + ". " + students.get(i).getName());
        }

        int studentChoice = getIntInput("\nEnter student number: ");
        if (studentChoice < 1 || studentChoice > students.size()) {
            System.out.println("❌ Invalid selection!");
            return;
        }

        Student student = students.get(studentChoice - 1);

        if (student.getEnrollments().isEmpty()) {
            System.out.println("❌ This student has no enrollments.");
            return;
        }

        System.out.println("\nStudent's enrolled courses:");
        List<Enrollment> enrollments = new ArrayList<>();
        for (Enrollment e : student.getEnrollments()) {
            if (e.getStatus() == Enrollment.Status.CONFIRMED) {
                enrollments.add(e);
            }
        }

        if (enrollments.isEmpty()) {
            System.out.println("❌ No confirmed enrollments found.");
            return;
        }

        for (int i = 0; i < enrollments.size(); i++) {
            Enrollment e = enrollments.get(i);
            System.out.println((i + 1) + ". " + e.getCourse().getCourseName() +
                    " - Current grade: " + (e.getGrade() != null ? e.getGrade() : "N/A"));
        }

        int courseChoice = getIntInput("\nSelect course: ");
        if (courseChoice < 1 || courseChoice > enrollments.size()) {
            System.out.println("❌ Invalid selection!");
            return;
        }

        System.out.print("Enter grade (A, B, C, D, F): ");
        String grade = scanner.nextLine().toUpperCase();

        Enrollment enrollment = enrollments.get(courseChoice - 1);
        enrollmentService.assignGrade(enrollment.getEnrollmentId(), grade);
    }

    private static void demonstratePatterns() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("     DESIGN PATTERNS DEMONSTRATION");
        System.out.println("=".repeat(60));

        System.out.println("\n1. Repository Pattern");
        System.out.println("2. Strategy Pattern");
        System.out.println("3. Observer Pattern");
        System.out.println("4. Factory Pattern");
        System.out.println("5. Show All");

        int choice = getIntInput("\nSelect pattern to demonstrate: ");

        switch (choice) {
            case 1:
                demonstrateRepositoryPattern();
                break;
            case 2:
                demonstrateStrategyPattern();
                break;
            case 3:
                demonstrateObserverPattern();
                break;
            case 4:
                demonstrateFactoryPattern();
                break;
            case 5:
                demonstrateRepositoryPattern();
                demonstrateStrategyPattern();
                demonstrateObserverPattern();
                demonstrateFactoryPattern();
                break;
            default:
                System.out.println("❌ Invalid choice!");
        }
    }

    private static void demonstrateRepositoryPattern() {
        System.out.println("\n" + "─".repeat(60));
        System.out.println("✅ REPOSITORY PATTERN");
        System.out.println("─".repeat(60));
        System.out.println("Purpose: Separates data access logic from business logic");
        System.out.println("\nImplementation:");
        System.out.println("- StudentRepository (interface)");
        System.out.println("- StudentRepositoryImpl (HashMap implementation)");
        System.out.println("- Services use repository interfaces (DIP)");
        System.out.println("\nBenefit: Can swap HashMap with Database without changing services!");
    }

    private static void demonstrateStrategyPattern() {
        System.out.println("\n" + "─".repeat(60));
        System.out.println("✅ STRATEGY PATTERN");
        System.out.println("─".repeat(60));
        System.out.println("Purpose: Different enrollment algorithms");
        System.out.println("\nAvailable Strategies:");
        System.out.println("1. FirstComeFirstServe - Simple enrollment");
        System.out.println("2. PriorityEnrollment - Priority for CS/Engineering");
        System.out.println("3. WaitlistStrategy - Auto waitlist when full");
        System.out.println("\nCurrent Strategy: " +
                (enrollmentService.getEnrollmentStrategy() != null ?
                        enrollmentService.getEnrollmentStrategy().getClass().getSimpleName() : "None"));

        System.out.println("\nChange strategy? (y/n): ");
        String response = scanner.nextLine();
        if (response.equalsIgnoreCase("y")) {
            System.out.println("Select strategy:");
            System.out.println("1. FirstComeFirstServe");
            System.out.println("2. PriorityEnrollment");
            System.out.println("3. WaitlistStrategy");

            int choice = getIntInput("Enter choice: ");
            switch (choice) {
                case 1:
                    enrollmentService.setEnrollmentStrategy(new FirstComeFirstServeStrategy());
                    break;
                case 2:
                    enrollmentService.setEnrollmentStrategy(new PriorityEnrollmentStrategy());
                    break;
                case 3:
                    enrollmentService.setEnrollmentStrategy(new WaitlistStrategy());
                    break;
            }
        }
    }

    private static void demonstrateObserverPattern() {
        System.out.println("\n" + "─".repeat(60));
        System.out.println("✅ OBSERVER PATTERN");
        System.out.println("─".repeat(60));
        System.out.println("Purpose: Automatic notifications to students");
        System.out.println("\nImplementation:");
        System.out.println("- EnrollmentNotifier (Subject)");
        System.out.println("- StudentObserver (Observer)");
        System.out.println("\nNotifications sent when:");
        System.out.println("✓ Student enrolled in course");
        System.out.println("✓ Student added to waitlist");
        System.out.println("✓ Spot opens (waitlist promotion)");

        List<Student> students = studentService.getAllStudents();
        if (!students.isEmpty()) {
            System.out.println("\nTest notification? (y/n): ");
            String response = scanner.nextLine();
            if (response.equalsIgnoreCase("y")) {
                System.out.print("Enter notification message: ");
                String message = scanner.nextLine();
                for (Student s : students) {
                    notificationService.subscribeStudent(s);
                }
                notificationService.notifyAll(message);
            }
        }
    }

    private static void demonstrateFactoryPattern() {
        System.out.println("\n" + "─".repeat(60));
        System.out.println("✅ FACTORY PATTERN");
        System.out.println("─".repeat(60));
        System.out.println("Purpose: Centralized object creation with auto-generated IDs");
        System.out.println("\nImplementation:");
        System.out.println("- UserFactory: Creates Student and Teacher objects");
        System.out.println("- Auto-generates student IDs (S1000, S1001, ...)");
        System.out.println("\nExample:");
        System.out.println("Student s = UserFactory.createStudent(1, \"John\", \"john@edu\", \"CS\");");
        System.out.println("// Auto-generates Student ID");
        System.out.println("\nBenefit: Consistent ID generation, encapsulated creation logic");
    }

    private static void displayReports() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("           SYSTEM REPORTS");
        System.out.println("=".repeat(60));

        enrollmentService.displayEnrollmentReport();

        System.out.println("\n📊 Student Summary:");
        System.out.println("Total Students: " + studentService.getAllStudents().size());

        System.out.println("\n📊 Course Summary:");
        System.out.println("Total Courses: " + courseRepository.findAll().size());

        displaySOLIDSummary();
    }

    private static void displaySOLIDSummary() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("     SOLID PRINCIPLES IMPLEMENTATION");
        System.out.println("=".repeat(60));

        System.out.println("\n✅ SRP - Each service handles one responsibility");
        System.out.println("✅ OCP - New strategies added without modifying EnrollmentService");
        System.out.println("✅ LSP - Student/Teacher extend Person correctly");
        System.out.println("✅ ISP - Separate repository interfaces");
        System.out.println("✅ DIP - Services depend on interfaces");
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("❌ Please enter a valid number!");
            }
        }
    }
}